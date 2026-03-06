package io.github.andriyko69.chickenlayingrework.mixin.chicken;

import io.github.andriyko69.chickenlayingrework.ChickenLayingReworkData;
import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.Variant;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.Chicken;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AgeableMob.class)
public abstract class ChickenVariantSyncedDataMixin {

    @Inject(method = "defineSynchedData(Lnet/minecraft/network/syncher/SynchedEntityData$Builder;)V",
            at = @At("TAIL"))
    private void clrw_defineSynchedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        if ((Object) this instanceof Chicken) {
            builder.define(ChickenLayingReworkData.CHICKEN_VARIANT, Variant.DEFAULT.getId());
        }
    }
}