package com.lion.nyctophobia.init;

import java.util.function.Supplier;
import com.lion.nyctophobia.Nyctophobia;
import com.lion.nyctophobia.world.features.trees.config.NTreeFeatureConfig;
import com.lion.nyctophobia.world.trunk.DeepDarkOakTrunkPlacer;
import com.lion.nyctophobia.data.NRegistryContext;
import net.minecraft.block.*;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.Properties;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DataPool;
import net.minecraft.util.dynamic.Range;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.ThreeLayersFeatureSize;
import net.minecraft.world.gen.foliage.*;
import net.minecraft.world.gen.placementmodifier.BlockFilterPlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.DualNoiseBlockStateProvider;
import net.minecraft.world.gen.stateprovider.RandomizedIntBlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;

import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class NConfiguredFeatures {
    public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Nyctophobia.MOD_ID, id));
    }

    public static void init() {}

    public static <FC extends FeatureConfig, F extends Feature<FC>> void register(
            Registerable<ConfiguredFeature<?, ?>> registerable,
            RegistryKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC config
    ) {
        registerable.register(key, new ConfiguredFeature<>(feature, config));
    }

    public static final RegistryKey<ConfiguredFeature<?, ?>> MOSS_CARPET_FEATURE = of("moss_carpet_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> COBWEB_FEATURE = of("cobweb_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BUSH_FEATURE = of("bush_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DEEP_DARK_FOREST_BUSH_FEATURE = of("deep_dark_forest_bush_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SOUL_LIGHT_FEATURE = of("soul_light_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_TREE_FEATURE = of("fallen_tree_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DEAD_CORAL_PATCH_FEATURE = of("dead_coral_patch_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_01_STRIPPED = of("small_spruce_tree_stripped_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_01 = of("small_spruce_tree_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_02_STRIPPED = of("small_spruce_tree_stripped_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_02 = of("small_spruce_tree_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_03_STRIPPED = of("small_spruce_tree_stripped_03");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_03 = of("small_spruce_tree_03");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_04_STRIPPED = of("small_spruce_tree_stripped_04");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_04 = of("small_spruce_tree_04");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_05_STRIPPED = of("small_spruce_tree_stripped_05");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_05 = of("small_spruce_tree_05");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_06_STRIPPED = of("small_spruce_tree_stripped_06");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_SPRUCE_TREE_06 = of("small_spruce_tree_06");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_BENT_SPRUCE_TREE_01_STRIPPED = of("small_bent_spruce_tree_stripped_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_BENT_SPRUCE_TREE_01 = of("small_bent_spruce_tree_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SPRUCE_TREE_STRIPPED = of("fallen_spruce_stripped_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FALLEN_SPRUCE_TREE = of("fallen_spruce_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_01_STRIPPED = of("large_spruce_tree_stripped_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_01 = of("large_spruce_tree_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_02_STRIPPED = of("large_spruce_tree_stripped_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_02 = of("large_spruce_tree_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_03_STRIPPED = of("large_spruce_tree_stripped_03");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_SPRUCE_TREE_03 = of("large_spruce_tree_03");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_BENT_SPRUCE_TREE_01_STRIPPED = of("large_bent_spruce_tree_stripped_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_BENT_SPRUCE_TREE_01 = of("large_bent_spruce_tree_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_BENT_SPRUCE_TREE_02_STRIPPED = of("large_bent_spruce_tree_stripped_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LARGE_BENT_SPRUCE_TREE_02 = of("large_bent_spruce_tree_02");

    public static final RegistryKey<ConfiguredFeature<?, ?>> DEEP_DARK_OAK = of("deep_dark_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MARSH_CANDLE_FEATURE = of("marsh_candle_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MARSH_ROOTS_FEATURE = of("marsh_roots_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MARSH_POOL_FEATURE = of("marsh_pool_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MARSH_THICKET_FEATURE = of("marsh_thicket_feature");

    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_SMALL_01 = of("burnt_tree_small_01");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_SMALL_02 = of("burnt_tree_small_02");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_BENT = of("burnt_tree_bent");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_LARGE_BENT = of("burnt_tree_large_bent");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_LARGE = of("burnt_tree_large");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_TREE_FALLEN = of("burnt_tree_fallen");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_LICHEN_FEATURE = of("burnt_lichen_feature");
    public static final RegistryKey<ConfiguredFeature<?, ?>> TG_PATCH_LARGE_FERN = of("tg_patch_large_fern_config");
    public static final RegistryKey<ConfiguredFeature<?, ?>> TG_PATCH_LEAVES = of("tg_patch_leaves_config");
    public static final RegistryKey<ConfiguredFeature<?, ?>> TG_PATCH_MEADOW_FLOWER = of("tg_patch_meadow_flower_config");

    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_TUFF = of("lightless_depths_tuff");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_FLOOR = of("lightless_depths_floor");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_COBWEB = of("lightless_depths_cobweb");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_LAKE = of("lightless_depths_lake");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_SMOOTH_BASALT = of("lightless_depths_smooth_basalt");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_DEEPSLATE = of("lightless_depths_deepslate");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_BASALT_PILLAR = of("lightless_depths_basalt_pillar");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_SCULK = of("lightless_depths_sculk");
    public static final RegistryKey<ConfiguredFeature<?, ?>> LIGHTLESS_DEPTHS_SCULK_VEIN = of("lightless_depths_sculk_vein");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_CALCITE = of("bone_pits_calcite");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_TUFF = of("bone_pits_tuff");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_FOSSIL = of("bone_pits_fossil");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_FLOOR = of("bone_pits_floor");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_CEILING = of("bone_pits_ceiling");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_BONE_COLUMN = of("bone_pits_bone_column");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_BONE_STUMP = of("bone_pits_bone_stump");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_BONE_HEAP = of("bone_pits_bone_heap");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_GIANT_SKELETON = of("bone_pits_giant_skeleton");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BONE_PITS_GIANT_SKELETON_DIAMONDS = of("bone_pits_giant_skeleton_diamonds");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROOT_CELLAR_CEILING = of("root_cellar_ceiling");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROOT_CELLAR_FLOOR = of("root_cellar_floor");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROOT_CELLAR_HANGING_ROOTS = of("root_cellar_hanging_roots");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROOT_CELLAR_ROOT_COLUMN = of("root_cellar_root_column");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DROWNED_GROTTO_GRAVEL = of("drowned_grotto_gravel");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DROWNED_GROTTO_CORAL_FAN = of("drowned_grotto_coral_fan");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DROWNED_GROTTO_WATER_PLANTS = of("drowned_grotto_water_plants");

    private static final int GIANT_SKELETON_COUNT = 7;

    private static NTreeFeatureConfig burntTree() {
        return new NTreeFeatureConfig(Blocks.POLISHED_BASALT.getDefaultState(), Blocks.OAK_LEAVES.getDefaultState());
    }

    public static <FC extends FeatureConfig, F extends Feature<FC>> ConfiguredFeature<FC, ?> configureFeature(
            F feature,
            FC config
    ) {
        return new ConfiguredFeature<>(feature, config);
    }

    public static <FC extends FeatureConfig, F extends Feature<FC>> ConfiguredFeature<FC, ?> configureFeature(
            Supplier<F> feature,
            FC config
    ) {
        return new ConfiguredFeature<>(feature.get(), config);
    }

    public static void populate(NRegistryContext<ConfiguredFeature<?, ?>> entries) {
        entries.add(MOSS_CARPET_FEATURE, configureFeature(NFeatures.MOSS_CARPET_FEATURE, FeatureConfig.DEFAULT));
        entries.add(COBWEB_FEATURE, configureFeature(NFeatures.COBWEB_FEATURE, FeatureConfig.DEFAULT));
        entries.add(BUSH_FEATURE, configureFeature(NFeatures.BUSH_FEATURE, FeatureConfig.DEFAULT));
        entries.add(DEEP_DARK_FOREST_BUSH_FEATURE, configureFeature(NFeatures.DEEP_DARK_FOREST_BUSH_FEATURE, FeatureConfig.DEFAULT));
        entries.add(SOUL_LIGHT_FEATURE, configureFeature(NFeatures.SOUL_LIGHT_FEATURE, FeatureConfig.DEFAULT));
        entries.add(FALLEN_TREE_FEATURE, configureFeature(NFeatures.FALLEN_TREE_FEATURE, FeatureConfig.DEFAULT));
        entries.add(DEAD_CORAL_PATCH_FEATURE, configureFeature(NFeatures.DEAD_CORAL_PATCH_FEATURE, FeatureConfig.DEFAULT));

        entries.add(SMALL_SPRUCE_TREE_01_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_01, configureFeature(NFeatures.SMALL_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_02_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_02, configureFeature(NFeatures.SMALL_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_03_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_03, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_03, configureFeature(NFeatures.SMALL_SPRUCE_TREE_03, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_04_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_04, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_04, configureFeature(NFeatures.SMALL_SPRUCE_TREE_04, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_05_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_05, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_05, configureFeature(NFeatures.SMALL_SPRUCE_TREE_05, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_06_STRIPPED, configureFeature(NFeatures.SMALL_SPRUCE_TREE_06, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_SPRUCE_TREE_06, configureFeature(NFeatures.SMALL_SPRUCE_TREE_06, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_BENT_SPRUCE_TREE_01_STRIPPED, configureFeature(NFeatures.SMALL_BENT_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(SMALL_BENT_SPRUCE_TREE_01, configureFeature(NFeatures.SMALL_BENT_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(FALLEN_SPRUCE_TREE_STRIPPED, configureFeature(NFeatures.FALLEN_SPRUCE_TREE, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(FALLEN_SPRUCE_TREE, configureFeature(NFeatures.FALLEN_SPRUCE_TREE, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_01_STRIPPED, configureFeature(NFeatures.LARGE_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_01, configureFeature(NFeatures.LARGE_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_02_STRIPPED, configureFeature(NFeatures.LARGE_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_02, configureFeature(NFeatures.LARGE_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_03_STRIPPED, configureFeature(NFeatures.LARGE_SPRUCE_TREE_03, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_SPRUCE_TREE_03, configureFeature(NFeatures.LARGE_SPRUCE_TREE_03, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_01_STRIPPED, configureFeature(NFeatures.LARGE_BENT_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_01, configureFeature(NFeatures.LARGE_BENT_SPRUCE_TREE_01, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_02_STRIPPED, configureFeature(NFeatures.LARGE_BENT_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_02, configureFeature(NFeatures.LARGE_BENT_SPRUCE_TREE_02, new NTreeFeatureConfig(Blocks.SPRUCE_LOG.getDefaultState(), Blocks.SPRUCE_LEAVES.getDefaultState())));

        entries.add(DEEP_DARK_OAK, configureFeature(Feature.TREE, (new TreeFeatureConfig.Builder(BlockStateProvider.of(Blocks.DARK_OAK_LOG), new DeepDarkOakTrunkPlacer(13, 4, 2), BlockStateProvider.of(Blocks.DARK_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantIntProvider.create(0), ConstantIntProvider.create(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()))).ignoreVines().build()));
        entries.add(BURNT_TREE_SMALL_01, configureFeature(NFeatures.SMALL_SPRUCE_TREE_01, burntTree()));
        entries.add(BURNT_TREE_SMALL_02, configureFeature(NFeatures.SMALL_SPRUCE_TREE_03, burntTree()));
        entries.add(BURNT_TREE_BENT, configureFeature(NFeatures.SMALL_BENT_SPRUCE_TREE_01, burntTree()));
        entries.add(BURNT_TREE_LARGE_BENT, configureFeature(NFeatures.LARGE_BENT_SPRUCE_TREE_01, burntTree()));
        entries.add(BURNT_TREE_LARGE, configureFeature(NFeatures.LARGE_SPRUCE_TREE_01, burntTree()));
        entries.add(BURNT_TREE_FALLEN, configureFeature(NFeatures.FALLEN_BURNT_TREE, burntTree()));

        entries.add(
                BURNT_LICHEN_FEATURE,
                configureFeature(
                        Feature.MULTIFACE_GROWTH,
                        new MultifaceGrowthFeatureConfig(
                                (MultifaceGrowthBlock) Blocks.GLOW_LICHEN,
                                20,
                                false,
                                true,
                                true,
                                0.5F,
                                RegistryEntryList.of(
                                        Blocks.POLISHED_BASALT.getRegistryEntry(),
                                        Blocks.BLACKSTONE.getRegistryEntry(),
                                        Blocks.BASALT.getRegistryEntry()
                                )
                        )
                )
        );

        entries.add(MARSH_CANDLE_FEATURE, configureFeature(NFeatures.FLOATING_CANDLE_FEATURE, FeatureConfig.DEFAULT));
        entries.add(MARSH_ROOTS_FEATURE, configureFeature(NFeatures.MARSH_ROOTS_FEATURE, FeatureConfig.DEFAULT));
        entries.add(MARSH_POOL_FEATURE, configureFeature(NFeatures.MARSH_POOL_FEATURE, FeatureConfig.DEFAULT));
        entries.add(MARSH_THICKET_FEATURE, configureFeature(NFeatures.MARSH_THICKET_FEATURE, FeatureConfig.DEFAULT));

        entries.add(TG_PATCH_LARGE_FERN, configureFeature(Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(96, 7, 3, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.LARGE_FERN))))));
        entries.add(TG_PATCH_LEAVES, configureFeature(Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(64, 6, 0, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.OAK_LEAVES.getDefaultState().with(Properties.PERSISTENT, true)))))));
        entries.add(TG_PATCH_MEADOW_FLOWER, configureFeature(Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(96, 6, 2, PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(new DualNoiseBlockStateProvider(new Range(1, 3), new DoublePerlinNoiseSampler.NoiseParameters(-10, 1.0D), 1.0F, 2345L, new DoublePerlinNoiseSampler.NoiseParameters(-3, 1.0D, new double[0]), 1.0F, List.of(Blocks.TALL_GRASS.getDefaultState(), Blocks.ALLIUM.getDefaultState(), Blocks.POPPY.getDefaultState(), Blocks.AZURE_BLUET.getDefaultState(), Blocks.DANDELION.getDefaultState(), Blocks.CORNFLOWER.getDefaultState(), Blocks.OXEYE_DAISY.getDefaultState(), Blocks.SHORT_GRASS.getDefaultState())))))));

        populateCaveFeatures(entries);
    }

    private static void populateCaveFeatures(NRegistryContext<ConfiguredFeature<?, ?>> entries) {
        entries.add(LIGHTLESS_DEPTHS_TUFF, configureFeature(Feature.ORE, baseStoneOre(Blocks.TUFF, 64)));
        entries.add(
                LIGHTLESS_DEPTHS_FLOOR,
                vegetationPatch(
                        BlockTags.BASE_STONE_OVERWORLD,
                        BlockStateProvider.of(Blocks.COBBLED_DEEPSLATE),
                        blockEntry(BlockStateProvider.of(Blocks.COBWEB)),
                        VerticalSurfaceType.FLOOR,
                        ConstantIntProvider.create(1),
                        0.08F,
                        UniformIntProvider.create(2, 4)
                )
        );
        entries.add(LIGHTLESS_DEPTHS_COBWEB, configureFeature(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(BlockStateProvider.of(Blocks.COBWEB))));
        entries.add(
                LIGHTLESS_DEPTHS_LAKE,
                configureFeature(
                        Feature.LAKE,
                        new LakeFeature.Config(BlockStateProvider.of(Blocks.WATER), BlockStateProvider.of(Blocks.SMOOTH_BASALT))
                )
        );
        entries.add(LIGHTLESS_DEPTHS_SMOOTH_BASALT, configureFeature(Feature.ORE, baseStoneOre(Blocks.SMOOTH_BASALT, 64)));
        entries.add(LIGHTLESS_DEPTHS_DEEPSLATE, configureFeature(Feature.ORE, baseStoneOre(Blocks.DEEPSLATE, 64)));

        // The test looks one block back, so a tall column fills up to the cave ceiling.
        BlockColumnFeatureConfig basaltColumn = new BlockColumnFeatureConfig(
                List.of(BlockColumnFeatureConfig.createLayer(
                        new WeightedListIntProvider(DataPool.<IntProvider>builder()
                                .add(UniformIntProvider.create(20, 48), 4)
                                .add(UniformIntProvider.create(1, 5), 1)
                                .build()),
                        BlockStateProvider.of(Blocks.BASALT)
                )),
                Direction.UP,
                BlockPredicate.matchingBlocks(new Vec3i(0, -1, 0), Blocks.AIR, Blocks.CAVE_AIR),
                false
        );
        entries.add(
                LIGHTLESS_DEPTHS_BASALT_PILLAR,
                configureFeature(
                        Feature.RANDOM_PATCH,
                        new RandomPatchFeatureConfig(
                                16,
                                2,
                                0,
                                PlacedFeatures.createEntry(
                                        Feature.BLOCK_COLUMN,
                                        basaltColumn,
                                        BlockFilterPlacementModifier.of(BlockPredicate.allOf(
                                                BlockPredicate.IS_AIR,
                                                BlockPredicate.solid(new Vec3i(0, -1, 0))
                                        ))
                                )
                        )
                )
        );

        entries.add(LIGHTLESS_DEPTHS_SCULK_VEIN, configureFeature(Feature.MULTIFACE_GROWTH, sculkVeins()));
        entries.add(
                LIGHTLESS_DEPTHS_SCULK,
                vegetationPatch(
                        BlockTags.SCULK_REPLACEABLE,
                        BlockStateProvider.of(Blocks.SCULK),
                        PlacedFeatures.createEntry(Feature.MULTIFACE_GROWTH, sculkVeins()),
                        VerticalSurfaceType.FLOOR,
                        ConstantIntProvider.create(1),
                        0.15F,
                        UniformIntProvider.create(2, 5)
                )
        );

        entries.add(BONE_PITS_CALCITE, configureFeature(Feature.ORE, baseStoneOre(Blocks.CALCITE, 48)));
        entries.add(BONE_PITS_TUFF, configureFeature(Feature.ORE, baseStoneOre(Blocks.TUFF, 48)));
        entries.add(
                BONE_PITS_FOSSIL,
                configureFeature(
                        Feature.FOSSIL,
                        new FossilFeatureConfig(
                                fossilTemplates(""),
                                fossilTemplates("_coal"),
                                entries.ref(StructureProcessorLists.FOSSIL_ROT),
                                entries.ref(StructureProcessorLists.FOSSIL_COAL),
                                4
                        )
                )
        );

        RegistryEntry<PlacedFeature> skull = blockEntry(new RandomizedIntBlockStateProvider(
                BlockStateProvider.of(Blocks.SKELETON_SKULL),
                Properties.ROTATION,
                UniformIntProvider.create(0, 15)
        ));
        WeightedBlockStateProvider calciteGround = new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                .add(Blocks.CALCITE.getDefaultState(), 3)
                .add(Blocks.TUFF.getDefaultState(), 1));
        entries.add(
                BONE_PITS_FLOOR,
                vegetationPatch(
                        BlockTags.BASE_STONE_OVERWORLD,
                        calciteGround,
                        skull,
                        VerticalSurfaceType.FLOOR,
                        ConstantIntProvider.create(1),
                        0.03F,
                        UniformIntProvider.create(3, 6)
                )
        );
        entries.add(
                BONE_PITS_CEILING,
                vegetationPatch(
                        BlockTags.BASE_STONE_OVERWORLD,
                        BlockStateProvider.of(Blocks.CALCITE),
                        skull,
                        VerticalSurfaceType.CEILING,
                        UniformIntProvider.create(1, 2),
                        0.0F,
                        UniformIntProvider.create(2, 4)
                )
        );

        entries.add(
                ROOT_CELLAR_CEILING,
                vegetationPatch(
                        BlockTags.MOSS_REPLACEABLE,
                        new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                                .add(Blocks.ROOTED_DIRT.getDefaultState(), 4)
                                .add(Blocks.MANGROVE_ROOTS.getDefaultState(), 1)),
                        blockEntry(BlockStateProvider.of(Blocks.HANGING_ROOTS)),
                        VerticalSurfaceType.CEILING,
                        UniformIntProvider.create(1, 2),
                        0.5F,
                        UniformIntProvider.create(3, 6)
                )
        );

        RegistryEntry<PlacedFeature> floorVegetation = PlacedFeatures.createEntry(
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfig(
                        List.of(
                                new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(TreeConfiguredFeatures.HUGE_BROWN_MUSHROOM), new PlacementModifier[0]), 0.04F),
                                new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(TreeConfiguredFeatures.HUGE_RED_MUSHROOM), new PlacementModifier[0]), 0.04F)
                        ),
                        blockEntry(new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                                .add(Blocks.MOSS_CARPET.getDefaultState(), 4)
                                .add(Blocks.BROWN_MUSHROOM.getDefaultState(), 2)
                                .add(Blocks.RED_MUSHROOM.getDefaultState(), 1)))
                ),
                new PlacementModifier[0]
        );
        entries.add(
                ROOT_CELLAR_FLOOR,
                vegetationPatch(
                        BlockTags.MOSS_REPLACEABLE,
                        new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                                .add(Blocks.ROOTED_DIRT.getDefaultState(), 2)
                                .add(Blocks.PODZOL.getDefaultState(), 3)
                                .add(Blocks.COARSE_DIRT.getDefaultState(), 2)
                                .add(Blocks.MOSS_BLOCK.getDefaultState(), 3)),
                        floorVegetation,
                        VerticalSurfaceType.FLOOR,
                        ConstantIntProvider.create(1),
                        0.4F,
                        UniformIntProvider.create(3, 6)
                )
        );

        entries.add(
                ROOT_CELLAR_HANGING_ROOTS,
                configureFeature(
                        Feature.BLOCK_COLUMN,
                        new BlockColumnFeatureConfig(
                                List.of(BlockColumnFeatureConfig.createLayer(
                                        new WeightedListIntProvider(DataPool.<IntProvider>builder()
                                                .add(UniformIntProvider.create(3, 6), 4)
                                                .add(UniformIntProvider.create(6, 12), 2)
                                                .build()),
                                        BlockStateProvider.of(Blocks.MANGROVE_ROOTS)
                                )),
                                Direction.DOWN,
                                BlockPredicate.IS_AIR,
                                false
                        )
                )
        );
        entries.add(ROOT_CELLAR_ROOT_COLUMN, configureFeature(NFeatures.BRAIDED_ROOTS_FEATURE, FeatureConfig.DEFAULT));

        entries.add(
                BONE_PITS_BONE_COLUMN,
                boneColumn(
                        new WeightedListIntProvider(DataPool.<IntProvider>builder()
                                .add(UniformIntProvider.create(2, 5), 3)
                                .add(UniformIntProvider.create(6, 14), 2)
                                .build()),
                        Direction.DOWN,
                        1
                )
        );
        entries.add(BONE_PITS_BONE_STUMP, boneColumn(UniformIntProvider.create(1, 3), Direction.UP, -1));
        entries.add(BONE_PITS_BONE_HEAP, configureFeature(NFeatures.BONE_HEAP_FEATURE, FeatureConfig.DEFAULT));
        entries.add(BONE_PITS_GIANT_SKELETON, giantSkeleton(entries, StructureProcessorLists.FOSSIL_COAL));
        entries.add(BONE_PITS_GIANT_SKELETON_DIAMONDS, giantSkeleton(entries, NProcessorLists.GIANT_SKELETON_DIAMONDS));

        entries.add(DROWNED_GROTTO_GRAVEL, configureFeature(Feature.ORE, baseStoneOre(Blocks.GRAVEL, 33)));
        entries.add(DROWNED_GROTTO_CORAL_FAN, configureFeature(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(waterloggedDeadCorals())));
        entries.add(
                DROWNED_GROTTO_WATER_PLANTS,
                configureFeature(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockFeatureConfig(new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                                .add(Blocks.SEAGRASS.getDefaultState(), 3)
                                .add(Blocks.KELP.getDefaultState().with(Properties.AGE_25, 25), 1)))
                )
        );
    }

    private static RegistryEntry<PlacedFeature> blockEntry(BlockStateProvider provider) {
        return PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(provider), new PlacementModifier[0]);
    }

    private static MultifaceGrowthFeatureConfig sculkVeins() {
        return new MultifaceGrowthFeatureConfig(
                (MultifaceGrowthBlock) Blocks.SCULK_VEIN,
                12,
                true,
                true,
                true,
                0.5F,
                RegistryEntryList.of(
                        Block::getRegistryEntry,
                        Blocks.STONE,
                        Blocks.DEEPSLATE,
                        Blocks.COBBLED_DEEPSLATE,
                        Blocks.TUFF,
                        Blocks.SMOOTH_BASALT,
                        Blocks.BASALT,
                        Blocks.GRANITE,
                        Blocks.DIORITE,
                        Blocks.ANDESITE
                )
        );
    }

    private static OreFeatureConfig baseStoneOre(Block block, int size) {
        return new OreFeatureConfig(new TagMatchRuleTest(BlockTags.BASE_STONE_OVERWORLD), block.getDefaultState(), size);
    }

    private static ConfiguredFeature<VegetationPatchFeatureConfig, ?> vegetationPatch(
            TagKey<Block> replaceable,
            BlockStateProvider ground,
            RegistryEntry<PlacedFeature> vegetation,
            VerticalSurfaceType surface,
            IntProvider depth,
            float vegetationChance,
            IntProvider radius
    ) {
        return configureFeature(
                Feature.VEGETATION_PATCH,
                new VegetationPatchFeatureConfig(replaceable, ground, vegetation, surface, depth, 0.0F, 5, vegetationChance, radius, 0.3F)
        );
    }

    private static List<Identifier> fossilTemplates(String suffix) {
        return Stream.of("spine_1", "spine_2", "spine_3", "spine_4", "skull_1", "skull_2", "skull_3", "skull_4")
                .map(name -> Identifier.ofVanilla("fossil/" + name + suffix))
                .toList();
    }

    private static ConfiguredFeature<BlockColumnFeatureConfig, ?> boneColumn(
            IntProvider height,
            Direction direction,
            int testOffsetY
    ) {
        return configureFeature(
                Feature.BLOCK_COLUMN,
                new BlockColumnFeatureConfig(
                        List.of(BlockColumnFeatureConfig.createLayer(height, BlockStateProvider.of(Blocks.BONE_BLOCK))),
                        direction,
                        BlockPredicate.matchingBlocks(new Vec3i(0, testOffsetY, 0), Blocks.AIR, Blocks.CAVE_AIR),
                        false
                )
        );
    }

    private static ConfiguredFeature<FossilFeatureConfig, ?> giantSkeleton(
            NRegistryContext<ConfiguredFeature<?, ?>> entries,
            RegistryKey<StructureProcessorList> overlayProcessors
    ) {
        return configureFeature(
                Feature.FOSSIL,
                new FossilFeatureConfig(
                        giantSkeletonTemplates(""),
                        giantSkeletonTemplates("_coal"),
                        entries.ref(StructureProcessorLists.FOSSIL_ROT),
                        entries.ref(overlayProcessors),
                        4
                )
        );
    }

    private static List<Identifier> giantSkeletonTemplates(String suffix) {
        return IntStream.rangeClosed(1, GIANT_SKELETON_COUNT)
                .mapToObj(i -> Identifier.of(Nyctophobia.MOD_ID, "giant_skeleton/skeleton_" + i + suffix))
                .toList();
    }

    private static WeightedBlockStateProvider waterloggedDeadCorals() {
        DataPool.Builder<BlockState> pool = DataPool.builder();
        List.<Block>of(
                Blocks.DEAD_TUBE_CORAL_FAN,
                Blocks.DEAD_BRAIN_CORAL_FAN,
                Blocks.DEAD_BUBBLE_CORAL_FAN,
                Blocks.DEAD_FIRE_CORAL_FAN,
                Blocks.DEAD_HORN_CORAL_FAN,
                Blocks.DEAD_TUBE_CORAL,
                Blocks.DEAD_BRAIN_CORAL,
                Blocks.DEAD_BUBBLE_CORAL,
                Blocks.DEAD_FIRE_CORAL,
                Blocks.DEAD_HORN_CORAL
        ).forEach(block -> pool.add(block.getDefaultState().with(Properties.WATERLOGGED, true), 1));

        return new WeightedBlockStateProvider(pool);
    }
}
