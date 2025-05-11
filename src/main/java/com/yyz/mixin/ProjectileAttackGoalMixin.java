package com.yyz.mixin;

import com.yyz.ChargedMobs;
import net.minecraft.client.render.entity.feature.SkinOverlayOwner;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.ProjectileAttackGoal;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ProjectileAttackGoal.class)
public abstract class ProjectileAttackGoalMixin extends Goal {

    @Shadow @Final private MobEntity mob;

    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;floor(F)I"))
    private float injected(float value) {
        return ((SkinOverlayOwner)mob).shouldRenderOverlay() ? (int) (value * ChargedMobs.getConfig().RangedIntervalScale) : value;
    }
    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;floor(D)I"))
    private double injected1(double value) {
        return ((SkinOverlayOwner)mob).shouldRenderOverlay() ? (int) (value * ChargedMobs.getConfig().RangedIntervalScale) : value;
    }

}
