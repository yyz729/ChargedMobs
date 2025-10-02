package com.yyz.chargedmobs;

import com.yyz.chargedmobs.config.ModConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Unique;

import java.util.UUID;

public class ChargedHelper {
    @Unique
    public static void applyAttributeModifiers(LivingEntity entity, ModConfig config, String entityKey) {
        UUID damageMul = UUID.fromString("04A56C85-D5EF-4924-B8EC-B239422C5410");
        UUID damageAdd = UUID.fromString("93676D03-D7A5-4D05-8216-75CA23793636");

        UUID armorMul = UUID.fromString("4F99AF93-643F-47A5-97AB-89961510B1EA");
        UUID armorAdd = UUID.fromString("62ABF023-C1D2-49D9-BF6E-5B4BDCEA5171");

        UUID toughnessMul = UUID.fromString("C660173F-D8FD-4F36-A631-470582F369B1");
        UUID toughnessAdd = UUID.fromString("CA2DDD86-D871-4962-9D5C-06BE876A5D34");

        UUID knockbackMul = UUID.fromString("C6DA7DBD-F498-4CED-B511-F2ED6E7D4A5D");
        UUID knockbackAdd = UUID.fromString("AC3D37C7-62D6-4214-9091-7A0A9D1E9731");

        UUID knockbackResistanceMul = UUID.fromString("35E3D199-01CF-466E-9315-70F4560913CC");
        UUID knockbackResistanceAdd = UUID.fromString("18CFEDD3-9459-40E4-B1F8-B1841EA24207");

        UUID followRangeMul = UUID.fromString("3AE9EB9A-03C6-4B5D-96E8-835A3918FE19");
        UUID followRangeAdd = UUID.fromString("8496BDD4-05E4-4E69-ADC1-4A1168BB76CB");

        UUID healthMul = UUID.fromString("F02DAD5A-D077-422D-9E77-76A72302D15E");
        UUID healthAdd = UUID.fromString("AA64B117-4F06-460B-BD2D-D4FDA8546B9D");

        UUID moveSpeedMul = UUID.fromString("BF31C0AD-FE0B-4EFD-A664-D78C5C8C514C");
        UUID moveSpeedAdd = UUID.fromString("0231DD5F-58E8-429E-975D-82859C4D2DE4");

        UUID flyingSpeedMul = UUID.fromString("EF0C629E-2046-4E05-9693-37559961B0E1");
        UUID flyingSpeedAdd = UUID.fromString("C1408C86-7D1F-48A5-AB1C-4BAFB730CF5D");

        UUID spawnReinforcementsMul = UUID.fromString("D0889F41-6546-4D36-8144-ECF2920FDEA2");
        UUID spawnReinforcementsAdd = UUID.fromString("C255989F-CD94-4FF7-9AA1-D1B0DB7D3E06");

        UUID absorptionMul = UUID.fromString("50FFC94C-3689-4FED-8E0D-81041A55419D");
        UUID absorptionAdd = UUID.fromString("1DE35C23-0C73-40CB-BEE0-C9FD8E52C18C");

        UUID fallDamageMultiplierMul = UUID.fromString("968BFC0D-6432-4812-9DED-A9385143523E");
        UUID fallDamageMultiplierAdd = UUID.fromString("F6079C08-AB3B-4C28-B928-546C64C03B00");

        UUID scaleMul = UUID.fromString("3614D9CC-385B-42CE-8E96-57FD5BFDD9E3");
        UUID scaleAdd = UUID.fromString("40D02216-63EC-4F39-9B9F-E0760F6A2355");

        UUID gravityMul = UUID.fromString("28E602CF-9413-4AAA-9BEB-086A2326C54A");
        UUID gravityAdd = UUID.fromString("EA07F3E1-2998-46AC-8B98-335062A99872");

        UUID jumpStrengthMul = UUID.fromString("25552285-FB35-4469-9894-C5FE7838B73D");
        UUID jumpStrengthAdd = UUID.fromString("25180976-4B98-4E29-906E-8910BA8CE4A4");

        UUID safeFallDistanceMul = UUID.fromString("699000AE-AC55-417F-882F-2A98779BB9AB");
        UUID safeFallDistanceAdd = UUID.fromString("EAABC272-EF64-4D89-845C-CE1839D76C08");

        UUID stepHeightMul = UUID.fromString("098B86CE-B510-4615-BF73-CD43B688C0E0");
        UUID stepHeightAdd = UUID.fromString("E78622E4-82C7-4ED0-A497-BF09BAD2C6EC");

        UUID explosionKnockbackResistanceMul = UUID.fromString("15D9D0AC-C246-4C82-9442-94AEF873CF3D");
        UUID explosionKnockbackResistanceAdd = UUID.fromString("424842D0-F2EA-4BEF-B38A-CF133F79C947");

        UUID burningTimeMul = UUID.fromString("29D57B31-ACDD-4F8A-A8D4-E32201AE671F");
        UUID burningTimeAdd = UUID.fromString("EFD40E19-28D9-4C9E-B39D-7F3610BB0E4C");

        UUID movementEfficiencyMul = UUID.fromString("04D5F5C9-C673-4FAD-BDB3-2A44B78FAE9C");
        UUID movementEfficiencyAdd = UUID.fromString("FE4CEE88-7C97-4E43-8F6E-07D5DC898D14");

        UUID oxygenBonusMul = UUID.fromString("58735D9A-FD64-4A21-BD03-A6DFF2134A48");
        UUID oxygenBonusAdd = UUID.fromString("148F293A-88FC-429E-BB24-A8AEE9FD897B");

        UUID waterMovementEfficiencyMul = UUID.fromString("543BAAA0-2738-4EA9-ACE8-66BBE095F8C1");
        UUID waterMovementEfficiencyAdd = UUID.fromString("364682AE-D385-48F0-BE97-D9C65F9FEC68");


        // 攻击伤害（保持不变）
        applyModifier(entity,Attributes.ATTACK_DAMAGE,
                damageMul, damageAdd,
                config.damageMul.get(entityKey),
                config.damageAdd.get(entityKey));

        // 护甲值（保持不变）
        applyModifier(entity,Attributes.ARMOR,
                armorMul, armorAdd,
                config.armorMul.get(entityKey),
                config.armorAdd.get(entityKey));

        // 护甲韧性（保持不变）
        applyModifier(entity,Attributes.ARMOR_TOUGHNESS,
                toughnessMul, toughnessAdd,
                config.toughnessMul.get(entityKey),
                config.toughnessAdd.get(entityKey));

        // 击退（保持不变）
        applyModifier(entity,Attributes.ATTACK_KNOCKBACK,
                knockbackMul, knockbackAdd,
                config.knockbackMul.get(entityKey),
                config.knockbackAdd.get(entityKey));

        // 击退抗性（保持不变）
        applyModifier(entity,Attributes.KNOCKBACK_RESISTANCE,
                knockbackResistanceMul, knockbackResistanceAdd,
                config.knockbackResistanceMul.get(entityKey),
                config.knockbackResistanceAdd.get(entityKey));

        // 跟随距离（已修复）
        applyModifier(entity,Attributes.FOLLOW_RANGE,
                followRangeMul, followRangeAdd,
                config.followRangeMul.get(entityKey),
                config.followRangeAdd.get(entityKey));

        // 生命值（已修复）
        applyModifier(entity,Attributes.MAX_HEALTH,
                healthMul, healthAdd,
                config.healthMul.get(entityKey),
                config.healthAdd.get(entityKey));

        // 移动速度（已修复）
        applyModifier(entity,Attributes.MOVEMENT_SPEED,
                moveSpeedMul, moveSpeedAdd,
                config.moveSpeedMul.get(entityKey),
                config.moveSpeedAdd.get(entityKey));

        // 飞行速度（已修复）
        applyModifier(entity,Attributes.FLYING_SPEED,
                flyingSpeedMul, flyingSpeedAdd,
                config.flyingSpeedMul.get(entityKey),
                config.flyingSpeedAdd.get(entityKey));

        // 僵尸支援（已修复）
        applyModifier(entity,Attributes.SPAWN_REINFORCEMENTS_CHANCE,
                spawnReinforcementsMul, spawnReinforcementsAdd,
                config.spawnReinforcementsMul.get(entityKey),
                config.spawnReinforcementsAdd.get(entityKey));

//        // 伤害吸收（已修复）
//        applyModifier(entity,Attributes.MAX_ABSORPTION,
//                absorptionMul, absorptionAdd,
//                config.absorptionMul.get(entityKey),
//                config.absorptionAdd.get(entityKey));

//        // 掉落伤害倍率（已修复）
//        applyModifier(entity,Attributes.FALL_DAMAGE_MULTIPLIER,
//                fallDamageMultiplierMul, fallDamageMultiplierAdd,
//                config.fallDamageMultiplierMul.get(entityKey),
//                config.fallDamageMultiplierAdd.get(entityKey));
//
//        // 尺寸（已修复）
//        applyModifier(entity,Attributes.SCALE,
//                scaleMul, scaleAdd,
//                config.scaleMul.get(entityKey),
//                config.scaleAdd.get(entityKey));
//
//        // 重力（已修复）
//        applyModifier(entity,Attributes.GRAVITY,
//                gravityMul, gravityAdd,
//                config.gravityMul.get(entityKey),
//                config.gravityAdd.get(entityKey));
//
//        // 跳跃强度（已修复）
//        applyModifier(entity,Attributes.JUMP_STRENGTH,
//                jumpStrengthMul, jumpStrengthAdd,
//                config.jumpStrengthMul.get(entityKey),
//                config.jumpStrengthAdd.get(entityKey));
//
//        // 安全摔落（已修复）
//        applyModifier(entity,Attributes.SAFE_FALL_DISTANCE,
//                safeFallDistanceMul, safeFallDistanceAdd,
//                config.safeFallDistanceMul.get(entityKey),
//                config.safeFallDistanceAdd.get(entityKey));
//
//        // 行走高度（已修复）
//        applyModifier(entity,Attributes.STEP_HEIGHT,
//                stepHeightMul, stepHeightAdd,
//                config.stepHeightMul.get(entityKey),
//                config.stepHeightAdd.get(entityKey));

//        // 爆炸击退抗性（已修复）
//        applyModifier(entity,Attributes.EXPLOSION_KNOCKBACK_RESISTANCE,
//                explosionKnockbackResistanceMul, explosionKnockbackResistanceAdd,
//                config.explosionKnockbackResistanceMul.get(entityKey),
//                config.explosionKnockbackResistanceAdd.get(entityKey));
//
//        // 燃烧时间（已修复）
//        applyModifier(entity,Attributes.BURNING_TIME,
//                burningTimeMul, burningTimeAdd,
//                config.burningTimeMul.get(entityKey),
//                config.burningTimeAdd.get(entityKey));
//
//        // 减速抗性（已修复）
//        applyModifier(entity,Attributes.MOVEMENT_EFFICIENCY,
//                movementEfficiencyMul, movementEfficiencyAdd,
//                config.movementEfficiencyMul.get(entityKey),
//                config.movementEfficiencyAdd.get(entityKey));
//
//        // 氧气（已修复）
//        applyModifier(entity,Attributes.OXYGEN_BONUS,
//                oxygenBonusMul, oxygenBonusAdd,
//                config.oxygenBonusMul.get(entityKey),
//                config.oxygenBonusAdd.get(entityKey));
//
//        // 水下移速抗性（已修复）
//        applyModifier(entity, Attributes.WATER_MOVEMENT_EFFICIENCY,
//                waterMovementEfficiencyMul, waterMovementEfficiencyAdd,
//                config.waterMovementEfficiencyMul.get(entityKey),
//                config.waterMovementEfficiencyAdd.get(entityKey));
    }

