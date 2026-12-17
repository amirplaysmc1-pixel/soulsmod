package com.soulsmod.worldgen;

import com.mojang.serialization.Codec;
import com.soulsmod.SoulsMod;
import net.minecraft.structure.Structure;
import net.minecraft.structure.StructureManager;
import net.minecraft.structure.StructureStart;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePoolBasedGenerator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.registry.DynamicRegistryManager;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.gen.ChunkRandom;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.StructureFeature;
import net.minecraft.world.gen.feature.StructurePoolFeatureConfig;

public class DungeonFeature extends StructureFeature<DungeonFeatureConfig> {
    /** Y level of the dungeon's start piece. */
    public static final int START_Y = 24;

    private static boolean warnedMissingNbt = false;
    private static boolean warnedMissingPool = false;

    public DungeonFeature(Codec<DungeonFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public StructureFeature.StructureStartFactory<DungeonFeatureConfig> getStructureStartFactory() {
        return Start::new;
    }

    @Override
    protected boolean shouldStartAt(ChunkGenerator chunkGenerator, BiomeSource biomeSource, long worldSeed,
                                    ChunkRandom random, int chunkX, int chunkZ, Biome biome, ChunkPos pos,
                                    DungeonFeatureConfig config) {
        // The mixin adds the feature to every biome, so keep it out of the Nether, End and void.
        Biome.Category category = biome.getCategory();
        return category != Biome.Category.NETHER
                && category != Biome.Category.THEEND
                && category != Biome.Category.NONE;
    }

    private static boolean nbtExists(StructureManager manager, Identifier id) {
        try {
            Structure structure = manager.getStructure(id);
            if (structure == null) {
                return false;
            }
            BlockPos size = structure.getSize();
            return size.getX() > 0 && size.getY() > 0 && size.getZ() > 0;
        } catch (RuntimeException e) {
            return false;
        }
    }

    public static class Start extends StructureStart<DungeonFeatureConfig> {
        public Start(StructureFeature<DungeonFeatureConfig> feature, int chunkX, int chunkZ,
                     BlockBox box, int references, long seed) {
            super(feature, chunkX, chunkZ, box, references, seed);
        }

        @Override
        public void init(DynamicRegistryManager registryManager, ChunkGenerator chunkGenerator,
                         StructureManager structureManager, int chunkX, int chunkZ, Biome biome,
                         DungeonFeatureConfig config) {
            // 1. Do nothing until the entrance .nbt has been added.
            if (!nbtExists(structureManager, config.getEntrance())) {
                if (!warnedMissingNbt) {
                    warnedMissingNbt = true;
                    SoulsMod.LOGGER.warn("Dungeon skipped: structure '{}' not found. Add .nbt files under data/soulsmod/structures/dungeon/.",
                            config.getEntrance());
                }
                return;
            }

            // 2. Template pools are data-driven, so look the pool up in the dynamic registry.
            final StructurePool pool = registryManager.get(Registry.STRUCTURE_POOL_ELEMENT_KEY).get(config.getStartPool());
            if (pool == null) {
                if (!warnedMissingPool) {
                    warnedMissingPool = true;
                    SoulsMod.LOGGER.warn("Dungeon skipped: template pool '{}' not found.", config.getStartPool());
                }
                return;
            }

            BlockPos origin = new BlockPos(chunkX * 16, START_Y, chunkZ * 16);
            try {
                StructurePoolBasedGenerator.method_30419(
                        registryManager,
                        new StructurePoolFeatureConfig(() -> pool, config.getSize()),
                        DungeonPiece::new,
                        chunkGenerator,
                        structureManager,
                        origin,
                        this.children,
                        this.random,
                        false,
                        false);
            } catch (RuntimeException e) {
                SoulsMod.LOGGER.error("Dungeon generation failed at chunk {}, {}", chunkX, chunkZ, e);
                this.children.clear();
                return;
            }
            this.setBoundingBoxFromChildren();
        }
    }
}
