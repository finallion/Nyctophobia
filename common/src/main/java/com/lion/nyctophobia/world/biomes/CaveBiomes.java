package com.lion.nyctophobia.world.biomes;

import com.lion.nyctophobia.init.NPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.client.sound.MusicType;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.BiomeMoodSound;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeEffects;
import net.minecraft.world.biome.BiomeParticleConfig;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.biome.SpawnSettings;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.carver.ConfiguredCarvers;
import net.minecraft.world.gen.feature.DefaultBiomeFeatures;
import net.minecraft.world.gen.feature.MiscPlacedFeatures;
import net.minecraft.world.gen.feature.OrePlacedFeatures;
import net.minecraft.world.gen.feature.PlacedFeature;

import java.util.List;

public class CaveBiomes {

    private static final List<RegistryKey<PlacedFeature>> MINEABLES_WITHOUT_LICHEN = List.of(
            OrePlacedFeatures.ORE_DIRT,
            OrePlacedFeatures.ORE_GRAVEL,
            OrePlacedFeatures.ORE_GRANITE_UPPER,
            OrePlacedFeatures.ORE_GRANITE_LOWER,
            OrePlacedFeatures.ORE_DIORITE_UPPER,
            OrePlacedFeatures.ORE_DIORITE_LOWER,
            OrePlacedFeatures.ORE_ANDESITE_UPPER,
            OrePlacedFeatures.ORE_ANDESITE_LOWER,
            OrePlacedFeatures.ORE_TUFF
    );

