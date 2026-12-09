package com.lion.nyctophobia.init;

import com.lion.nyctophobia.world.features.trees.*;
import com.lion.nyctophobia.Nyctophobia;
import com.lion.nyctophobia.world.features.trees.config.NTreeFeatureConfig;
import com.lion.nyctophobia.world.trunk.DeepDarkOakTrunkPlacer;
import com.lion.nyctophobia.data.NRegistryContext;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.BlockColumnFeature;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.FossilFeature;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.MultifaceGrowthFeature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.VegetationPatchFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.DarkOakFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.DualNoiseProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class NConfiguredFeatures {
    public static ResourceKey<Feature> of(String id) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Nyctophobia.MOD_ID, id));
    }

    public static void init() {}

    public static final ResourceKey<Feature> MOSS_CARPET_FEATURE = of("moss_carpet_feature");
    public static final ResourceKey<Feature> COBWEB_FEATURE = of("cobweb_feature");
    public static final ResourceKey<Feature> BUSH_FEATURE = of("bush_feature");
    public static final ResourceKey<Feature> DEEP_DARK_FOREST_BUSH_FEATURE = of("deep_dark_forest_bush_feature");
    public static final ResourceKey<Feature> SOUL_LIGHT_FEATURE = of("soul_light_feature");
    public static final ResourceKey<Feature> FALLEN_TREE_FEATURE = of("fallen_tree_feature");
    public static final ResourceKey<Feature> DEAD_CORAL_PATCH_FEATURE = of("dead_coral_patch_feature");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_01_STRIPPED = of("small_spruce_tree_stripped_01");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_01 = of("small_spruce_tree_01");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_02_STRIPPED = of("small_spruce_tree_stripped_02");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_02 = of("small_spruce_tree_02");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_03_STRIPPED = of("small_spruce_tree_stripped_03");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_03 = of("small_spruce_tree_03");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_04_STRIPPED = of("small_spruce_tree_stripped_04");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_04 = of("small_spruce_tree_04");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_05_STRIPPED = of("small_spruce_tree_stripped_05");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_05 = of("small_spruce_tree_05");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_06_STRIPPED = of("small_spruce_tree_stripped_06");
    public static final ResourceKey<Feature> SMALL_SPRUCE_TREE_06 = of("small_spruce_tree_06");
    public static final ResourceKey<Feature> SMALL_BENT_SPRUCE_TREE_01_STRIPPED = of("small_bent_spruce_tree_stripped_01");
    public static final ResourceKey<Feature> SMALL_BENT_SPRUCE_TREE_01 = of("small_bent_spruce_tree_01");
    public static final ResourceKey<Feature> FALLEN_SPRUCE_TREE_STRIPPED = of("fallen_spruce_stripped_tree");
    public static final ResourceKey<Feature> FALLEN_SPRUCE_TREE = of("fallen_spruce_tree");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_01_STRIPPED = of("large_spruce_tree_stripped_01");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_01 = of("large_spruce_tree_01");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_02_STRIPPED = of("large_spruce_tree_stripped_02");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_02 = of("large_spruce_tree_02");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_03_STRIPPED = of("large_spruce_tree_stripped_03");
    public static final ResourceKey<Feature> LARGE_SPRUCE_TREE_03 = of("large_spruce_tree_03");
    public static final ResourceKey<Feature> LARGE_BENT_SPRUCE_TREE_01_STRIPPED = of("large_bent_spruce_tree_stripped_01");
    public static final ResourceKey<Feature> LARGE_BENT_SPRUCE_TREE_01 = of("large_bent_spruce_tree_01");
    public static final ResourceKey<Feature> LARGE_BENT_SPRUCE_TREE_02_STRIPPED = of("large_bent_spruce_tree_stripped_02");
    public static final ResourceKey<Feature> LARGE_BENT_SPRUCE_TREE_02 = of("large_bent_spruce_tree_02");

    public static final ResourceKey<Feature> DEEP_DARK_OAK = of("deep_dark_oak");
    public static final ResourceKey<Feature> MARSH_CANDLE_FEATURE = of("marsh_candle_feature");
    public static final ResourceKey<Feature> MARSH_ROOTS_FEATURE = of("marsh_roots_feature");
    public static final ResourceKey<Feature> MARSH_POOL_FEATURE = of("marsh_pool_feature");
    public static final ResourceKey<Feature> MARSH_THICKET_FEATURE = of("marsh_thicket_feature");

    public static final ResourceKey<Feature> BURNT_TREE_SMALL_01 = of("burnt_tree_small_01");
    public static final ResourceKey<Feature> BURNT_TREE_SMALL_02 = of("burnt_tree_small_02");
    public static final ResourceKey<Feature> BURNT_TREE_BENT = of("burnt_tree_bent");
    public static final ResourceKey<Feature> BURNT_TREE_LARGE_BENT = of("burnt_tree_large_bent");
    public static final ResourceKey<Feature> BURNT_TREE_LARGE = of("burnt_tree_large");
    public static final ResourceKey<Feature> BURNT_TREE_FALLEN = of("burnt_tree_fallen");
    public static final ResourceKey<Feature> BURNT_LICHEN_FEATURE = of("burnt_lichen_feature");
    public static final ResourceKey<Feature> TG_PATCH_LARGE_FERN = of("tg_patch_large_fern_config");
    public static final ResourceKey<Feature> TG_PATCH_LEAVES = of("tg_patch_leaves_config");
    public static final ResourceKey<Feature> TG_PATCH_MEADOW_FLOWER = of("tg_patch_meadow_flower_config");

    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_TUFF = of("lightless_depths_tuff");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_FLOOR = of("lightless_depths_floor");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_COBWEB = of("lightless_depths_cobweb");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_LAKE = of("lightless_depths_lake");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_SMOOTH_BASALT = of("lightless_depths_smooth_basalt");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_DEEPSLATE = of("lightless_depths_deepslate");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_BASALT_PILLAR = of("lightless_depths_basalt_pillar");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_SCULK = of("lightless_depths_sculk");
    public static final ResourceKey<Feature> LIGHTLESS_DEPTHS_SCULK_VEIN = of("lightless_depths_sculk_vein");
    public static final ResourceKey<Feature> BONE_PITS_CALCITE = of("bone_pits_calcite");
    public static final ResourceKey<Feature> BONE_PITS_TUFF = of("bone_pits_tuff");
    public static final ResourceKey<Feature> BONE_PITS_FOSSIL = of("bone_pits_fossil");
    public static final ResourceKey<Feature> BONE_PITS_FLOOR = of("bone_pits_floor");
    public static final ResourceKey<Feature> BONE_PITS_CEILING = of("bone_pits_ceiling");
    public static final ResourceKey<Feature> BONE_PITS_BONE_COLUMN = of("bone_pits_bone_column");
    public static final ResourceKey<Feature> BONE_PITS_BONE_STUMP = of("bone_pits_bone_stump");
    public static final ResourceKey<Feature> BONE_PITS_BONE_HEAP = of("bone_pits_bone_heap");
    public static final ResourceKey<Feature> BONE_PITS_GIANT_SKELETON = of("bone_pits_giant_skeleton");
    public static final ResourceKey<Feature> BONE_PITS_GIANT_SKELETON_DIAMONDS = of("bone_pits_giant_skeleton_diamonds");
    public static final ResourceKey<Feature> ROOT_CELLAR_CEILING = of("root_cellar_ceiling");
    public static final ResourceKey<Feature> ROOT_CELLAR_FLOOR = of("root_cellar_floor");
    public static final ResourceKey<Feature> ROOT_CELLAR_HANGING_ROOTS = of("root_cellar_hanging_roots");
    public static final ResourceKey<Feature> ROOT_CELLAR_ROOT_COLUMN = of("root_cellar_root_column");
    public static final ResourceKey<Feature> DROWNED_GROTTO_GRAVEL = of("drowned_grotto_gravel");
    public static final ResourceKey<Feature> DROWNED_GROTTO_CORAL_FAN = of("drowned_grotto_coral_fan");
    public static final ResourceKey<Feature> DROWNED_GROTTO_WATER_PLANTS = of("drowned_grotto_water_plants");

    private static final int GIANT_SKELETON_COUNT = 7;

    private static NTreeFeatureConfig burntTree() {
        return new NTreeFeatureConfig(Blocks.POLISHED_BASALT.defaultBlockState(), Blocks.OAK_LEAVES.defaultBlockState());
    }

    public static void populate(NRegistryContext<Feature> entries) {
        entries.add(MOSS_CARPET_FEATURE, NFeatures.MOSS_CARPET_FEATURE.get());
        entries.add(COBWEB_FEATURE, NFeatures.COBWEB_FEATURE.get());
        entries.add(BUSH_FEATURE, NFeatures.BUSH_FEATURE.get());
        entries.add(DEEP_DARK_FOREST_BUSH_FEATURE, NFeatures.DEEP_DARK_FOREST_BUSH_FEATURE.get());
        entries.add(SOUL_LIGHT_FEATURE, NFeatures.SOUL_LIGHT_FEATURE.get());
        entries.add(FALLEN_TREE_FEATURE, NFeatures.FALLEN_TREE_FEATURE.get());
        entries.add(DEAD_CORAL_PATCH_FEATURE, NFeatures.DEAD_CORAL_PATCH_FEATURE.get());

        entries.add(SMALL_SPRUCE_TREE_01_STRIPPED, new SmallSpruceTree01(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_01, new SmallSpruceTree01(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_02_STRIPPED, new SmallSpruceTree02(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_02, new SmallSpruceTree02(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_03_STRIPPED, new SmallSpruceTree03(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_03, new SmallSpruceTree03(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_04_STRIPPED, new SmallSpruceTree04(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_04, new SmallSpruceTree04(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_05_STRIPPED, new SmallSpruceTree05(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_05, new SmallSpruceTree05(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_06_STRIPPED, new SmallSpruceTree06(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_SPRUCE_TREE_06, new SmallSpruceTree06(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_BENT_SPRUCE_TREE_01_STRIPPED, new SmallBentSpruceTree01(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(SMALL_BENT_SPRUCE_TREE_01, new SmallBentSpruceTree01(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(FALLEN_SPRUCE_TREE_STRIPPED, new FallenSpruceTree(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState()), true));
        entries.add(FALLEN_SPRUCE_TREE, new FallenSpruceTree(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState()), true));
        entries.add(LARGE_SPRUCE_TREE_01_STRIPPED, new LargeSpruceTree01(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_SPRUCE_TREE_01, new LargeSpruceTree01(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_SPRUCE_TREE_02_STRIPPED, new LargeSpruceTree02(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_SPRUCE_TREE_02, new LargeSpruceTree02(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_SPRUCE_TREE_03_STRIPPED, new LargeSpruceTree03(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_SPRUCE_TREE_03, new LargeSpruceTree03(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_01_STRIPPED, new LargeBentSpruceTree01(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_01, new LargeBentSpruceTree01(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_02_STRIPPED, new LargeBentSpruceTree02(new NTreeFeatureConfig(Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));
        entries.add(LARGE_BENT_SPRUCE_TREE_02, new LargeBentSpruceTree02(new NTreeFeatureConfig(Blocks.SPRUCE_LOG.defaultBlockState(), Blocks.SPRUCE_LEAVES.defaultBlockState())));

        entries.add(DEEP_DARK_OAK, new TreeFeature.Builder(BlockStateProvider.of(Blocks.DARK_OAK_LOG), new DeepDarkOakTrunkPlacer(13, 4, 2), BlockStateProvider.of(Blocks.DARK_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()), entries.ref(BlockStateProviders.SOIL_BENEATH_TREE)).ignoreVines().build());
        entries.add(BURNT_TREE_SMALL_01, new SmallSpruceTree01(burntTree()));
        entries.add(BURNT_TREE_SMALL_02, new SmallSpruceTree03(burntTree()));
        entries.add(BURNT_TREE_BENT, new SmallBentSpruceTree01(burntTree()));
        entries.add(BURNT_TREE_LARGE_BENT, new LargeBentSpruceTree01(burntTree()));
        entries.add(BURNT_TREE_LARGE, new LargeSpruceTree01(burntTree()));
        entries.add(BURNT_TREE_FALLEN, new FallenSpruceTree(burntTree(), false));

        entries.add(
                BURNT_LICHEN_FEATURE,
                new MultifaceGrowthFeature(
                        Blocks.GLOW_LICHEN,
                        20,
                        false,
                        true,
                        true,
                        0.5F,
                        HolderSet.direct(Blocks.POLISHED_BASALT.builtInRegistryHolder(), Blocks.BLACKSTONE.builtInRegistryHolder(), Blocks.BASALT.builtInRegistryHolder())
                )
        );

        entries.add(MARSH_CANDLE_FEATURE, NFeatures.FLOATING_CANDLE_FEATURE.get());
        entries.add(MARSH_ROOTS_FEATURE, NFeatures.MARSH_ROOTS_FEATURE.get());
        entries.add(MARSH_POOL_FEATURE, NFeatures.MARSH_POOL_FEATURE.get());
        entries.add(MARSH_THICKET_FEATURE, NFeatures.MARSH_THICKET_FEATURE.get());

        entries.add(TG_PATCH_LARGE_FERN, new SimpleBlockFeature(BlockStateProvider.of(Blocks.LARGE_FERN)));
        entries.add(TG_PATCH_LEAVES, new SimpleBlockFeature(BlockStateProvider.of(Blocks.OAK_LEAVES.defaultBlockState().setValue(BlockStateProperties.PERSISTENT, true))));
        entries.add(TG_PATCH_MEADOW_FLOWER, new SimpleBlockFeature(new DualNoiseProvider(new InclusiveRange(1, 3), NormalNoise.createParity(-10, 1.0D), 1.0F, 2345L, NormalNoise.createParity(-3, 1.0D), 1.0F, List.of(Blocks.TALL_GRASS.defaultBlockState(), Blocks.ALLIUM.defaultBlockState(), Blocks.POPPY.defaultBlockState(), Blocks.AZURE_BLUET.defaultBlockState(), Blocks.DANDELION.defaultBlockState(), Blocks.CORNFLOWER.defaultBlockState(), Blocks.OXEYE_DAISY.defaultBlockState(), Blocks.SHORT_GRASS.defaultBlockState()))));

        populateCaveFeatures(entries);
    }

    private static void populateCaveFeatures(NRegistryContext<Feature> entries) {
        entries.add(LIGHTLESS_DEPTHS_TUFF, baseStoneOre(Blocks.TUFF, 64));
        entries.add(
                LIGHTLESS_DEPTHS_FLOOR,
                vegetationPatch(
                        entries,
                        BlockTags.BASE_STONE_OVERWORLD,
                        BlockStateProvider.of(Blocks.COBBLED_DEEPSLATE),
                        blockEntry(BlockStateProvider.of(Blocks.COBWEB)),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.08F,
                        UniformInt.of(2, 4)
                )
        );
        entries.add(LIGHTLESS_DEPTHS_COBWEB, new SimpleBlockFeature(BlockStateProvider.of(Blocks.COBWEB)));
        entries.add(
                LIGHTLESS_DEPTHS_LAKE,
                new LakeFeature(
                        BlockStateProvider.holderOf(Blocks.WATER),
                        BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT),
                        BlockPredicate.alwaysTrue(),
                        BlockPredicate.not(BlockPredicate.matchesTag(BlockTags.FEATURES_CANNOT_REPLACE)),
                        BlockPredicate.not(BlockPredicate.matchesTag(BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE))
                )
        );
        entries.add(LIGHTLESS_DEPTHS_SMOOTH_BASALT, baseStoneOre(Blocks.SMOOTH_BASALT, 64));
        entries.add(LIGHTLESS_DEPTHS_DEEPSLATE, baseStoneOre(Blocks.DEEPSLATE, 64));

        // The test looks one block back, so a tall column fills up to the cave ceiling.
        entries.add(
                LIGHTLESS_DEPTHS_BASALT_PILLAR,
                new BlockColumnFeature(
                        List.of(BlockColumnFeature.layer(
                                new WeightedListInt(WeightedList.<IntProvider>builder()
                                        .add(UniformInt.of(20, 48), 4)
                                        .add(UniformInt.of(1, 5), 1)
                                        .build()),
                                BlockStateProvider.of(Blocks.BASALT)
                        )),
                        Direction.UP,
                        BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), List.of(Blocks.AIR, Blocks.CAVE_AIR)),
                        false
                )
        );

        entries.add(LIGHTLESS_DEPTHS_SCULK_VEIN, sculkVeins());
        entries.add(
                LIGHTLESS_DEPTHS_SCULK,
                vegetationPatch(
                        entries,
                        BlockTags.SCULK_REPLACEABLE,
                        BlockStateProvider.of(Blocks.SCULK),
                        PlacementUtils.inlinePlaced(sculkVeins(), PlacementUtils.isEmpty()),
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.15F,
                        UniformInt.of(2, 5)
                )
        );

        entries.add(BONE_PITS_CALCITE, baseStoneOre(Blocks.CALCITE, 48));
        entries.add(BONE_PITS_TUFF, baseStoneOre(Blocks.TUFF, 48));
        entries.add(
                BONE_PITS_FOSSIL,
                new FossilFeature(
                        fossilTemplates(""),
                        fossilTemplates("_coal"),
                        entries.ref(ProcessorLists.FOSSIL_ROT),
                        entries.ref(ProcessorLists.FOSSIL_COAL),
                        4
                )
        );

        Holder<PlacedFeature> skull = blockEntry(new RandomizedIntStateProvider(
                BlockStateProvider.of(Blocks.SKELETON_SKULL),
                BlockStateProperties.ROTATION_16,
                UniformInt.of(0, 15)
        ));
        WeightedStateProvider calciteGround = new WeightedStateProvider(WeightedList.<BlockState>builder()
                .add(Blocks.CALCITE.defaultBlockState(), 3)
                .add(Blocks.TUFF.defaultBlockState(), 1));
        entries.add(
                BONE_PITS_FLOOR,
                vegetationPatch(
                        entries,
                        BlockTags.BASE_STONE_OVERWORLD,
                        calciteGround,
                        skull,
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.03F,
                        UniformInt.of(3, 6)
                )
        );
        entries.add(
                BONE_PITS_CEILING,
                vegetationPatch(
                        entries,
                        BlockTags.BASE_STONE_OVERWORLD,
                        BlockStateProvider.of(Blocks.CALCITE),
                        skull,
                        CaveSurface.CEILING,
                        UniformInt.of(1, 2),
                        0.0F,
                        UniformInt.of(2, 4)
                )
        );

        entries.add(
                BONE_PITS_BONE_COLUMN,
                boneColumn(
                        new WeightedListInt(WeightedList.<IntProvider>builder()
                                .add(UniformInt.of(2, 5), 3)
                                .add(UniformInt.of(6, 14), 2)
                                .build()),
                        Direction.DOWN,
                        1
                )
        );
        entries.add(BONE_PITS_BONE_STUMP, boneColumn(UniformInt.of(1, 3), Direction.UP, -1));
        entries.add(BONE_PITS_BONE_HEAP, NFeatures.BONE_HEAP_FEATURE.get());
        entries.add(BONE_PITS_GIANT_SKELETON, giantSkeleton(entries, ProcessorLists.FOSSIL_COAL));
        entries.add(BONE_PITS_GIANT_SKELETON_DIAMONDS, giantSkeleton(entries, NProcessorLists.GIANT_SKELETON_DIAMONDS));

        entries.add(
                ROOT_CELLAR_CEILING,
                vegetationPatch(
                        entries,
                        BlockTags.MOSS_REPLACEABLE,
                        new WeightedStateProvider(WeightedList.<BlockState>builder()
                                .add(Blocks.ROOTED_DIRT.defaultBlockState(), 4)
                                .add(Blocks.MANGROVE_ROOTS.defaultBlockState(), 1)),
                        blockEntry(BlockStateProvider.of(Blocks.HANGING_ROOTS)),
                        CaveSurface.CEILING,
                        UniformInt.of(1, 2),
                        0.5F,
                        UniformInt.of(3, 6)
                )
        );

        Holder<PlacedFeature> floorVegetation = PlacementUtils.inlinePlaced(
                new RandomSelectorFeature(
                        List.of(
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(entries.ref(TreeFeatures.HUGE_BROWN_MUSHROOM), new PlacementModifier[0]), 0.04F),
                                new WeightedPlacedFeature(PlacementUtils.inlinePlaced(entries.ref(TreeFeatures.HUGE_RED_MUSHROOM), new PlacementModifier[0]), 0.04F)
                        ),
                        blockEntry(new WeightedStateProvider(WeightedList.<BlockState>builder()
                                .add(Blocks.MOSS_CARPET.defaultBlockState(), 4)
                                .add(Blocks.BROWN_MUSHROOM.defaultBlockState(), 2)
                                .add(Blocks.RED_MUSHROOM.defaultBlockState(), 1)))
                ),
                new PlacementModifier[0]
        );
        entries.add(
                ROOT_CELLAR_FLOOR,
                vegetationPatch(
                        entries,
                        BlockTags.MOSS_REPLACEABLE,
                        new WeightedStateProvider(WeightedList.<BlockState>builder()
                                .add(Blocks.ROOTED_DIRT.defaultBlockState(), 2)
                                .add(Blocks.PODZOL.defaultBlockState(), 3)
                                .add(Blocks.COARSE_DIRT.defaultBlockState(), 2)
                                .add(Blocks.MOSS_BLOCK.defaultBlockState(), 3)),
                        floorVegetation,
                        CaveSurface.FLOOR,
                        ConstantInt.of(1),
                        0.4F,
                        UniformInt.of(3, 6)
                )
        );

        entries.add(
                ROOT_CELLAR_HANGING_ROOTS,
                new BlockColumnFeature(
                        List.of(BlockColumnFeature.layer(
                                new WeightedListInt(WeightedList.<IntProvider>builder()
                                        .add(UniformInt.of(3, 6), 4)
                                        .add(UniformInt.of(6, 12), 2)
                                        .build()),
                                BlockStateProvider.of(Blocks.MANGROVE_ROOTS)
                        )),
                        Direction.DOWN,
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        false
                )
        );
        entries.add(ROOT_CELLAR_ROOT_COLUMN, NFeatures.BRAIDED_ROOTS_FEATURE.get());

        entries.add(DROWNED_GROTTO_GRAVEL, baseStoneOre(Blocks.GRAVEL, 33));
        entries.add(DROWNED_GROTTO_CORAL_FAN, new SimpleBlockFeature(waterloggedDeadCorals()));
        entries.add(
                DROWNED_GROTTO_WATER_PLANTS,
                new SimpleBlockFeature(new WeightedStateProvider(WeightedList.<BlockState>builder()
                        .add(Blocks.SEAGRASS.defaultBlockState(), 3)
                        .add(Blocks.KELP.defaultBlockState().setValue(BlockStateProperties.AGE_25, 25), 1)))
        );
    }

    private static Holder<PlacedFeature> blockEntry(BlockStateProvider provider) {
        return PlacementUtils.inlinePlaced(new SimpleBlockFeature(provider), new PlacementModifier[0]);
    }

    private static MultifaceGrowthFeature sculkVeins() {
        return new MultifaceGrowthFeature(
                Blocks.SCULK_VEIN,
                12,
                true,
                true,
                true,
                0.5F,
                HolderSet.direct(
                        Block::builtInRegistryHolder,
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

    private static OreFeature baseStoneOre(Block block, int size) {
        return new OreFeature(new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD), block.defaultBlockState(), size);
    }

    private static VegetationPatchFeature vegetationPatch(
            NRegistryContext<Feature> entries,
            TagKey<Block> replaceable,
            BlockStateProvider ground,
            Holder<PlacedFeature> vegetation,
            CaveSurface surface,
            IntProvider depth,
            float vegetationChance,
            IntProvider radius
    ) {
        return new VegetationPatchFeature(
                entries.blocks().getOrThrow(replaceable),
                Holder.direct(ground),
                vegetation,
                surface,
                depth,
                0.0F,
                5,
                vegetationChance,
                radius,
                0.3F
        );
    }

    private static List<Identifier> fossilTemplates(String suffix) {
        return Stream.of("spine_1", "spine_2", "spine_3", "spine_4", "skull_1", "skull_2", "skull_3", "skull_4")
                .map(name -> Identifier.withDefaultNamespace("fossil/" + name + suffix))
                .toList();
    }

    private static BlockColumnFeature boneColumn(IntProvider height, Direction direction, int testOffsetY) {
        return new BlockColumnFeature(
                List.of(BlockColumnFeature.layer(height, BlockStateProvider.of(Blocks.BONE_BLOCK))),
                direction,
                BlockPredicate.matchesBlocks(new Vec3i(0, testOffsetY, 0), List.of(Blocks.AIR, Blocks.CAVE_AIR)),
                false
        );
    }

    private static FossilFeature giantSkeleton(
            NRegistryContext<Feature> entries,
            ResourceKey<StructureProcessorList> overlayProcessors
    ) {
        return new FossilFeature(
                giantSkeletonTemplates(""),
                giantSkeletonTemplates("_coal"),
                entries.ref(ProcessorLists.FOSSIL_ROT),
                entries.ref(overlayProcessors),
                4
        );
    }

    private static List<Identifier> giantSkeletonTemplates(String suffix) {
        return IntStream.rangeClosed(1, GIANT_SKELETON_COUNT)
                .mapToObj(i -> Identifier.fromNamespaceAndPath(Nyctophobia.MOD_ID, "giant_skeleton/skeleton_" + i + suffix))
                .toList();
    }

    private static WeightedStateProvider waterloggedDeadCorals() {
        WeightedList.Builder<BlockState> pool = WeightedList.builder();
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
        ).forEach(block -> pool.add(block.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true), 1));

        return new WeightedStateProvider(pool);
    }
}
