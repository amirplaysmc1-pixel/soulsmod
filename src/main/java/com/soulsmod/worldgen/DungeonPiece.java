package com.soulsmod.worldgen;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.PoolStructurePiece;
import net.minecraft.structure.StructureManager;
import net.minecraft.structure.pool.StructurePoolElement;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;

/**
 * Jigsaw piece of the dungeon. It keeps the vanilla JIGSAW piece type, so saved pieces
 * reload as plain jigsaw pieces and need no extra registration.
 */
public class DungeonPiece extends PoolStructurePiece {
    public DungeonPiece(StructureManager manager, StructurePoolElement element, BlockPos pos,
                        int groundLevelDelta, BlockRotation rotation, BlockBox boundingBox) {
        super(manager, element, pos, groundLevelDelta, rotation, boundingBox);
    }

    public DungeonPiece(StructureManager manager, NbtCompound nbt) {
        super(manager, nbt);
    }
}
