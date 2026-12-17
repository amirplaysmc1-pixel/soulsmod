package com.soulsmod.worldgen;

import java.util.function.Supplier;
import net.minecraft.world.gen.feature.ConfiguredStructureFeature;

/** Lazy supplier, so biomes can be built before our structure is registered. */
public class DungeonStructureSupplier implements Supplier<ConfiguredStructureFeature<?, ?>> {
    @Override
    public ConfiguredStructureFeature<?, ?> get() {
        return ModStructures.CONFIGURED_DUNGEON;
    }
}
