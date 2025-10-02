package com.yyz.chargedmobs;

import com.yyz.chargedmobs.config.ModConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;

import java.io.File;
import java.util.Map;

public final class ChargedMobs {
    public static final String MOD_ID = "chargedmobs";

    private static ModConfig config;
    public static void init() {
        config = ModConfig.loadConfig(new File(ChargedMobsPlatform.getConfigDirectory() + "/chargedmobs.json"));
    }

    public static ModConfig getConfig() {
        return config;
    }

    public static boolean enabledCharged(EntityType<?> entityType) {
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
        ModConfig config = ChargedMobs.getConfig();

        // 检查实体是否存在于任意一个配置 Map 的 key 中
        return isChargedInMap(id, config.damageMul) ||
                isChargedInMap(id, config.damageAdd) ||
                isChargedInMap(id, config.armorMul) ||
                isChargedInMap(id, config.armorAdd) ||
                isChargedInMap(id, config.toughnessMul) ||
                isChargedInMap(id, config.toughnessAdd) ||
                isChargedInMap(id, config.knockbackMul) ||
                isChargedInMap(id, config.knockbackAdd) ||
                isChargedInMap(id, config.knockbackResistanceMul) ||  // 新增
                isChargedInMap(id, config.knockbackResistanceAdd) ||  // 新增
                isChargedInMap(id, config.followRangeMul) ||          // 新增
                isChargedInMap(id, config.followRangeAdd) ||          // 新增
                isChargedInMap(id, config.healthMul) ||
                isChargedInMap(id, config.healthAdd) ||
                isChargedInMap(id, config.moveSpeedMul) ||            // 新增
                isChargedInMap(id, config.moveSpeedAdd) ||            // 新增
                isChargedInMap(id, config.flyingSpeedMul) ||          // 新增
                isChargedInMap(id, config.flyingSpeedAdd) ||          // 新增
                isChargedInMap(id, config.spawnReinforcementsMul) ||  // 新增
                isChargedInMap(id, config.spawnReinforcementsAdd) ;//|| // 新增
//                isChargedInMap(id, config.absorptionMul) ||          // >=1.20.2
//                isChargedInMap(id, config.absorptionAdd);          // >=1.20.2
//                isChargedInMap(id, config.fallDamageMultiplierMul) ||// >=1.20.5
//                isChargedInMap(id, config.fallDamageMultiplierAdd) ||
//                isChargedInMap(id, config.scaleMul) ||
//                isChargedInMap(id, config.scaleAdd) ||
//                isChargedInMap(id, config.gravityMul) ||
//                isChargedInMap(id, config.gravityAdd) ||
//                isChargedInMap(id, config.jumpStrengthMul) ||
//                isChargedInMap(id, config.jumpStrengthAdd) ||
//                isChargedInMap(id, config.safeFallDistanceMul) ||
//                isChargedInMap(id, config.safeFallDistanceAdd) ||
//                isChargedInMap(id, config.stepHeightMul) ||
//                isChargedInMap(id, config.stepHeightAdd);
//                isChargedInMap(id, config.explosionKnockbackResistanceMul) || // >=1.21
//                isChargedInMap(id, config.explosionKnockbackResistanceAdd) ||
//                isChargedInMap(id, config.burningTimeMul) ||
//                isChargedInMap(id, config.burningTimeAdd) ||
//                isChargedInMap(id, config.movementEfficiencyMul) ||
//                isChargedInMap(id, config.movementEfficiencyAdd) ||
//                isChargedInMap(id, config.oxygenBonusMul) ||
//                isChargedInMap(id, config.oxygenBonusAdd) ||
//                isChargedInMap(id, config.waterMovementEfficiencyMul) ||
//                isChargedInMap(id, config.waterMovementEfficiencyAdd);
    }

    // 通用检查方法
    private static boolean isChargedInMap(ResourceLocation id, Map<String, Double> configMap) {
        return configMap.containsKey(id.toString());
    }
}
