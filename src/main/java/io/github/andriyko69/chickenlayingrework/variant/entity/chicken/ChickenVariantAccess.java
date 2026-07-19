package io.github.andriyko69.chickenlayingrework.variant.entity.chicken;

import net.minecraft.network.syncher.SynchedEntityData;

public interface ChickenVariantAccess {
    Variant clrw$getVariant();

    void clrw$setVariant(Variant variant);

    void clrw$defineVariantData(SynchedEntityData.Builder builder);
}
