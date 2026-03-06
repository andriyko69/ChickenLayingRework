package io.github.andriyko69.chickenlayingrework;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.animal.Chicken;

public class ChickenLayingReworkData {
    private ChickenLayingReworkData() {}

    public static final EntityDataAccessor<Integer> CHICKEN_VARIANT =
            SynchedEntityData.defineId(Chicken.class, EntityDataSerializers.INT);
}
