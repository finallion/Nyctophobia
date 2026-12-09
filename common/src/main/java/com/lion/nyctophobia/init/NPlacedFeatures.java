package com.lion.nyctophobia.init;

import com.lion.nyctophobia.Nyctophobia;
import com.lion.nyctophobia.data.NRegistryContext;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class NPlacedFeatures {

    public static void init() {}

    public static RegistryKey<PlacedFeature> of(String id) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(Nyctophobia.MOD_ID, id));
    }

    public static final RegistryKey<PlacedFeature> MOSS_CARPET_FEATURE = of("moss_carpet_feature");
    public static final RegistryKey<PlacedFeature> COBWEB_FEATURE = of("cobweb_feature");
    public static final RegistryKey<PlacedFeature> BUSH_FEATURE = of("bush_feature");
    public static final RegistryKey<PlacedFeature> DEEP_DARK_FOREST_BUSH_FEATURE = of("deep_dark_forest_bush_feature");
    public static final RegistryKey<PlacedFeature> SOUL_LIGHT_FEATURE = of("soul_light_feature");
    public static final RegistryKey<PlacedFeature> FALLEN_TREE_FEATURE = of("fallen_tree_feature");
    public static final RegistryKey<PlacedFeature> DEAD_CORAL_PATCH_FEATURE = of("dead_coral_patch_feature");
    public static final RegistryKey<PlacedFeature> DEEP_DARK_OAK = of("deep_dark_oak");
    public static final RegistryKey<PlacedFeature> MARSH_CANDLE_FEATURE = of("marsh_candle_feature");
    public static final RegistryKey<PlacedFeature> MARSH_ROOTS_PLACED = of("marsh_roots");
    public static final RegistryKey<PlacedFeature> MARSH_POOL_PLACED = of("marsh_pool");
    public static final RegistryKey<PlacedFeature> MARSH_THICKET_PLACED = of("marsh_thicket");
    public static final RegistryKey<PlacedFeature> TG_PATCH_LARGE_FERN = of("tg_patch_large_fern_config");
    public static final RegistryKey<PlacedFeature> TG_PATCH_LEAVES = of("tg_patch_leaves_config");
    public static final RegistryKey<PlacedFeature> TG_PATCH_MEADOW_FLOWER = of("tg_patch_meadow_flower_config");

    public static final RegistryKey<PlacedFeature> HAUNTED_FOREST_TREES_PLACED = of("haunted_forest_trees");
    public static final RegistryKey<PlacedFeature> ERODED_HAUNTED_FOREST_TREES_PLACED = of("eroded_haunted_forest_trees");
    public static final RegistryKey<PlacedFeature> BURNT_FOREST_TREES_PLACED = of("burnt_forest_trees");
    public static final RegistryKey<PlacedFeature> BURNT_LICHEN_FEATURE = of("burnt_lichen_feature");
    public static final RegistryKey<PlacedFeature> ANCIENT_DEAD_REEF_VEGETATION_PLACED = of("ancient_dead_reef_vegetation");
    public static final RegistryKey<PlacedFeature> ANCIENT_DEAD_REEF_WATER_VEGETATION_PLACED = of("ancient_dead_reef_water_vegetation");
    public static final RegistryKey<PlacedFeature> DEEP_DARK_FOREST_VEGETATION_PLACED = of("deep_dark_forest_vegetation");

    public static final RegistryKey<ConfiguredFeature<?, ?>> HAUNTED_FOREST_TREES = NConfiguredFeatures.of("haunted_forest_trees");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ERODED_HAUNTED_FOREST_TREES = NConfiguredFeatures.of("eroded_haunted_forest_trees");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BURNT_FOREST_TREES = NConfiguredFeatures.of("burnt_forest_trees");
    
    public static final RegistryKey<ConfiguredFeature<?, ?>> ANCIENT_DEAD_REEF_VEGETATION = NConfiguredFeatures.of("ancient_dead_reef_vegetation");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DEEP_DARK_FOREST_VEGETATION = NConfiguredFeatures.of("deep_dark_forest_vegetation");

    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_01_STRIPPED = of("small_spruce_tree_stripped_01");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_01 = of("small_spruce_tree_01");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_02_STRIPPED = of("small_spruce_tree_stripped_02");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_02 = of("small_spruce_tree_02");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_03_STRIPPED = of("small_spruce_tree_stripped_03");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_03 = of("small_spruce_tree_03");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_04_STRIPPED = of("small_spruce_tree_stripped_04");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_04 = of("small_spruce_tree_04");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_05_STRIPPED = of("small_spruce_tree_stripped_05");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_05 = of("small_spruce_tree_05");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_06_STRIPPED = of("small_spruce_tree_stripped_06");
    public static final RegistryKey<PlacedFeature> SMALL_SPRUCE_TREE_06 = of("small_spruce_tree_06");
    public static final RegistryKey<PlacedFeature> SMALL_BENT_SPRUCE_TREE_01_STRIPPED = of("small_bent_spruce_tree_stripped_01");
    public static final RegistryKey<PlacedFeature> SMALL_BENT_SPRUCE_TREE_01 = of("small_bent_spruce_tree_01");
    public static final RegistryKey<PlacedFeature> FALLEN_SPRUCE_TREE_STRIPPED = of("fallen_spruce_stripped_tree");
    public static final RegistryKey<PlacedFeature> FALLEN_SPRUCE_TREE = of("fallen_spruce_tree");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_01_STRIPPED = of("large_spruce_tree_stripped_01");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_01 = of("large_spruce_tree_01");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_02_STRIPPED = of("large_spruce_tree_stripped_02");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_02 = of("large_spruce_tree_02");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_03_STRIPPED = of("large_spruce_tree_stripped_03");
    public static final RegistryKey<PlacedFeature> LARGE_SPRUCE_TREE_03 = of("large_spruce_tree_03");
    public static final RegistryKey<PlacedFeature> LARGE_BENT_SPRUCE_TREE_01_STRIPPED = of("large_bent_spruce_tree_stripped_01");
    public static final RegistryKey<PlacedFeature> LARGE_BENT_SPRUCE_TREE_01 = of("large_bent_spruce_tree_01");
    public static final RegistryKey<PlacedFeature> LARGE_BENT_SPRUCE_TREE_02_STRIPPED = of("large_bent_spruce_tree_stripped_02");
    public static final RegistryKey<PlacedFeature> LARGE_BENT_SPRUCE_TREE_02 = of("large_bent_spruce_tree_02");

    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_TUFF = of("lightless_depths_tuff");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_FLOOR = of("lightless_depths_floor");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_COBWEB = of("lightless_depths_cobweb");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_LAKE = of("lightless_depths_lake");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_SMOOTH_BASALT = of("lightless_depths_smooth_basalt");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_DEEPSLATE = of("lightless_depths_deepslate");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_BASALT_PILLAR = of("lightless_depths_basalt_pillar");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_SCULK = of("lightless_depths_sculk");
    public static final RegistryKey<PlacedFeature> LIGHTLESS_DEPTHS_SCULK_VEIN = of("lightless_depths_sculk_vein");
    public static final RegistryKey<PlacedFeature> BONE_PITS_CALCITE = of("bone_pits_calcite");
    public static final RegistryKey<PlacedFeature> BONE_PITS_TUFF = of("bone_pits_tuff");
    public static final RegistryKey<PlacedFeature> BONE_PITS_FOSSIL = of("bone_pits_fossil");
    public static final RegistryKey<PlacedFeature> BONE_PITS_FLOOR = of("bone_pits_floor");
    public static final RegistryKey<PlacedFeature> BONE_PITS_CEILING = of("bone_pits_ceiling");
    public static final RegistryKey<PlacedFeature> BONE_PITS_BONE_COLUMN = of("bone_pits_bone_column");
    public static final RegistryKey<PlacedFeature> BONE_PITS_BONE_STUMP = of("bone_pits_bone_stump");
    public static final RegistryKey<PlacedFeature> BONE_PITS_BONE_HEAP = of("bone_pits_bone_heap");
    public static final RegistryKey<PlacedFeature> BONE_PITS_GIANT_SKELETON = of("bone_pits_giant_skeleton");
    public static final RegistryKey<PlacedFeature> BONE_PITS_GIANT_SKELETON_DIAMONDS = of("bone_pits_giant_skeleton_diamonds");
    public static final RegistryKey<PlacedFeature> ROOT_CELLAR_CEILING = of("root_cellar_ceiling");
    public static final RegistryKey<PlacedFeature> ROOT_CELLAR_FLOOR = of("root_cellar_floor");
    public static final RegistryKey<PlacedFeature> ROOT_CELLAR_HANGING_ROOTS = of("root_cellar_hanging_roots");
    public static final RegistryKey<PlacedFeature> ROOT_CELLAR_ROOT_COLUMN = of("root_cellar_root_column");
    public static final RegistryKey<PlacedFeature> DROWNED_GROTTO_GRAVEL = of("drowned_grotto_gravel");
    public static final RegistryKey<PlacedFeature> DROWNED_GROTTO_CORAL = of("drowned_grotto_coral");
    public static final RegistryKey<PlacedFeature> DROWNED_GROTTO_CORAL_FAN = of("drowned_grotto_coral_fan");
    public static final RegistryKey<PlacedFeature> DROWNED_GROTTO_WATER_PLANTS = of("drowned_grotto_water_plants");

    private static final int SCAN_STEPS = 12;
    private static final int SUBMERGED_SCAN_STEPS = 16;
    private static final YOffset CAVE_FLOOR = YOffset.fixed(-16);
    // Vanilla fossils sink 15 to 24 blocks, so the template ground layer lands 0 to 9 blocks below the cave floor.
    private static final int GIANT_SKELETON_LIFT = 10;


    public static PlacedFeature placeFeature(
            NRegistryContext<PlacedFeature> entries,
            RegistryKey<ConfiguredFeature<?, ?>> feature,
            PlacementModifier... list
    ) {
        return new PlacedFeature(entries.ref(feature), List.of(list));
    }


    /// Random selectors are configured features. Their keys live here.
    public static void populateSelectors(NRegistryContext<ConfiguredFeature<?, ?>> entries) {
        entries.add(
                HAUNTED_FOREST_TREES,
                NConfiguredFeatures.configureFeature(
                        Feature.RANDOM_SELECTOR,
                        new RandomFeatureConfig(
                                List.of(
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_01), new PlacementModifier[0]), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_02), new PlacementModifier[0]), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_03), new PlacementModifier[0]), 0.375F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_04), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_05), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_06), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.FALLEN_SPRUCE_TREE), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_01), new PlacementModifier[0]), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_02), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_03), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_01_STRIPPED)), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_02_STRIPPED), new PlacementModifier[0]), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_03_STRIPPED), new PlacementModifier[0]), 0.375F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_04_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_05_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_SPRUCE_TREE_06_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.FALLEN_SPRUCE_TREE_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_01_STRIPPED), new PlacementModifier[0]), 0.25F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_02_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_03_STRIPPED), new PlacementModifier[0]), 0.1F)
                                ),
                                entries.ref(TreePlacedFeatures.SPRUCE_CHECKED)
                        )
                )
        );

        entries.add(
                ERODED_HAUNTED_FOREST_TREES,
                NConfiguredFeatures.configureFeature(
                        Feature.RANDOM_SELECTOR,
                        new RandomFeatureConfig(
                                List.of(
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.FALLEN_SPRUCE_TREE), new PlacementModifier[0]), 0.0075F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_01), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_02), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_01), new PlacementModifier[0]), 0.5F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_02), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_03), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.FALLEN_SPRUCE_TREE_STRIPPED), new PlacementModifier[0]), 0.0075F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_01_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_02_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_01_STRIPPED), new PlacementModifier[0]), 0.5F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_02_STRIPPED), new PlacementModifier[0]), 0.1F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.LARGE_SPRUCE_TREE_03_STRIPPED), new PlacementModifier[0]), 0.1F)
                                ),
                                entries.ref(TreePlacedFeatures.SPRUCE_CHECKED)
                        )
                )
        );

        entries.add(
                BURNT_FOREST_TREES,
                NConfiguredFeatures.configureFeature(
                        Feature.RANDOM_SELECTOR,
                        new RandomFeatureConfig(
                                List.of(
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_SMALL_02), new PlacementModifier[0]), 0.2F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_BENT), new PlacementModifier[0]), 0.2F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_FALLEN), new PlacementModifier[0]), 0.2F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_LARGE_BENT), new PlacementModifier[0]), 0.2F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_LARGE), new PlacementModifier[0]), 0.3F)
                                ),
                                PlacedFeatures.createEntry(entries.ref(NConfiguredFeatures.BURNT_TREE_SMALL_01), new PlacementModifier[0])
                        )
                )
        );

        entries.add(
                ANCIENT_DEAD_REEF_VEGETATION,
                NConfiguredFeatures.configureFeature(
                        Feature.SIMPLE_RANDOM_SELECTOR,
                        new SimpleRandomFeatureConfig(
                                RegistryEntryList.of(
                                        PlacedFeatures.createEntry(NFeatures.DEAD_CORAL_TREE_FEATURE.get(), FeatureConfig.DEFAULT, new PlacementModifier[0]),
                                        PlacedFeatures.createEntry(NFeatures.DEAD_CORAL_CLAW_FEATURE.get(), FeatureConfig.DEFAULT, new PlacementModifier[0]),
                                        PlacedFeatures.createEntry(NFeatures.DEAD_CORAL_MUSHROOM_FEATURE.get(), FeatureConfig.DEFAULT, new PlacementModifier[0])
                                )
                        )
                )
        );


        // Entries are conditional chances. The first hit wins.
        entries.add(
                DEEP_DARK_FOREST_VEGETATION,
                NConfiguredFeatures.configureFeature(
                        Feature.RANDOM_SELECTOR,
                        new RandomFeatureConfig(
                                List.of(
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(TreeConfiguredFeatures.HUGE_BROWN_MUSHROOM), new PlacementModifier[0]), 0.025F),
                                        new RandomFeatureEntry(PlacedFeatures.createEntry(entries.ref(TreeConfiguredFeatures.HUGE_RED_MUSHROOM), new PlacementModifier[0]), 0.025F),
                                        new RandomFeatureEntry(entries.ref(NPlacedFeatures.DEEP_DARK_OAK), 0.45F),
                                        new RandomFeatureEntry(entries.ref(TreePlacedFeatures.DARK_OAK_CHECKED), 0.4F)
                                ),
                                entries.ref(TreePlacedFeatures.DARK_OAK_CHECKED)
                        )
                )
        );
    }

    public static void populate(NRegistryContext<PlacedFeature> entries) {
        entries.add(SMALL_SPRUCE_TREE_01, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_01, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_01_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_01_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_02, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_02, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_02_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_02_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_03, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_03, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_03_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_03_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_04, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_04, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_04_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_04_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_05, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_05, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_05_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_05_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_06, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_06, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_SPRUCE_TREE_06_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_SPRUCE_TREE_06_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_BENT_SPRUCE_TREE_01, placeFeature(entries, NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(SMALL_BENT_SPRUCE_TREE_01_STRIPPED, placeFeature(entries, NConfiguredFeatures.SMALL_BENT_SPRUCE_TREE_01_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_BENT_SPRUCE_TREE_01, placeFeature(entries, NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_01, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_BENT_SPRUCE_TREE_01_STRIPPED, placeFeature(entries, NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_01_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_BENT_SPRUCE_TREE_02, placeFeature(entries, NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_02, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_BENT_SPRUCE_TREE_02_STRIPPED, placeFeature(entries, NConfiguredFeatures.LARGE_BENT_SPRUCE_TREE_02_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(FALLEN_SPRUCE_TREE, placeFeature(entries, NConfiguredFeatures.FALLEN_SPRUCE_TREE, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(FALLEN_SPRUCE_TREE_STRIPPED, placeFeature(entries, NConfiguredFeatures.FALLEN_SPRUCE_TREE_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_01, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_01, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_01_STRIPPED, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_01_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_02, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_02, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_02_STRIPPED, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_02_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_03, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_03, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));
        entries.add(LARGE_SPRUCE_TREE_03_STRIPPED, placeFeature(entries, NConfiguredFeatures.LARGE_SPRUCE_TREE_03_STRIPPED, PlacedFeatures.wouldSurvive(Blocks.SPRUCE_SAPLING)));

        entries.add(MOSS_CARPET_FEATURE, placeFeature(entries, NConfiguredFeatures.MOSS_CARPET_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(100)));
        entries.add(COBWEB_FEATURE, placeFeature(entries, NConfiguredFeatures.COBWEB_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(40)));
        entries.add(BUSH_FEATURE, placeFeature(entries, NConfiguredFeatures.BUSH_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(35)));
        entries.add(DEEP_DARK_FOREST_BUSH_FEATURE, placeFeature(entries, NConfiguredFeatures.DEEP_DARK_FOREST_BUSH_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(35)));
        entries.add(SOUL_LIGHT_FEATURE, placeFeature(entries, NConfiguredFeatures.SOUL_LIGHT_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(100)));
        entries.add(FALLEN_TREE_FEATURE, placeFeature(entries, NConfiguredFeatures.FALLEN_TREE_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(20)));
        entries.add(DEAD_CORAL_PATCH_FEATURE, placeFeature(entries, NConfiguredFeatures.DEAD_CORAL_PATCH_FEATURE, RarityFilterPlacementModifier.of(1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, CountPlacementModifier.of(35)));
        entries.add(MARSH_CANDLE_FEATURE, placeFeature(entries, NConfiguredFeatures.MARSH_CANDLE_FEATURE, RarityFilterPlacementModifier.of(6), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(MARSH_ROOTS_PLACED, placeFeature(entries, NConfiguredFeatures.MARSH_ROOTS_FEATURE, RarityFilterPlacementModifier.of(2), CountPlacementModifier.of(2), SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(MARSH_POOL_PLACED, placeFeature(entries, NConfiguredFeatures.MARSH_POOL_FEATURE, CountPlacementModifier.of(8), SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, BiomePlacementModifier.of()));
        // A rarity filter is the only way to get below one attempt per chunk.
        entries.add(MARSH_THICKET_PLACED, placeFeature(entries, NConfiguredFeatures.MARSH_THICKET_FEATURE, CountPlacementModifier.of(5), SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, BiomePlacementModifier.of()));

        entries.add(DEEP_DARK_OAK, placeFeature(entries, NConfiguredFeatures.DEEP_DARK_OAK, PlacedFeatures.wouldSurvive(Blocks.DARK_OAK_SAPLING)));
        entries.add(TG_PATCH_LARGE_FERN, placeFeature(entries, NConfiguredFeatures.TG_PATCH_LARGE_FERN, RarityFilterPlacementModifier.of(5), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(TG_PATCH_LEAVES, placeFeature(entries, NConfiguredFeatures.TG_PATCH_LEAVES, RarityFilterPlacementModifier.of(5), SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(TG_PATCH_MEADOW_FLOWER, placeFeature(entries, NConfiguredFeatures.TG_PATCH_MEADOW_FLOWER, SquarePlacementModifier.of(), PlacedFeatures.MOTION_BLOCKING_HEIGHTMAP, BiomePlacementModifier.of()));

        entries.add(ERODED_HAUNTED_FOREST_TREES_PLACED, placeFeature(entries, ERODED_HAUNTED_FOREST_TREES, PlacedFeatures.createCountExtraModifier(10, 0.1F, 1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(HAUNTED_FOREST_TREES_PLACED, placeFeature(entries, HAUNTED_FOREST_TREES, PlacedFeatures.createCountExtraModifier(15, 0.1F, 1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(BURNT_FOREST_TREES_PLACED, placeFeature(entries, BURNT_FOREST_TREES, PlacedFeatures.createCountExtraModifier(4, 0.1F, 1), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        // Runs after the trees, so the trunks already stand.
        entries.add(BURNT_LICHEN_FEATURE, placeFeature(entries, NConfiguredFeatures.BURNT_LICHEN_FEATURE, CountPlacementModifier.of(24), SquarePlacementModifier.of(), PlacedFeatures.WORLD_SURFACE_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(ANCIENT_DEAD_REEF_VEGETATION_PLACED, placeFeature(entries, ANCIENT_DEAD_REEF_VEGETATION, NoiseBasedCountPlacementModifier.of(20, 400.0D, 0.0D), SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_WG_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(ANCIENT_DEAD_REEF_WATER_VEGETATION_PLACED, placeFeature(entries, ANCIENT_DEAD_REEF_VEGETATION, NoiseBasedCountPlacementModifier.of(20, 200.0D, 0.0D), SquarePlacementModifier.of(), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, BiomePlacementModifier.of()));
        entries.add(DEEP_DARK_FOREST_VEGETATION_PLACED, placeFeature(entries, DEEP_DARK_FOREST_VEGETATION, PlacedFeatures.createCountExtraModifier(16, 0.1F, 1), SquarePlacementModifier.of(), SurfaceWaterDepthFilterPlacementModifier.of(0), PlacedFeatures.OCEAN_FLOOR_HEIGHTMAP, BiomePlacementModifier.of()));

        populateCaveFeatures(entries);
    }

    private static void populateCaveFeatures(NRegistryContext<PlacedFeature> entries) {
        YOffset bottom = YOffset.getBottom();
        YOffset top64 = YOffset.fixed(64);
        YOffset deepMax = YOffset.fixed(96);

        entries.add(LIGHTLESS_DEPTHS_TUFF, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_TUFF, oreModifiers(4, bottom, YOffset.fixed(16))));
        entries.add(LIGHTLESS_DEPTHS_FLOOR, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_FLOOR, scanModifiers(30, bottom, top64, Direction.DOWN, 1)));
        entries.add(LIGHTLESS_DEPTHS_COBWEB, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_COBWEB, scanModifiers(40, bottom, top64, Direction.UP, -1)));
        entries.add(LIGHTLESS_DEPTHS_LAKE, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_LAKE, lakeModifiers(2, bottom, top64)));
        entries.add(LIGHTLESS_DEPTHS_SMOOTH_BASALT, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_SMOOTH_BASALT, oreModifiers(8, bottom, top64)));
        entries.add(LIGHTLESS_DEPTHS_DEEPSLATE, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_DEEPSLATE, oreModifiers(6, YOffset.fixed(0), top64)));
        entries.add(LIGHTLESS_DEPTHS_BASALT_PILLAR, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_BASALT_PILLAR, scanModifiers(4, bottom, top64, Direction.DOWN, 1)));
        entries.add(LIGHTLESS_DEPTHS_SCULK, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_SCULK, scanModifiers(12, bottom, top64, Direction.DOWN, 1)));
        entries.add(LIGHTLESS_DEPTHS_SCULK_VEIN, placeFeature(entries, NConfiguredFeatures.LIGHTLESS_DEPTHS_SCULK_VEIN, oreModifiers(48, bottom, top64)));

        entries.add(BONE_PITS_CALCITE, placeFeature(entries, NConfiguredFeatures.BONE_PITS_CALCITE, oreModifiers(6, CAVE_FLOOR, deepMax)));
        entries.add(BONE_PITS_TUFF, placeFeature(entries, NConfiguredFeatures.BONE_PITS_TUFF, oreModifiers(4, CAVE_FLOOR, deepMax)));
        entries.add(BONE_PITS_FOSSIL, placeFeature(entries, NConfiguredFeatures.BONE_PITS_FOSSIL, oreModifiers(4, CAVE_FLOOR, deepMax)));
        entries.add(BONE_PITS_FLOOR, placeFeature(entries, NConfiguredFeatures.BONE_PITS_FLOOR, scanModifiers(40, CAVE_FLOOR, deepMax, Direction.DOWN, 1)));
        entries.add(BONE_PITS_CEILING, placeFeature(entries, NConfiguredFeatures.BONE_PITS_CEILING, scanModifiers(20, CAVE_FLOOR, deepMax, Direction.UP, -1)));

        entries.add(BONE_PITS_BONE_COLUMN, placeFeature(entries, NConfiguredFeatures.BONE_PITS_BONE_COLUMN, scanModifiers(192, CAVE_FLOOR, deepMax, Direction.UP, -1)));
        entries.add(BONE_PITS_BONE_STUMP, placeFeature(entries, NConfiguredFeatures.BONE_PITS_BONE_STUMP, scanModifiers(64, CAVE_FLOOR, deepMax, Direction.DOWN, 1)));
        entries.add(BONE_PITS_BONE_HEAP, placeFeature(entries, NConfiguredFeatures.BONE_PITS_BONE_HEAP, scanModifiers(64, CAVE_FLOOR, deepMax, Direction.DOWN, 1)));
        // Both ranges get the same tries per Y level: 32 over 65 levels, 16 over 32 levels.
        entries.add(BONE_PITS_GIANT_SKELETON, placeFeature(entries, NConfiguredFeatures.BONE_PITS_GIANT_SKELETON, giantSkeletonModifiers(32, YOffset.fixed(0), top64)));
        entries.add(BONE_PITS_GIANT_SKELETON_DIAMONDS, placeFeature(entries, NConfiguredFeatures.BONE_PITS_GIANT_SKELETON_DIAMONDS, giantSkeletonModifiers(16, YOffset.fixed(-32), YOffset.fixed(-1))));

        entries.add(ROOT_CELLAR_CEILING, placeFeature(entries, NConfiguredFeatures.ROOT_CELLAR_CEILING, scanModifiers(125, YOffset.fixed(0), YOffset.fixed(160), Direction.UP, -1)));
        entries.add(ROOT_CELLAR_FLOOR, placeFeature(entries, NConfiguredFeatures.ROOT_CELLAR_FLOOR, scanModifiers(125, YOffset.fixed(0), YOffset.fixed(160), Direction.DOWN, 1)));
        entries.add(ROOT_CELLAR_HANGING_ROOTS, placeFeature(entries, NConfiguredFeatures.ROOT_CELLAR_HANGING_ROOTS, scanModifiers(128, YOffset.fixed(0), YOffset.fixed(160), Direction.UP, -1)));
        entries.add(ROOT_CELLAR_ROOT_COLUMN, placeFeature(entries, NConfiguredFeatures.ROOT_CELLAR_ROOT_COLUMN, scanModifiers(48, YOffset.fixed(0), YOffset.fixed(160), Direction.UP, -1)));

        entries.add(DROWNED_GROTTO_GRAVEL, placeFeature(entries, NConfiguredFeatures.DROWNED_GROTTO_GRAVEL, oreModifiers(10, bottom, top64)));
        entries.add(DROWNED_GROTTO_CORAL, placeFeature(entries, ANCIENT_DEAD_REEF_VEGETATION, submergedModifiers(128, bottom, top64)));
        entries.add(DROWNED_GROTTO_CORAL_FAN, placeFeature(entries, NConfiguredFeatures.DROWNED_GROTTO_CORAL_FAN, submergedModifiers(256, bottom, top64)));
        entries.add(DROWNED_GROTTO_WATER_PLANTS, placeFeature(entries, NConfiguredFeatures.DROWNED_GROTTO_WATER_PLANTS, submergedModifiers(192, bottom, top64)));
    }

    private static PlacementModifier[] oreModifiers(int count, YOffset minY, YOffset maxY) {
        return new PlacementModifier[]{
                CountPlacementModifier.of(count),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(minY, maxY),
                BiomePlacementModifier.of()
        };
    }

    private static PlacementModifier[] scanModifiers(
            int count,
            YOffset minY,
            YOffset maxY,
            Direction direction,
            int offset
    ) {
        return new PlacementModifier[]{
                CountPlacementModifier.of(count),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(minY, maxY),
                EnvironmentScanPlacementModifier.of(direction, BlockPredicate.solid(), BlockPredicate.IS_AIR, SCAN_STEPS),
                RandomOffsetPlacementModifier.vertically(ConstantIntProvider.create(offset)),
                BiomePlacementModifier.of()
        };
    }

    private static PlacementModifier[] lakeModifiers(int count, YOffset minY, YOffset maxY) {
        return new PlacementModifier[]{
                CountPlacementModifier.of(count),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(minY, maxY),
                EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR, SCAN_STEPS),
                SurfaceThresholdFilterPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG, Integer.MIN_VALUE, -5),
                BiomePlacementModifier.of()
        };
    }

    private static PlacementModifier[] giantSkeletonModifiers(int count, YOffset minY, YOffset maxY) {
        return new PlacementModifier[]{
                CountPlacementModifier.of(count),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(minY, maxY),
                EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR, SCAN_STEPS),
                RandomOffsetPlacementModifier.vertically(ConstantIntProvider.create(1)),
                BlockFilterPlacementModifier.of(BlockPredicate.allOf(
                        openAir(0, 3, 0),
                        openAir(0, 6, 0)
                )),
                BiomePlacementModifier.of(),
                RandomOffsetPlacementModifier.vertically(ConstantIntProvider.create(GIANT_SKELETON_LIFT))
        };
    }

    private static BlockPredicate openAir(int x, int y, int z) {
        return BlockPredicate.matchingBlocks(new Vec3i(x, y, z), Blocks.AIR, Blocks.CAVE_AIR);
    }

    private static PlacementModifier[] submergedModifiers(int count, YOffset minY, YOffset maxY) {
        BlockPredicate water = BlockPredicate.matchingBlocks(Blocks.WATER);
        BlockPredicate airOrWater = BlockPredicate.anyOf(BlockPredicate.IS_AIR, water);

        return new PlacementModifier[]{
                CountPlacementModifier.of(count),
                SquarePlacementModifier.of(),
                HeightRangePlacementModifier.uniform(minY, maxY),
                EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), airOrWater, SUBMERGED_SCAN_STEPS),
                RandomOffsetPlacementModifier.vertically(ConstantIntProvider.create(1)),
                BlockFilterPlacementModifier.of(water),
                BiomePlacementModifier.of()
        };
    }


}
