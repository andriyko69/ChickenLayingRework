package io.github.andriyko69.chickenlayingrework.mixin.chicken;

import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.ChickenVariantAccess;
import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.Variant;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.animal.Chicken;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Chicken.class)
public abstract class ChickenVariantMixin implements ChickenVariantAccess {
    @Unique
    private static final String CLRW_VARIANT_TAG = "ChickenLayingReworkVariant";

    // This must be initialized as part of Chicken.<clinit>, before any Chicken data builder is created.
    @Unique
    private static final EntityDataAccessor<Integer> CLRW_VARIANT =
            SynchedEntityData.defineId(Chicken.class, EntityDataSerializers.INT);

    @Override
    public Variant clrw$getVariant() {
        Chicken self = (Chicken) (Object) this;
        return Variant.byId(self.getEntityData().get(CLRW_VARIANT));
    }

    @Override
    public void clrw$setVariant(Variant variant) {
        Chicken self = (Chicken) (Object) this;
        self.getEntityData().set(CLRW_VARIANT, variant.getId());
    }

    @Override
    public void clrw$defineVariantData(SynchedEntityData.Builder builder) {
        builder.define(CLRW_VARIANT, Variant.DEFAULT.getId());
    }

    @Inject(
            method = "addAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V",
            at = @At("TAIL")
    )
    private void clrw$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        tag.putInt(CLRW_VARIANT_TAG, this.clrw$getVariant().getId());
    }

    @Inject(
            method = "readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V",
            at = @At("TAIL")
    )
    private void clrw$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        Chicken self = (Chicken) (Object) this;
        Variant variant = tag.contains(CLRW_VARIANT_TAG)
                ? Variant.byId(tag.getInt(CLRW_VARIANT_TAG))
                : self.eggTime <= 1 ? Variant.READY : Variant.DEFAULT;
        this.clrw$setVariant(variant);
    }
}
