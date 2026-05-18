package io.github.gfaraujosousa.as7tech.common.block;

import com.mojang.serialization.MapCodec;
import io.github.gfaraujosousa.as7tech.common.blockentity.BasicEnergyCellBlockEntity;
import io.github.gfaraujosousa.as7tech.registry.AS7BlockEntities;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class BasicEnergyCellBlock extends BaseMachineBlock {
    public static final MapCodec<BasicEnergyCellBlock> CODEC = simpleCodec(BasicEnergyCellBlock::new);

    public BasicEnergyCellBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BasicEnergyCellBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BasicEnergyCellBlockEntity(pos, state);
    }
}
