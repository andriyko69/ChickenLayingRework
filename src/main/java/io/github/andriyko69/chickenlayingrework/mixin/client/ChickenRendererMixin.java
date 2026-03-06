package io.github.andriyko69.chickenlayingrework.mixin.client;

import com.google.common.collect.Maps;
import io.github.andriyko69.chickenlayingrework.ChickenLayingRework;
import io.github.andriyko69.chickenlayingrework.ChickenLayingReworkData;
import io.github.andriyko69.chickenlayingrework.variant.entity.chicken.Variant;
import net.minecraft.Util;
import net.minecraft.client.renderer.entity.ChickenRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Chicken;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(ChickenRenderer.class)
public abstract class ChickenRendererMixin {
    @Unique
    private static final Map<Variant, ResourceLocation> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(Variant.class), map -> {
                map.put(Variant.DEFAULT, ResourceLocation.withDefaultNamespace("textures/entity/chicken.png"));
                map.put(Variant.READY, ResourceLocation.fromNamespaceAndPath(ChickenLayingRework.MOD_ID, "textures/entity/chicken_ready.png"));
            });

    @Inject(method = "getTextureLocation(Lnet/minecraft/world/entity/animal/Chicken;)Lnet/minecraft/resources/ResourceLocation;",
            at = @At("HEAD"), cancellable = true)
    private void clrw$getTextureLocation(Chicken chicken, CallbackInfoReturnable<ResourceLocation> cir) {
        int id = chicken.getEntityData().get(ChickenLayingReworkData.CHICKEN_VARIANT);
        ResourceLocation tex = LOCATION_BY_VARIANT.get(Variant.byId(id));
        if (tex != null) cir.setReturnValue(tex);
    }
}