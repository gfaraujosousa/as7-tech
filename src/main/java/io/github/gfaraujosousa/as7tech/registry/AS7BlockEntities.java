package io.github.gfaraujosousa.as7tech.registry;

import io.github.gfaraujosousa.as7tech.AS7Tech;
import io.github.gfaraujosousa.as7tech.common.blockentity.AlloySmelterBlockEntity;
import io.github.gfaraujosousa.as7tech.common.blockentity.BasicEnergyCableBlockEntity;
import io.github.gfaraujosousa.as7tech.common.blockentity.BasicEnergyCellBlockEntity;
import io.github.gfaraujosousa.as7tech.common.blockentity.BasicGeneratorBlockEntity;
import io.github.gfaraujosousa.as7tech.common.blockentity.CrusherBlockEntity;
import io.github.gfaraujosousa.as7tech.common.blockentity.ElectricFurnaceBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AS7BlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, AS7Tech.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BasicEnergyCellBlockEntity>> BASIC_ENERGY_CELL = BLOCK_ENTITIES.register("basic_energy_cell",
            () -> BlockEntityType.Builder.of(BasicEnergyCellBlockEntity::new, AS7Blocks.BASIC_ENERGY_CELL.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BasicGeneratorBlockEntity>> BASIC_GENERATOR = BLOCK_ENTITIES.register("basic_generator",
            () -> BlockEntityType.Builder.of(BasicGeneratorBlockEntity::new, AS7Blocks.BASIC_GENERATOR.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrusherBlockEntity>> CRUSHER = BLOCK_ENTITIES.register("crusher",
            () -> BlockEntityType.Builder.of(CrusherBlockEntity::new, AS7Blocks.CRUSHER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricFurnaceBlockEntity>> ELECTRIC_FURNACE = BLOCK_ENTITIES.register("electric_furnace",
            () -> BlockEntityType.Builder.of(ElectricFurnaceBlockEntity::new, AS7Blocks.ELECTRIC_FURNACE.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AlloySmelterBlockEntity>> ALLOY_SMELTER = BLOCK_ENTITIES.register("alloy_smelter",
            () -> BlockEntityType.Builder.of(AlloySmelterBlockEntity::new, AS7Blocks.ALLOY_SMELTER.get()).build(null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BasicEnergyCableBlockEntity>> BASIC_ENERGY_CABLE = BLOCK_ENTITIES.register("basic_energy_cable",
            () -> BlockEntityType.Builder.of(BasicEnergyCableBlockEntity::new, AS7Blocks.BASIC_ENERGY_CABLE.get()).build(null));

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }

    private AS7BlockEntities() {
    }
}
