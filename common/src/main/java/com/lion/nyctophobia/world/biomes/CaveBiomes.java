package com.lion.nyctophobia.world.biomes;

import com.lion.nyctophobia.data.NRegistryContext;
import com.lion.nyctophobia.init.NPlacedFeatures;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.util.ARGB;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.AmbientSounds;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.modifier.FloatModifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public class CaveBiomes {

    private static final int DEFAULT_WATER_COLOR = 4159204;
    private static final int DEFAULT_WATER_FOG_COLOR = 329011;

    private static final List<ResourceKey<PlacedFeature>> UNDERGROUND_VARIETY_WITHOUT_LICHEN = List.of(
            OrePlacements.ORE_DIRT,
            OrePlacements.ORE_GRAVEL,
            OrePlacements.ORE_GRANITE_UPPER,
            OrePlacements.ORE_GRANITE_LOWER,
            OrePlacements.ORE_DIORITE_UPPER,
            OrePlacements.ORE_DIORITE_LOWER,
            OrePlacements.ORE_ANDESITE_UPPER,
            OrePlacements.ORE_ANDESITE_LOWER,
            OrePlacements.ORE_TUFF
    );

    public static Biome createLightlessDepths(NRegistryContext<Biome> entries) {
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        spawnSettings.addSpawn(EntityTypes.BAT, MobCategory.AMBIENT, 10, ConstantInt.of(8));
        BiomeDefaultFeatures.monsters(spawnSettings, 95, 5, 0, 100, false);
        addExtraMonster(spawnSettings, EntityTypes.SPIDER);

        BiomeGenerationSettings.Builder generationSettings = newBuilder(entries);
        generationSettings.addCarver(Carvers.CAVE);
        generationSettings.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND);
        generationSettings.addCarver(Carvers.CANYON);
        BiomeDefaultFeatures.addDefaultMonsterRoom(generationSettings);
        UNDERGROUND_VARIETY_WITHOUT_LICHEN.forEach(feature -> generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, feature));
        generationSettings.addFeature(GenerationStep.Decoration.FLUID_SPRINGS, MiscOverworldPlacements.SPRING_WATER);
        BiomeDefaultFeatures.addSurfaceFreezing(generationSettings);
        BiomeDefaultFeatures.addDefaultOres(generationSettings);
        generationSettings.addFeature(GenerationStep.Decoration.LAKES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_LAKE));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_TUFF));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SMOOTH_BASALT));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_DEEPSLATE));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_BASALT_PILLAR));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_FLOOR));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SCULK));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_SCULK_VEIN));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.LIGHTLESS_DEPTHS_COBWEB));

        return caveBiome(0.3F, 0.2F, 0x050507, 0x101014, DEFAULT_WATER_FOG_COLOR)
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.ASH, 0.01F))
                .mobSpawnSettings(spawnSettings.build())
                .generationSettings(generationSettings.build())
                .build();
    }

    public static Biome createBonePits(NRegistryContext<Biome> entries) {
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.commonSpawns(spawnSettings);
        addExtraMonster(spawnSettings, EntityTypes.SKELETON);

        BiomeGenerationSettings.Builder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.BONE_PITS_CALCITE));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.BONE_PITS_TUFF));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_FOSSIL));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_GIANT_SKELETON));
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, entries.ref(NPlacedFeatures.BONE_PITS_GIANT_SKELETON_DIAMONDS));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_COLUMN));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_STUMP));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_BONE_HEAP));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_FLOOR));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.BONE_PITS_CEILING));

        return caveBiome(0.8F, 0.0F, 0xBDB5A6, DEFAULT_WATER_COLOR, DEFAULT_WATER_FOG_COLOR)
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.WHITE_ASH, 0.02F))
                .mobSpawnSettings(spawnSettings.build())
                .generationSettings(generationSettings.build())
                .build();
    }

    public static Biome createRootCellar(NRegistryContext<Biome> entries) {
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        BiomeDefaultFeatures.commonSpawns(spawnSettings);
        addExtraMonster(spawnSettings, EntityTypes.SPIDER);

        BiomeGenerationSettings.Builder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_ROOT_COLUMN));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_HANGING_ROOTS));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_CEILING));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.ROOT_CELLAR_FLOOR));

        return caveBiome(0.5F, 0.8F, 0x3D2418, DEFAULT_WATER_COLOR, DEFAULT_WATER_FOG_COLOR)
                .setAttribute(EnvironmentAttributes.AMBIENT_PARTICLES, AmbientParticle.of(ParticleTypes.CRIMSON_SPORE, 0.01F))
                .mobSpawnSettings(spawnSettings.build())
                .generationSettings(generationSettings.build())
                .build();
    }

    public static Biome createDrownedGrotto(NRegistryContext<Biome> entries) {
        MobSpawnSettings.Builder spawnSettings = new MobSpawnSettings.Builder();
        spawnSettings.addSpawn(EntityTypes.BAT, MobCategory.AMBIENT, 10, ConstantInt.of(8));
        BiomeDefaultFeatures.monsters(spawnSettings, 95, 5, 0, 100, true);
        addExtraMonster(spawnSettings, EntityTypes.DROWNED);

        BiomeGenerationSettings.Builder generationSettings = newBuilder(entries);
        addBasicFeatures(generationSettings);
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, OrePlacements.ORE_CLAY);
        generationSettings.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, entries.ref(NPlacedFeatures.DROWNED_GROTTO_GRAVEL));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_CORAL));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_CORAL_FAN));
        generationSettings.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, entries.ref(NPlacedFeatures.DROWNED_GROTTO_WATER_PLANTS));

        return caveBiome(0.5F, 0.5F, 0x3F4D45, 0x3B4A3A, 0x2C3A2E)
                .modifyAttribute(EnvironmentAttributes.WATER_FOG_END_DISTANCE, FloatModifier.MULTIPLY, 0.85F)
                .mobSpawnSettings(spawnSettings.build())
                .generationSettings(generationSettings.build())
                .build();
    }

    private static BiomeGenerationSettings.Builder newBuilder(NRegistryContext<Biome> entries) {
        return new BiomeGenerationSettings.Builder(entries.placedFeatures(), entries.configuredCarvers());
    }

    private static void addBasicFeatures(BiomeGenerationSettings.Builder generationSettings) {
        BiomeDefaultFeatures.addDefaultCarversAndLakes(generationSettings);
        BiomeDefaultFeatures.addDefaultCrystalFormations(generationSettings);
        BiomeDefaultFeatures.addDefaultMonsterRoom(generationSettings);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(generationSettings);
        BiomeDefaultFeatures.addDefaultSprings(generationSettings);
        BiomeDefaultFeatures.addSurfaceFreezing(generationSettings);
        BiomeDefaultFeatures.addDefaultOres(generationSettings);
    }

    private static void addExtraMonster(MobSpawnSettings.Builder spawnSettings, EntityType<?> type) {
        spawnSettings.addSpawn(type, MobCategory.MONSTER, 100, ConstantInt.of(4));
    }

    private static Biome.BiomeBuilder caveBiome(
            float temperature,
            float downfall,
            int fogColor,
            int waterColor,
            int waterFogColor
    ) {
        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .temperature(temperature)
                .downfall(downfall)
                .specialEffects(new BiomeSpecialEffects.Builder().waterColor(waterColor).build())
                .setAttribute(EnvironmentAttributes.WATER_FOG_COLOR, ARGB.vector3fFromRGB24(waterFogColor))
                .setAttribute(EnvironmentAttributes.FOG_COLOR, ARGB.vector3fFromRGB24(fogColor))
                .setAttribute(EnvironmentAttributes.SKY_COLOR, ARGB.vector3fFromRGB24(DeepDarkForest.getSkyColor(temperature)))
                .setAttribute(EnvironmentAttributes.BACKGROUND_MUSIC, new BackgroundMusic(Musics.GAME))
                .setAttribute(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.LEGACY_CAVE_SETTINGS);
    }
}
