package com.lion.nyctophobia.world.features.caveFeatures;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class BraidedRootsFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_GAP = 3;
    private static final int MAX_GAP = 20;
    private static final int STRANDS_MIN = 2;
    private static final int STRANDS_EXTRA = 2;
    private static final float TWIST_MIN = 0.45F;
    private static final float TWIST_EXTRA = 0.35F;
    private static final int ANCHOR_REACH = 4;
    private static final int PLACE_FLAGS = 2;
    private static final double FULL_TURN = Math.PI * 2.0;

    public BraidedRootsFeature(Codec<NoneFeatureConfiguration> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        int gap = 0;
        mutable.set(origin);
        while (gap <= MAX_GAP && world.getBlockState(mutable).isAir()) {
            ++gap;
            mutable.move(Direction.DOWN);
        }

        if (gap < MIN_GAP || gap > MAX_GAP || !world.getBlockState(mutable).isFaceSturdy(world, mutable, Direction.UP)) {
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
            WorldGenLevel world,
            BlockPos.MutableBlockPos mutable,
            int x,
            int y,
            int z,
            Direction direction
    ) {
        boolean placed = false;

        for (int step = 1; step <= ANCHOR_REACH; ++step) {
            mutable.set(x, y + direction.getStepY() * step, z);

            if (!world.getBlockState(mutable).isAir()) {
                break;
            }

            placed |= placeRoot(world, mutable);
        }

        return placed;
    }

    private static boolean placeRoot(WorldGenLevel world, BlockPos pos) {
        BlockState existing = world.getBlockState(pos);

        if (!existing.isAir()) {
            return false;
        }

        world.setBlock(pos, Blocks.MANGROVE_ROOTS.defaultBlockState(), PLACE_FLAGS);
        return true;
    }
}
