package com.soulsmod.mixin;

import com.soulsmod.worldgen.DungeonStructureSupplier;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.gen.feature.ConfiguredStructureFeature;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GenerationSettings.class)
public abstract class GenerationSettingsMixin {
    @Shadow
    @Final
    @Mutable
    private List<Supplier<ConfiguredStructureFeature<?, ?>>> structureFeatures;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void soulsmod$addDungeon(CallbackInfo ci) {
        // The incoming list may be immutable (ImmutableList), so copy it first.
        List<Supplier<ConfiguredStructureFeature<?, ?>>> mutable = new ArrayList<Supplier<ConfiguredStructureFeature<?, ?>>>(this.structureFeatures);
        for (Supplier<ConfiguredStructureFeature<?, ?>> existing : mutable) {
            if (existing instanceof DungeonStructureSupplier) {
                this.structureFeatures = mutable;
                return;
            }
        }
        mutable.add(new DungeonStructureSupplier());
        this.structureFeatures = mutable;
    }
}
