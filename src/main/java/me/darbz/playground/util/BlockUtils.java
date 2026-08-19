package me.darbz.playground.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BlockUtils {
    public static List<BlockPos> getBlocksInRadius(Level level, BlockPos centerPos, double radius) {
        List<BlockPos> blocks = new ArrayList<>();

        int min = (int) Math.floor(-radius);
        int max = (int) Math.ceil(radius);

        for (int x = min; x <= max; x++) {
            for (int y = min; y <= max; y++) {
                for (int z = min; z <= max; z++) {

                    if (Math.sqrt(x * x + y * y + z * z) <= radius) {
                        BlockPos pos = centerPos.offset(x, y, z);
                        BlockState state = level.getBlockState(pos);

                        BlockEntity blockEntity = level.getBlockEntity(pos);

                        if (!(blockEntity instanceof Container)) {
                            blocks.add(pos);
                        }
                    }
                }
            }
        }

        // Same as sortedBy { it.location.distanceSquared(centerLocation) }
        blocks.sort(Comparator.comparingDouble(pos ->
                pos.distSqr(centerPos)
        ));

        return blocks;
    }
}
