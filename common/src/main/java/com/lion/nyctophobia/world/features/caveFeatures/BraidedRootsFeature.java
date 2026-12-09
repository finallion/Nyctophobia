package com.lion.nyctophobia.world.features.caveFeatures;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BraidedRootsFeature extends Feature<DefaultFeatureConfig> {

    private static final int MIN_GAP = 3;
    private static final int MAX_GAP = 20;
    private static final int STRANDS_MIN = 2;
    private static final int STRANDS_EXTRA = 2;
    private static final float TWIST_MIN = 0.45F;
    private static final float TWIST_EXTRA = 0.35F;
    private static final int ANCHOR_REACH = 4;
    private static final int PLACE_FLAGS = 2;
    private static final double FULL_TURN = Math.PI * 2.0;

    public BraidedRootsFeature(Codec<DefaultFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        BlockPos.Mutable mutable = new BlockPos.Mutable();

        int gap = 0;
        mutable.set(origin);
        while (gap <= MAX_GAP && world.getBlockState(mutable).isAir()) {
            ++gap;
            mutable.move(Direction.DOWN);
        }

        if (gap < MIN_GAP || gap > MAX_GAP || !world.getBlockState(mutable).isSideSolidFullSquare(world, mutable, Direction.UP)) {
            return false;
        }

        int strands = STRANDS_MIN + random.nextInt(STRANDS_EXTRA);
        double twist = (TWIST_MIN + TWIST_EXTRA * random.nextFloat()) * (random.nextBoolean() ? 1 : -1);
        double start = random.nextDouble() * FULL_TURN;
        boolean placed = false;

        for (int strand = 0; strand < strands; ++strand) {
            double phase = start + strand * FULL_TURN / strands;
            int previousDx = 0;
            int previousDz = 0;

            for (int row = 0; row < gap; ++row) {
                double angle = phase + row * twist;
                int dx = (int) Math.round(Math.cos(angle));
                int dz = (int) Math.round(Math.sin(angle));
                int y = origin.getY() - row;

                if (row > 0 && (dx != previousDx || dz != previousDz)) {
                    placed |= placeRoot(world, mutable.set(origin.getX() + dx, y + 1, origin.getZ() + dz));
                }

                // A diagonal step needs a corner block to keep the strand connected.
                if (row > 0 && dx != previousDx && dz != previousDz) {
                    boolean cornerIsCentre = previousDx == 0 && dz == 0;
                    int cornerDx = cornerIsCentre ? dx : previousDx;
                    int cornerDz = cornerIsCentre ? previousDz : dz;
                    placed |= placeRoot(world, mutable.set(origin.getX() + cornerDx, y + 1, origin.getZ() + cornerDz));
                }

                placed |= placeRoot(world, mutable.set(origin.getX() + dx, y, origin.getZ() + dz));
                previousDx = dx;
                previousDz = dz;

                if (row == 0) {
                    placed |= anchor(world, mutable, origin.getX() + dx, y, origin.getZ() + dz, Direction.UP);
                }
            }

            placed |= anchor(world, mutable, origin.getX() + previousDx, origin.getY() - gap + 1, origin.getZ() + previousDz, Direction.DOWN);
        }

        return placed;
    }

    private static boolean anchor(
            StructureWorldAccess world,
            BlockPos.Mutable mutable,
            int x,
            int y,
            int z,
            Direction direction
    ) {
        boolean placed = false;

        for (int step = 1; step <= ANCHOR_REACH; ++step) {
            mutable.set(x, y + direction.getOffsetY() * step, z);

            if (!world.getBlockState(mutable).isAir()) {
                break;
            }

            placed |= placeRoot(world, mutable);
        }

        return placed;
    }

    private static boolean placeRoot(StructureWorldAccess world, BlockPos pos) {
        BlockState existing = world.getBlockState(pos);

        if (!existing.isAir()) {
            return false;
        }

        world.setBlockState(pos, Blocks.MANGROVE_ROOTS.getDefaultState(), PLACE_FLAGS);
        return true;
    }
}
