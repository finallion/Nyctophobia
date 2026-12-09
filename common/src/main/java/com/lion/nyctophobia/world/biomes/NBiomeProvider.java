package com.lion.nyctophobia.world.biomes;

import com.lion.nyctophobia.Nyctophobia;
import com.lion.nyctophobia.config.BiomeConfigEntry;
import com.lion.nyctophobia.init.NBiomes;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.Map;
import java.util.function.Consumer;


public class NBiomeProvider extends Region {

    private static final Climate.Parameter FULL_RANGE = Climate.Parameter.span(-1.0F, 1.0F);

    /// Vanilla sulfur caves use weirdness below -0.85.
    private static final Climate.Parameter CAVE_WEIRDNESS = Climate.Parameter.span(-0.84F, 1.0F);

    private static final Map<String, CaveCubes> CAVE_CUBES = Map.of(
            "root_cellar",
            new CaveCubes(
                    cube(-0.45F, -0.15F, 0.1F, 0.69F, -0.11F, 0.79F, 0.2F, 0.3F),
                    cube(-0.45F, -0.15F, 0.1F, 0.69F, -0.11F, 0.79F, 0.4F, 0.9F)
            ),
            "bone_pits",
            new CaveCubes(
                    cube(-1.0F, 1.0F, -1.0F, -0.1F, -0.11F, 0.79F, 0.45F, 0.55F),
                    cube(-0.14F, 1.0F, -1.0F, -0.1F, -0.11F, 0.79F, 0.65F, 0.9F)
            ),
            "lightless_depths",
            new CaveCubes(cube(-1.0F, -0.15F, -1.0F, -0.1F, -0.11F, 0.79F, 0.6F, 0.95F), null),
            "drowned_grotto",
            new CaveCubes(
                    cube(-1.0F, 1.0F, -1.0F, 0.69F, -1.05F, -0.12F, 0.2F, 0.45F),
                    cube(-1.0F, 1.0F, -1.0F, 0.69F, -1.05F, -0.12F, 0.55F, 0.9F)
            )
    );

    public NBiomeProvider(Identifier name, int overworldWeight) {
        super(name, RegionType.OVERWORLD, overworldWeight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        this.addModifiedVanillaOverworldBiomes(mapper, builder -> {
            NBiomes.byPath().forEach((path, biome) -> {
                BiomeConfigEntry entry = Nyctophobia.config.biomeConfigEntries.get(path);

                if (entry == null || !entry.canGenerate) {
                    return;
                }

                for (String host : entry.replaceableBiomes) {
                    Identifier hostId = hostId(host);

                    if (hostId == null) {
                        Nyctophobia.LOGGER.error("Malformed biome id \"" + host + "\" configured for " + path + ", skipping it.");
                        continue;
                    }

                    ResourceKey<Biome> hostKey = ResourceKey.create(Registries.BIOME, hostId);

                    if (!registry.containsKey(hostKey)) {
                        Nyctophobia.LOGGER.error("Unknown biome \"" + hostId + "\" configured for " + path + ", skipping it.");
                        continue;
                    }

                    builder.replaceBiome(hostKey, biome);
                }
            });
        });

        addCaveBiomes(mapper);
    }

    private void addCaveBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        NBiomes.caveBiomes().forEach((path, biome) -> {
            BiomeConfigEntry entry = Nyctophobia.config.biomeConfigEntries.get(path);
            CaveCubes cubes = CAVE_CUBES.get(path);

            if (entry == null || !entry.canGenerate || cubes == null) {
                return;
            }

            addCube(mapper, cubes.biome(), biome);

            if (cubes.placeholder() != null) {
                addCube(mapper, cubes.placeholder(), DEFERRED_PLACEHOLDER);
            }
        });
    }

    private void addCube(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper,
            Cube cube,
            ResourceKey<Biome> biome
    ) {
        Climate.ParameterPoint point = Climate.parameters(
                cube.temperature(),
                cube.humidity(),
                cube.continentalness(),
                FULL_RANGE,
                cube.depth(),
                CAVE_WEIRDNESS,
                0.0F
        );

        this.addBiome(mapper, point, biome);
    }

    private static Cube cube(
            float temperatureMin,
            float temperatureMax,
            float humidityMin,
            float humidityMax,
            float continentalnessMin,
            float continentalnessMax,
            float depthMin,
            float depthMax
    ) {
        return new Cube(
                Climate.Parameter.span(temperatureMin, temperatureMax),
                Climate.Parameter.span(humidityMin, humidityMax),
                Climate.Parameter.span(continentalnessMin, continentalnessMax),
                Climate.Parameter.span(depthMin, depthMax)
        );
    }

    private record Cube(
            Climate.Parameter temperature,
            Climate.Parameter humidity,
            Climate.Parameter continentalness,
            Climate.Parameter depth
    ) {}

    private record CaveCubes(Cube biome, Cube placeholder) {}

    /// A bare path means a vanilla biome. A full id reaches a biome from another mod.
    private static Identifier hostId(String host) {
        return Identifier.tryParse(host.indexOf(':') < 0 ? Identifier.DEFAULT_NAMESPACE + ":" + host : host);
    }
}
