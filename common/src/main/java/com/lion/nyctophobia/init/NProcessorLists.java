package com.lion.nyctophobia.init;

import com.lion.nyctophobia.Nyctophobia;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.processor.BlockRotStructureProcessor;
import net.minecraft.structure.processor.ProtectedBlocksStructureProcessor;
import net.minecraft.structure.processor.RuleStructureProcessor;
import net.minecraft.structure.processor.StructureProcessorList;
import net.minecraft.structure.processor.StructureProcessorRule;
import net.minecraft.structure.rule.AlwaysTrueRuleTest;
import net.minecraft.structure.rule.RandomBlockMatchRuleTest;
import net.minecraft.util.Identifier;

import java.util.List;

public class NProcessorLists {

    public static final RegistryKey<StructureProcessorList> GIANT_SKELETON_DIAMONDS = RegistryKey.of(
            RegistryKeys.PROCESSOR_LIST,
            new Identifier(Nyctophobia.MOD_ID, "giant_skeleton_diamonds")
    );

    public static void populate(FabricDynamicRegistryProvider.Entries entries) {
        entries.add(GIANT_SKELETON_DIAMONDS, new StructureProcessorList(List.of(
                new BlockRotStructureProcessor(0.1F),
                new RuleStructureProcessor(List.of(new StructureProcessorRule(
                        new RandomBlockMatchRuleTest(Blocks.COAL_ORE, 0.12F),
                        AlwaysTrueRuleTest.INSTANCE,
                        Blocks.DEEPSLATE_DIAMOND_ORE.getDefaultState()
                ))),
                new ProtectedBlocksStructureProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        )));
    }
}
