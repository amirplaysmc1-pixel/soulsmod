package com.soulsmod.souls;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.LiteralText;

public final class SoulsEvents {
    private SoulsEvents() {
    }

    public static void register() {
        // Fabric API 0.42.0+1.16 has no ServerLivingEntityEvents.AFTER_DEATH (added in later versions).
        // AFTER_KILLED_OTHER_ENTITY fires from LivingEntity#onDeath with the killer, which is what we need.
        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register(SoulsEvents::onKilled);
    }

    private static void onKilled(ServerWorld world, Entity killer, LivingEntity killed) {
        if (!(killer instanceof ServerPlayerEntity) || !(killed instanceof MobEntity)) {
            return;
        }
        ServerPlayerEntity player = (ServerPlayerEntity) killer;
        long total = SoulsState.get(world.getServer()).increment();
        player.sendMessage(new LiteralText("Souls: " + total), true);
    }
}
