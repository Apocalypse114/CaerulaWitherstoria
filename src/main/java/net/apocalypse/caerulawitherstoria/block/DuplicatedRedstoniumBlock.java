package net.apocalypse.caerulawitherstoria.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class DuplicatedRedstoniumBlock extends Block {
    public DuplicatedRedstoniumBlock() {
        super(Properties.of().mapColor(MapColor.COLOR_RED)
                .sound(SoundType.AMETHYST).lightLevel(bs -> 6)
                .strength(6F, 32F).requiresCorrectToolForDrops());
    }

    public boolean isSignalSource(BlockState state) {
        return true;
    }

    public int getSignal(BlockState blockstate, BlockGetter blockAccess, BlockPos pos, Direction direction) {
        return 15;
    }

    public boolean canConnectRedstone(BlockState state, BlockGetter world, BlockPos pos, Direction side) {
        return true;
    }
}
