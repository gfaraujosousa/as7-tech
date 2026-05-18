package io.github.gfaraujosousa.as7tech.common.blockentity;

import io.github.gfaraujosousa.as7tech.common.config.AS7Config;
import io.github.gfaraujosousa.as7tech.common.energy.EnergyStorageComponent;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import java.util.EnumMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

public class BasicEnergyCableBlockEntity extends BlockEntity {
    private final EnergyStorageComponent buffer = new EnergyStorageComponent(AS7Config.CABLE_TRANSFER_RATE.get() * 4,
            AS7Config.CABLE_TRANSFER_RATE.get(), AS7Config.CABLE_TRANSFER_RATE.get(), this::setChanged);
    private final EnumMap<Direction, IEnergyStorage> cachedNeighbors = new EnumMap<>(Direction.class);
    private boolean neighborCacheDirty = true;

    public BasicEnergyCableBlockEntity(BlockPos pos, BlockState blockState) {
        super(AS7BlockEntities.BASIC_ENERGY_CABLE.get(), pos, blockState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BasicEnergyCableBlockEntity blockEntity) {
        blockEntity.transferEnergy(level, pos);
    }

    public IEnergyStorage getEnergyStorage(@Nullable Direction side) {
        return this.buffer;
    }

    public void markNeighborCacheDirty() {
        this.neighborCacheDirty = true;
        if (this.level != null) {
            this.level.invalidateCapabilities(this.worldPosition);
        }
    }

    private void transferEnergy(Level level, BlockPos pos) {
        if (this.neighborCacheDirty) {
            this.refreshNeighborCache(level, pos);
        }

        this.pullFromNeighbors();
        this.pushToNeighbors();
    }

    private void refreshNeighborCache(Level level, BlockPos pos) {
        this.cachedNeighbors.clear();
        for (Direction direction : Direction.values()) {
            IEnergyStorage neighborStorage = level.getCapability(Capabilities.EnergyStorage.BLOCK, pos.relative(direction), direction.getOpposite());
            if (neighborStorage != null && neighborStorage != this.buffer) {
                this.cachedNeighbors.put(direction, neighborStorage);
            }
        }
        this.neighborCacheDirty = false;
    }

    private void pullFromNeighbors() {
        if (this.buffer.getEnergyStored() >= this.buffer.getMaxEnergyStored()) {
            return;
        }

        int transferBudget = AS7Config.CABLE_TRANSFER_RATE.get();
        for (IEnergyStorage neighborStorage : this.cachedNeighbors.values()) {
            if (transferBudget <= 0 || this.buffer.getEnergyStored() >= this.buffer.getMaxEnergyStored()) {
                return;
            }
            if (!neighborStorage.canExtract()) {
                continue;
            }
            int extractableEnergy = neighborStorage.extractEnergy(transferBudget, true);
            int acceptedEnergy = this.buffer.receiveEnergy(extractableEnergy, false);
            if (acceptedEnergy > 0) {
                neighborStorage.extractEnergy(acceptedEnergy, false);
                transferBudget -= acceptedEnergy;
            }
        }
    }

    private void pushToNeighbors() {
        int transferBudget = AS7Config.CABLE_TRANSFER_RATE.get();
        for (IEnergyStorage neighborStorage : this.cachedNeighbors.values()) {
            if (transferBudget <= 0 || this.buffer.getEnergyStored() <= 0) {
                return;
            }
            if (!neighborStorage.canReceive()) {
                continue;
            }
            int extractableEnergy = this.buffer.extractEnergy(transferBudget, true);
            int acceptedEnergy = neighborStorage.receiveEnergy(extractableEnergy, false);
            if (acceptedEnergy > 0) {
                this.buffer.extractEnergy(acceptedEnergy, false);
                transferBudget -= acceptedEnergy;
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Energy", this.buffer.getEnergyStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.buffer.setEnergyStored(tag.getInt("Energy"));
        this.neighborCacheDirty = true;
    }
}
