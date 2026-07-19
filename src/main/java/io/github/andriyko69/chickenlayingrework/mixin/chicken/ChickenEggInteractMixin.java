package io.github.andriyko69.chickenlayingrework.mixin.chicken;

import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.ChickenVariantAccess;
import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.Variant;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Animal.class)
public abstract class ChickenEggInteractMixin {

    @Inject(
            method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;",
            at = @At("HEAD"), cancellable = true
    )
    private void clrw_mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {

        if (!((Object) this instanceof Chicken)) return;
        Chicken self = (Chicken) (Object) this;

        if (hand != InteractionHand.MAIN_HAND) return;
        if (!player.getItemInHand(hand).isEmpty()) return;
        if (self.isBaby() || !self.isAlive()) return;

        ChickenVariantAccess variantAccess = (ChickenVariantAccess) self;
        if (variantAccess.clrw$getVariant() != Variant.READY) return;

        if (!self.level().isClientSide) {
            self.playSound(SoundEvents.CHICKEN_EGG, 1.0F,
                    (self.getRandom().nextFloat() - self.getRandom().nextFloat()) * 0.2F + 1.0F);
            self.spawnAtLocation(Items.EGG);
            self.gameEvent(GameEvent.ENTITY_INTERACT);

            variantAccess.clrw$setVariant(Variant.DEFAULT);
            self.eggTime = self.getRandom().nextInt(6000) + 6000;
        }

        cir.setReturnValue(InteractionResult.sidedSuccess(self.level().isClientSide));
    }
}
