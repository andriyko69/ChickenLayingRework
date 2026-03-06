package io.github.andriyko69.chickenlayingrework.mixin.chicken;

import io.github.andriyko69.chickenlayingrework.ChickenLayingReworkData;
import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.Variant;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Chicken.class)
public abstract class ChickenEggLayRedirectMixin {
    @Redirect(
            method = "aiStep()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/animal/Chicken;spawnAtLocation(Lnet/minecraft/world/level/ItemLike;)Lnet/minecraft/world/entity/item/ItemEntity;"
            )
    )
    private ItemEntity clrw_redirectEggDrop(Chicken self, ItemLike itemLike) {
        if (!self.level().isClientSide) {
            int cur = self.getEntityData().get(ChickenLayingReworkData.CHICKEN_VARIANT);
            if (cur != Variant.READY.getId()) {
                self.getEntityData().set(ChickenLayingReworkData.CHICKEN_VARIANT, Variant.READY.getId());
            }
        }
        return null;
    }

    @Redirect(
            method = "aiStep()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/animal/Chicken;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"
            )
    )
    private void clrw_redirectEggSound(Chicken self, net.minecraft.sounds.SoundEvent sound, float volume, float pitch) {
        if (!self.level().isClientSide
                && sound == net.minecraft.sounds.SoundEvents.CHICKEN_EGG
                && self.getEntityData().get(ChickenLayingReworkData.CHICKEN_VARIANT) == Variant.READY.getId()) {
            return;
        }
        self.playSound(sound, volume, pitch);
    }

    @Inject(method = "aiStep()V", at = @At("TAIL"))
    private void clrw_freezeEggTimer(CallbackInfo ci) {
        Chicken self = (Chicken) (Object) this;
        if (self.level().isClientSide) return;

        if (self.getEntityData().get(ChickenLayingReworkData.CHICKEN_VARIANT) == Variant.READY.getId()) {
            self.eggTime = 1;
        }
    }
}