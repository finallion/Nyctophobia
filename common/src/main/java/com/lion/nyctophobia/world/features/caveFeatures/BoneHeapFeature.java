package com.lion.nyctophobia.world.features.caveFeatures;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.SkullBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

import java.util.ArrayList;
import java.util.List;

public class BoneHeapFeature extends Feature<DefaultFeatureConfig> {

    private static final int BLOB_COUNT = 3;
    private static final int MIN_FLOOR_DISTANCE = 3;
    private static final int SKULL_ROTATIONS = 16;
    private static final int PLACE_FLAGS = 2;
    private static final float BLOB_SCALE = 0.333F;
    private static final float BLOB_BASE = 0.5F;

    public BoneHeapFeature(Codec<DefaultFeatureConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        Random random = context.getRandom();
        BlockPos origin = context.getOrigin();
        int minY = world.getBottomY() + MIN_FLOOR_DISTANCE;

        while (origin.getY() > minY) {
            BlockPos below = origin.down();

            if (!world.isAir(below) && world.getBlockState(below).isSolidBlock(world, below)) {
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

            for (BlockPos pos : BlockPos.iterate(origin.add(-rx, -ry, -rz), origin.add(rx, ry, rz))) {
                if (pos.getSquaredDistance(origin) > radius * radius) {
                    continue;
                }

                if (world.getBlockState(pos).isIn(BlockTags.FEATURES_CANNOT_REPLACE)) {
                    continue;
                }

                world.setBlockState(pos, randomBlock(random), PLACE_FLAGS);
                placed.add(pos.toImmutable());
            }

            origin = origin.add(-1 + random.nextInt(2), -random.nextInt(2), -1 + random.nextInt(2));
        }

        if (placed.isEmpty()) {
            return false;
        }

        List<BlockPos> tops = placed.stream()
                .map(BlockPos::up)
                .filter(pos -> world.isAir(pos))
                .toList();

        if (tops.isEmpty()) {
            return true;
        }

        int skulls = 1 + random.nextInt(2);

        for (int i = 0; i < skulls; ++i) {
            BlockPos top = tops.get(random.nextInt(tops.size()));
            BlockState skull = Blocks.SKELETON_SKULL.getDefaultState()
                    .with(SkullBlock.ROTATION, random.nextInt(SKULL_ROTATIONS));
            world.setBlockState(top, skull, PLACE_FLAGS);
        }

        return true;
    }

    private static BlockState randomBlock(Random random) {
        if (random.nextInt(4) == 0) {
            return Blocks.CALCITE.getDefaultState();
        }

        return Blocks.BONE_BLOCK.getDefaultState()
                .with(PillarBlock.AXIS, Direction.Axis.pickRandomAxis(random));
    }
}
