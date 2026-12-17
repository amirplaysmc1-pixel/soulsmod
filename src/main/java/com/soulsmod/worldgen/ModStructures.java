package com.soulsmod.worldgen;

import com.soulsmod.SoulsMod;
import net.fabricmc.fabric.api.structure.v1.FabricStructureBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.BuiltinRegistries;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.ConfiguredStructureFeature;
import net.minecraft.world.gen.feature.StructureFeature;

public final class ModStructures {
    public static final Identifier DUNGEON_ID = new Identifier(SoulsMod.MOD_ID, "dungeon");

    public static StructureFeature<DungeonFeatureConfig> DUNGEON;
    public static ConfiguredStructureFeature<?, ?> CONFIGURED_DUNGEON;

    private ModStructures() {
    }

    public static void register() {
        DUNGEON = FabricStructureBuilder.create(DUNGEON_ID, new DungeonFeature(DungeonFeatureConfig.CODEC))
                .step(GenerationStep.Feature.UNDERGROUND_STRUCTURES)
                .defaultConfig(20, 8, 20260101) // spacing (chunks), separation (chunks), salt
                .register();

        ConfiguredStructureFeature<?, ?> configured = DUNGEON.configure(new DungeonFeatureConfig(
                new Identifier(SoulsMod.MOD_ID, "dungeon/start_pool"),
                6,
                new Identifier(SoulsMod.MOD_ID, "dungeon/entrance")));
        CONFIGURED_DUNGEON = Registry.register(BuiltinRegistries.CONFIGURED_STRUCTURE_FEATURE, DUNGEON_ID, configured);
    }
}
