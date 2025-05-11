package com.yyz.mixin;

import com.yyz.ChargedMobs;
import net.minecraft.client.render.entity.feature.SkinOverlayOwner;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.entity.ai.goal.BowAttackGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.mob.HostileEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BowAttackGoal.class)
public abstract class BowAttackGoalMixin<T extends HostileEntity & RangedAttackMob> extends Goal {

    @Shadow @Final private T actor;

    @Shadow private int attackInterval;

    @Inject(method = "start", at = @At("TAIL"))
    private void injectStart(CallbackInfo ci) {
        if(!((SkinOverlayOwner)actor).shouldRenderOverlay()) return;
        this.attackInterval = (int) (this.attackInterval * ChargedMobs.getConfig().RangedIntervalScale);
    }

    @ModifyConstant(method = "tick", constant = @Constant(intValue = 20,ordinal = 2))
    private int injectTick(int value) {
        return ((SkinOverlayOwner)actor).shouldRenderOverlay() ? (int) (value * ChargedMobs.getConfig().RangedIntervalScale) : value;
    }
}
