package io.github.andriyko69.chickenlayingrework.mixin.chicken;

import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.ChickenVariantAccess;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AgeableMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AgeableMob.class)
public abstract class ChickenVariantSyncedDataMixin {

    @Inject(method = "defineSynchedData(Lnet/minecraft/network/syncher/SynchedEntityData$Builder;)V",
            at = @At("TAIL"))
    private void clrw$defineSynchedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        if ((Object) this instanceof ChickenVariantAccess variantAccess) {
            variantAccess.clrw$defineVariantData(builder);
        }
    }
}
