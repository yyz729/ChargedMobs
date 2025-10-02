package com.yyz.chargedmobs.mixin;

import com.yyz.chargedmobs.ChargedHelper;
import com.yyz.chargedmobs.ChargedMobs;
import com.yyz.chargedmobs.config.ModConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
public class ServerWordMixin {

    @Inject(method = "addFreshEntity", at = @At("TAIL"))
    private void injectInitDataTracker(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof LivingEntity entity1) {
            if(!ChargedMobs.getConfig().NaturallyCharged) return;
            if(ChargedMobs.getConfig().NaturallyChargedNeedRain && !entity1.level().isRaining()) return;

            boolean powered = entity1.getRandom().nextDouble() < ChargedMobs.getConfig().ChargedChange;
            CompoundTag nbt = entity1.saveWithoutId(new CompoundTag());
            nbt.putBoolean("powered", powered);

            entity1.load(nbt);

            // 获取配置和实体ID
            ModConfig config = ChargedMobs.getConfig();
            ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entity1.getType());
            String key = id.toString();

            // 应用属性修改
            if(powered) {
                ChargedHelper.applyAttributeModifiers(entity1, config, key);
            }
        }
    }
}
