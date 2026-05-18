package io.github.gfaraujosousa.as7tech.common.block;

import com.mojang.serialization.MapCodec;
import io.github.gfaraujosousa.as7tech.common.blockentity.BasicGeneratorBlockEntity;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class BasicGeneratorBlock extends BaseMachineBlock {
    public static final MapCodec<BasicGeneratorBlock> CODEC = simpleCodec(BasicGeneratorBlock::new);

    public BasicGeneratorBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BasicGeneratorBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BasicGeneratorBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return level.isClientSide ? null : createTickerHelper(blockEntityType, AS7BlockEntities.BASIC_GENERATOR.get(), BasicGeneratorBlockEntity::serverTick);
    }
}
