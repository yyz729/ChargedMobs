package com.yyz.chargedmobs.mixin;


import com.yyz.chargedmobs.ChargedHelper;
import com.yyz.chargedmobs.ChargedMobs;
import com.yyz.chargedmobs.api.ChargedEntity;
import com.yyz.chargedmobs.config.ModConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements ChargedEntity {

    @Unique
    private static final EntityDataAccessor<Boolean> CHARGED = SynchedEntityData.defineId(LivingEntityMixin.class, EntityDataSerializers.BOOLEAN);
    @Unique
    LivingEntity entity = (LivingEntity) (Object) this;
    public LivingEntityMixin(EntityType<?> type, Level world) {
        super(type, world);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void injectInitDataTracker(CallbackInfo ci) {
        this.entityData.define(CHARGED, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void injectWriteCustomDataToNbt(CompoundTag nbt, CallbackInfo ci) {
        if ((Boolean)this.entityData.get(CHARGED)) {
            nbt.putBoolean("powered", true);
        }

    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void injectReadCustomDataToNbt(CompoundTag nbt, CallbackInfo ci) {

        this.entityData.set(CHARGED, nbt.getBoolean("powered"));
    }


    @Override
    public boolean chargedMobs_1_21_4$isCharged() {
        return (Boolean)this.entityData.get(CHARGED) && ChargedMobs.enabledCharged(getType());
    }

    @Override
    public void thunderHit(ServerLevel world, LightningBolt lightning) {



        // 获取配置和实体ID
        ModConfig config = ChargedMobs.getConfig();
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(getType());
        String key = id.toString();

        if(!ChargedMobs.getConfig().healthAdd.containsKey(key) && !ChargedMobs.getConfig().healthMul.containsKey(key) && !ChargedMobs.getConfig().immunityLightning.contains(key)) {
            super.thunderHit(world, lightning);
        }

        if(entity.tickCount < 20) return;
        if(!ChargedMobs.enabledCharged(getType())) return;
        if (chargedMobs_1_21_4$isCharged()) return; // 已充能的生物不再处理

        // 应用属性修改
        ChargedHelper.applyAttributeModifiers(entity,config, key);

        this.entityData.set(CHARGED, true);
    }


}
