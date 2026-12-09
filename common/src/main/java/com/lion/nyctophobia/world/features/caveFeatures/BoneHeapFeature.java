package com.lion.nyctophobia.world.features.caveFeatures;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.ArrayList;
import java.util.List;

public class BoneHeapFeature extends Feature<NoneFeatureConfiguration> {

    private static final int BLOB_COUNT = 3;
    private static final int MIN_FLOOR_DISTANCE = 3;
    private static final int SKULL_ROTATIONS = 16;
    private static final int PLACE_FLAGS = 2;
    private static final float BLOB_SCALE = 0.333F;
    private static final float BLOB_BASE = 0.5F;

    public BoneHeapFeature(Codec<NoneFeatureConfiguration> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        int minY = world.getMinY() + MIN_FLOOR_DISTANCE;

        while (origin.getY() > minY) {
            BlockPos below = origin.below();
            BlockState belowState = world.getBlockState(below);

            if (!belowState.isAir() && belowState.isRedstoneConductor(world, below)) {
                break;
            }

            origin = below;
        }

        if (origin.getY() <= minY) {
            return false;
        }

        List<BlockPos> placed = new ArrayList<>();

        for (int blob = 0; blob < BLOB_COUNT; ++blob) {
            int rx = 1 + random.nextInt(2);
            int ry = random.nextInt(2);
            int rz = 1 + random.nextInt(2);
            float radius = (rx + ry + rz) * BLOB_SCALE + BLOB_BASE;

            for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-rx, -ry, -rz), origin.offset(rx, ry, rz))) {
                if (pos.distSqr(origin) > radius * radius) {
                    continue;
                }

                if (world.getBlockState(pos).is(BlockTags.FEATURES_CANNOT_REPLACE)) {
                    continue;
                }

                world.setBlock(pos, randomBlock(random), PLACE_FLAGS);
                placed.add(pos.immutable());
            }

            origin = origin.offset(-1 + random.nextInt(2), -random.nextInt(2), -1 + random.nextInt(2));
        }

        if (placed.isEmpty()) {
            return false;
        }

        List<BlockPos> tops = placed.stream()
                .map(BlockPos::above)
                .filter(pos -> world.getBlockState(pos).isAir())
                .toList();

        if (tops.isEmpty()) {
            return true;
        }

        int skulls = 1 + random.nextInt(2);

        for (int i = 0; i < skulls; ++i) {
            BlockPos top = tops.get(random.nextInt(tops.size()));
            BlockState skull = Blocks.SKELETON_SKULL.defaultBlockState()
                    .setValue(BlockStateProperties.ROTATION_16, random.nextInt(SKULL_ROTATIONS));
            world.setBlock(top, skull, PLACE_FLAGS);
        }

        return true;
    }

    private static BlockState randomBlock(RandomSource random) {
        if (random.nextInt(4) == 0) {
            return Blocks.CALCITE.defaultBlockState();
        }

        return Blocks.BONE_BLOCK.defaultBlockState()
                .setValue(RotatedPillarBlock.AXIS, Direction.Axis.getRandom(random));
    }
}
