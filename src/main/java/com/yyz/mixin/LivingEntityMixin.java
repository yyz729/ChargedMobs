package com.yyz.mixin;

import com.yyz.ChargedMobs;
import net.minecraft.client.render.entity.feature.SkinOverlayOwner;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements SkinOverlayOwner {

    @Unique
    private static final TrackedData<Boolean> CHARGED = DataTracker.registerData(LivingEntityMixin.class, TrackedDataHandlerRegistry.BOOLEAN);

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }
    @Unique
    LivingEntity enchantment = (LivingEntity) (Object) this;
    @Inject(method = "getAttributeValue(Lnet/minecraft/entity/attribute/EntityAttribute;)D", at = @At("RETURN"), cancellable = true)
    private void injectInit(EntityAttribute attribute, CallbackInfoReturnable<Double> cir) {
        if(shouldRenderOverlay() && attribute == EntityAttributes.GENERIC_ATTACK_DAMAGE) {
           cir.setReturnValue(cir.getReturnValue() * ChargedMobs.getConfig().MeleeDamageScale);
        }
    }


    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void injectInitDataTracker(CallbackInfo ci) {
        this.dataTracker.startTracking(CHARGED, false);
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void injectWriteCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
        if ((Boolean)this.dataTracker.get(CHARGED)) {
            nbt.putBoolean("powered", true);
        }

    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void injectReadCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
        this.dataTracker.set(CHARGED, nbt.getBoolean("powered"));
    }
    @Override
    public boolean shouldRenderOverlay() {
        return (Boolean)this.dataTracker.get(CHARGED) && ChargedMobs.enabledCharged(getType());
    }

    @Override
    public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
        super.onStruckByLightning(world, lightning);
        this.dataTracker.set(CHARGED, true);
    }
}
