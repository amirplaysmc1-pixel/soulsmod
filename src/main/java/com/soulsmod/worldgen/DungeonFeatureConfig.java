package com.soulsmod.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.FeatureConfig;

public class DungeonFeatureConfig implements FeatureConfig {
    public static final Codec<DungeonFeatureConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("start_pool").forGetter(DungeonFeatureConfig::getStartPool),
            Codec.intRange(0, 7).fieldOf("size").forGetter(DungeonFeatureConfig::getSize),
            Identifier.CODEC.fieldOf("entrance").forGetter(DungeonFeatureConfig::getEntrance)
    ).apply(instance, DungeonFeatureConfig::new));

    private final Identifier startPool;
    private final int size;
    private final Identifier entrance;

    public DungeonFeatureConfig(Identifier startPool, int size, Identifier entrance) {
        this.startPool = startPool;
        this.size = size;
        this.entrance = entrance;
    }

    /** Template pool (data/soulsmod/worldgen/template_pool/...) used as the jigsaw start. */
    public Identifier getStartPool() {
        return this.startPool;
    }

    /** Jigsaw recursion depth. */
    public int getSize() {
        return this.size;
    }

    /** The .nbt the start pool uses; generation is skipped if this file is missing. */
    public Identifier getEntrance() {
        return this.entrance;
    }
}
