package com.yyz.chargedmobs.mixin;

import com.yyz.chargedmobs.client.render.entity.feature.ChargedFeatureRenderer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, M extends EntityModel<T>> extends EntityRenderer<T> implements RenderLayerParent<T, M> {
    @Shadow @Final protected List<RenderLayer<T, M>> layers;

    protected LivingEntityRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }


    @Inject(method = "<init>", at = @At("RETURN"))
    private void injectCustomFeature(EntityRendererProvider.Context context, EntityModel entityModel, float f, CallbackInfo ci) {
        LivingEntityRenderer renderer = (LivingEntityRenderer) (Object) this;
        layers.add((RenderLayer<T, M>) new ChargedFeatureRenderer(renderer));
    }
}
