package com.lion.nyctophobia.init;

import com.lion.nyctophobia.Nyctophobia;
import com.lion.nyctophobia.data.NRegistryContext;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.AlwaysTrueTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockRotProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.ProcessorRule;
import net.minecraft.world.level.levelgen.structure.templatesystem.ProtectedBlockProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.RandomBlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.List;

public class NProcessorLists {

    public static final ResourceKey<StructureProcessorList> GIANT_SKELETON_DIAMONDS = ResourceKey.create(
            Registries.PROCESSOR_LIST,
            Identifier.fromNamespaceAndPath(Nyctophobia.MOD_ID, "giant_skeleton_diamonds")
    );

    public static void populate(NRegistryContext<StructureProcessorList> entries) {
        entries.add(GIANT_SKELETON_DIAMONDS, new StructureProcessorList(List.of(
                new BlockRotProcessor(0.1F),
                new RuleProcessor(List.of(new ProcessorRule(
                        new RandomBlockMatchTest(Blocks.COAL_ORE, 0.12F),
                        AlwaysTrueTest.INSTANCE,
                        Blocks.DEEPSLATE_DIAMOND_ORE.defaultBlockState()
                ))),
                new ProtectedBlockProcessor(entries.blocks().getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE))
        )));
    }
}