    public static Biome createLightlessDepths(FabricDynamicRegistryProvider.Entries entries) {
        SpawnSettings.Builder spawnSettings = new SpawnSettings.Builder();
        spawnSettings.spawn(SpawnGroup.AMBIENT, new SpawnSettings.SpawnEntry(EntityType.BAT, 10, 8, 8));
        DefaultBiomeFeatures.addMonsters(spawnSettings, 95, 5, 100, false);
        addExtraMonster(spawnSettings, EntityType.SPIDER);

        GenerationSettings.LookupBackedBuilder generationSettings = newBuilder(entries);
        generationSettings.carver(GenerationStep.Carver.AIR, ConfiguredCarvers.CAVE);
        generationSettings.carver(GenerationStep.Carver.AIR, ConfiguredCarvers.CAVE_EXTRA_UNDERGROUND);
        generationSettings.carver(GenerationStep.Carver.AIR, ConfiguredCarvers.CANYON);
        DefaultBiomeFeatures.addDungeons(generationSettings);
        MINEABLES_WITHOUT_LICHEN.forEach(feature -> generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, feature));
        generationSettings.feature(GenerationStep.Feature.FLUID_SPRINGS, MiscPlacedFeatures.SPRING_WATER);
        DefaultBiomeFeatures.addFrozenTopLayer(generationSettings);
        DefaultBiomeFeatures.addDefaultOres(generationSettings);
        generationSettings.feature(GenerationStep.Feature.LAKES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_LAKE));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_TUFF));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SMOOTH_BASALT));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_DEEPSLATE));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_BASALT_PILLAR));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_FLOOR));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SCULK));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SCULK_VEIN));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_COBWEB));

        BiomeEffects effects = effects(0x050507, 0.3F)
                .waterColor(0x101014)
                .particleConfig(new BiomeParticleConfig(ParticleTypes.ASH, 0.01F))
                .build();

        return createBiome(0.3F, 0.2F, effects, spawnSettings, generationSettings);
    }

    public static Biome createBonePits(FabricDynamicRegistryProvider.Entries entries) {
        SpawnSettings.Builder spawnSettings = new SpawnSettings.Builder();
        DefaultBiomeFeatures.addBatsAndMonsters(spawnSettings);
        addExtraMonster(spawnSettings, EntityType.SKELETON);

        GenerationSettings.LookupBackedBuilder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.BONE_PITS_CALCITE));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.BONE_PITS_TUFF));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_FOSSIL));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_GIANT_SKELETON));
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_GIANT_SKELETON_DIAMONDS));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_COLUMN));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_STUMP));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_HEAP));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_FLOOR));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_CEILING));

        BiomeEffects effects = effects(0xBDB5A6, 0.8F)
                .particleConfig(new BiomeParticleConfig(ParticleTypes.WHITE_ASH, 0.02F))
                .build();

        return createBiome(0.8F, 0.0F, effects, spawnSettings, generationSettings);
    }

    public static Biome createRootCellar(FabricDynamicRegistryProvider.Entries entries) {
        SpawnSettings.Builder spawnSettings = new SpawnSettings.Builder();
        DefaultBiomeFeatures.addBatsAndMonsters(spawnSettings);
        addExtraMonster(spawnSettings, EntityType.SPIDER);

        GenerationSettings.LookupBackedBuilder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_ROOT_COLUMN));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_HANGING_ROOTS));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_CEILING));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_FLOOR));

        BiomeEffects effects = effects(0x3D2418, 0.5F)
                .particleConfig(new BiomeParticleConfig(ParticleTypes.CRIMSON_SPORE, 0.01F))
                .build();

        return createBiome(0.5F, 0.8F, effects, spawnSettings, generationSettings);
    }

    public static Biome createDrownedGrotto(FabricDynamicRegistryProvider.Entries entries) {
        SpawnSettings.Builder spawnSettings = new SpawnSettings.Builder();
        spawnSettings.spawn(SpawnGroup.AMBIENT, new SpawnSettings.SpawnEntry(EntityType.BAT, 10, 8, 8));
        DefaultBiomeFeatures.addMonsters(spawnSettings, 95, 5, 100, true);
        addExtraMonster(spawnSettings, EntityType.DROWNED);

        GenerationSettings.LookupBackedBuilder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        DefaultBiomeFeatures.addClayOre(generationSettings);
        generationSettings.feature(GenerationStep.Feature.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.DROWNED_GROTTO_GRAVEL));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_CORAL));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_CORAL_FAN));
        generationSettings.feature(GenerationStep.Feature.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_WATER_PLANTS));

        BiomeEffects effects = effects(0x3F4D45, 0.5F)
                .waterColor(0x3B4A3A)
                .waterFogColor(0x2C3A2E)
                .build();

        return createBiome(0.5F, 0.5F, effects, spawnSettings, generationSettings);
    }

    private static GenerationSettings.LookupBackedBuilder newBuilder(FabricDynamicRegistryProvider.Entries entries) {
        return new GenerationSettings.LookupBackedBuilder(entries.placedFeatures(), entries.configuredCarvers());
    }

    private static void addBasicFeatures(GenerationSettings.LookupBackedBuilder generationSettings) {
        DefaultBiomeFeatures.addLandCarvers(generationSettings);
        DefaultBiomeFeatures.addAmethystGeodes(generationSettings);
        DefaultBiomeFeatures.addDungeons(generationSettings);
        DefaultBiomeFeatures.addMineables(generationSettings);
        DefaultBiomeFeatures.addSprings(generationSettings);
        DefaultBiomeFeatures.addFrozenTopLayer(generationSettings);
        DefaultBiomeFeatures.addDefaultOres(generationSettings);
    }

    private static void addExtraMonster(SpawnSettings.Builder spawnSettings, EntityType<?> type) {
        spawnSettings.spawn(SpawnGroup.MONSTER, new SpawnSettings.SpawnEntry(type, 100, 4, 4));
    }

    private static BiomeEffects.Builder effects(int fogColor, float temperature) {
        return new BiomeEffects.Builder()
                .waterColor(4159204)
                .waterFogColor(329011)
                .fogColor(fogColor)
                .skyColor(DeepDarkForest.getSkyColor(temperature))
                .moodSound(BiomeMoodSound.CAVE)
                .music(MusicType.GAME);
    }

    private static Biome createBiome(
            float temperature,
            float downfall,
            BiomeEffects effects,
            SpawnSettings.Builder spawnSettings,
            GenerationSettings.LookupBackedBuilder generationSettings
    ) {
        return new Biome.Builder()
                .precipitation(true)
                .temperature(temperature)
                .downfall(downfall)
                .effects(effects)
                .spawnSettings(spawnSettings.build())
                .generationSettings(generationSettings.build())
                .build();
    }
}