    @Unique
    private static void applyModifier(LivingEntity entity, Attribute attribute,
                                      UUID mul, UUID add,
                                      Double mulValue,
                                      Double addValue) {
        AttributeInstance instance = entity.getAttribute(attribute);
        if (instance == null) return;

        // 如果是最大生命值属性，记录当前状态
        double oldHealth = 0;
        double oldMaxHealth = 0;
        boolean isMaxHealth = attribute == Attributes.MAX_HEALTH;

        if (isMaxHealth) {
            oldHealth = entity.getHealth();
            oldMaxHealth = instance.getValue(); // 包含现有修饰符的值
        }

        // 先移除旧修饰符（如果存在）
        instance.removeModifier(mul);
        instance.removeModifier(add);
        // 创建组合运算修饰符
        double totalMultiplier = (mulValue != null) ? mulValue  : 0.0;
        double totalAddition = (addValue != null) ? addValue : 0.0;


        // 创建新的修饰符（乘法操作使用操作号1，加法使用操作号2）
        instance.addPermanentModifier(new AttributeModifier(
                add,"chargedadd",totalAddition,
                AttributeModifier.Operation.ADDITION
        ));
        instance.addPermanentModifier(new AttributeModifier(
                mul,"chargedmul",totalMultiplier,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        ));

        // 如果是最大生命值属性，调整当前生命值
        if (isMaxHealth) {
            double newMaxHealth = instance.getValue();
            double healthIncrease = newMaxHealth - oldMaxHealth;
            double newHealth = oldHealth + healthIncrease;

            // 确保生命值在合法范围内 (0 < health ≤ maxHealth)
            newHealth = Math.min(newHealth, newMaxHealth);
            newHealth = Math.max(newHealth, 0.0);

            entity.setHealth((float) newHealth);
        }
    }
}
