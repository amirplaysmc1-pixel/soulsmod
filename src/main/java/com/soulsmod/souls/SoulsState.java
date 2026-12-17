package com.soulsmod.souls;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

/** Global souls counter, saved in the Overworld as data/souls_state.dat. */
public class SoulsState extends PersistentState {
    public static final String KEY = "souls_state";

    private long souls;

    public SoulsState() {
        super(KEY);
    }

    @Override
    public void fromTag(NbtCompound nbt) {
        this.souls = nbt.getLong("Souls");
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        nbt.putLong("Souls", this.souls);
        return nbt;
    }

    public long getSouls() {
        return this.souls;
    }

    public long increment() {
        this.souls++;
        this.markDirty();
        return this.souls;
    }

    public static SoulsState get(MinecraftServer server) {
        ServerWorld overworld = server.getOverworld();
        return overworld.getPersistentStateManager().getOrCreate(SoulsState::new, KEY);
    }
}
