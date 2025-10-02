package com.yyz.chargedmobs.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public boolean autoGenerate = true;

    public boolean NaturallyCharged = true;
    public boolean NaturallyChargedNeedRain = true;
    public double ChargedChange = 0.05;

    //all version
    public Map<String, Double> damageMul = new HashMap<>();
    public Map<String, Double> damageAdd = new HashMap<>();
    public Map<String, Double> armorMul = new HashMap<>();
    public Map<String, Double> armorAdd = new HashMap<>();
    public Map<String, Double> toughnessMul = new HashMap<>();
    public Map<String, Double> toughnessAdd = new HashMap<>();
    public Map<String, Double> knockbackMul = new HashMap<>();
    public Map<String, Double> knockbackAdd = new HashMap<>();
    public Map<String, Double> knockbackResistanceMul = new HashMap<>();
    public Map<String, Double> knockbackResistanceAdd = new HashMap<>();
    public Map<String, Double> followRangeMul = new HashMap<>();
    public Map<String, Double> followRangeAdd = new HashMap<>();
    public Map<String, Double> healthMul = new HashMap<>();
    public Map<String, Double> healthAdd = new HashMap<>();
    public Map<String, Double> moveSpeedMul = new HashMap<>();
    public Map<String, Double> moveSpeedAdd = new HashMap<>();

    public Map<String, Double> flyingSpeedMul = new HashMap<>();
    public Map<String, Double> flyingSpeedAdd = new HashMap<>();
    public Map<String, Double> spawnReinforcementsMul = new HashMap<>();
    public Map<String, Double> spawnReinforcementsAdd = new HashMap<>();


    //>=1.20.2
//    public Map<String, Double> absorptionMul = new HashMap<>();
//    public Map<String, Double> absorptionAdd = new HashMap<>();

    public Set<String> immunityLightning  = Set.of(
            "minecraft:slime",
            "minecraft:spider"
    );

    public Set<String> randomAttribute  = Set.of(
            "armorAdd",
            "healthAdd",
            "healthMul",
            "followRangeAdd",
            "followRangeMul",
            "knockbackResistanceAdd"
    );

    public Set<String> banMobs  = Set.of(
            "minecraft:wither_skeleton",
            "minecraft:creeper",
            "minecraft:guardian",
            "minecraft:elder_guardian",
            "minecraft:warden",
            "minecraft:silverfish",
            "minecraft:breeze",
            "minecraft:phantom",
            "minecraft:vex",
            "minecraft:hoglin",
            "minecraft:zoglin",
            "minecraft:piglin_brute",
            "minecraft:ghast",
            "minecraft:blaze",
            "minecraft:magma_cube",
            "minecraft:endermite",
            "minecraft:shulker",
            "minecraft:creaking"
    );

    {
        armorAdd.put("minecraft:zombie",4.0);
        armorAdd.put("minecraft:drowned",4.0);
        armorAdd.put("minecraft:husk",4.0);
        armorAdd.put("minecraft:zombie_villager",4.0);

        moveSpeedAdd.put("minecraft:skeleton",0.1);
        moveSpeedAdd.put("minecraft:stray",0.1);
        moveSpeedAdd.put("minecraft:bogged",0.1);

        healthAdd.put("minecraft:slime",6.0);
        healthAdd.put("minecraft:spider",6.0);

        damageAdd.put("minecraft:enderman",4.0);

        followRangeAdd.put("minecraft:pillager",12.0);
        followRangeAdd.put("minecraft:evoker",12.0);
        followRangeAdd.put("minecraft:vindicator",12.0);

        knockbackAdd.put("minecraft:ravager",1.5);

        knockbackResistanceAdd.put("minecraft:witch",0.5);

    }


    public static ModConfig loadConfig(File file) {
        ModConfig config;

        if (file.exists() && file.isFile()) {
            try (
                    FileInputStream fileInputStream = new FileInputStream(file);
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            ) {
                config = GSON.fromJson(bufferedReader, ModConfig.class);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config", e);
            }
        } else {
            config = new ModConfig();
        }
        if(config.autoGenerate) {
            config.syncWithRegisteredEntities();
        }
        config.saveConfig(file);

        return config;
    }

    public void saveConfig(File config) {
        try (
                FileOutputStream stream = new FileOutputStream(config);
                Writer writer = new OutputStreamWriter(stream, StandardCharsets.UTF_8);
        ) {
            GSON.toJson(this, writer);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config", e);
        }
    }


    public void syncWithRegisteredEntities() {
        Registry<EntityType<?>> registry = BuiltInRegistries.ENTITY_TYPE;

        // 创建属性配置映射，键为属性名，值为对应的Map和默认值
        Map<String, MapConfigEntry> attributeConfigs = new HashMap<>();
        // 所有版本的属性
        attributeConfigs.put("damageMul", new MapConfigEntry(damageMul, 0.5));
        attributeConfigs.put("damageAdd", new MapConfigEntry(damageAdd, 4.0));
        attributeConfigs.put("armorMul", new MapConfigEntry(armorMul, 0.5));
        attributeConfigs.put("armorAdd", new MapConfigEntry(armorAdd, 4.0));
        attributeConfigs.put("toughnessMul", new MapConfigEntry(toughnessMul, 0.5));
        attributeConfigs.put("toughnessAdd", new MapConfigEntry(toughnessAdd, 5.0));
        attributeConfigs.put("knockbackMul", new MapConfigEntry(knockbackMul, 0.5));
        attributeConfigs.put("knockbackAdd", new MapConfigEntry(knockbackAdd, 1.5));
        attributeConfigs.put("knockbackResistanceMul", new MapConfigEntry(knockbackResistanceMul, 0.5));
        attributeConfigs.put("knockbackResistanceAdd", new MapConfigEntry(knockbackResistanceAdd, 0.3));
        attributeConfigs.put("followRangeMul", new MapConfigEntry(followRangeMul, 0.5));
        attributeConfigs.put("followRangeAdd", new MapConfigEntry(followRangeAdd, 16.0));
        attributeConfigs.put("healthMul", new MapConfigEntry(healthMul, 0.5));
        attributeConfigs.put("healthAdd", new MapConfigEntry(healthAdd, 7.0));
        attributeConfigs.put("moveSpeedMul", new MapConfigEntry(moveSpeedMul, 0.3));
        attributeConfigs.put("moveSpeedAdd", new MapConfigEntry(moveSpeedAdd, 0.1));
        attributeConfigs.put("flyingSpeedMul", new MapConfigEntry(flyingSpeedMul, 0.5));
        attributeConfigs.put("flyingSpeedAdd", new MapConfigEntry(flyingSpeedAdd, 0.1));
        attributeConfigs.put("spawnReinforcementsMul", new MapConfigEntry(spawnReinforcementsMul, 0.5));
        attributeConfigs.put("spawnReinforcementsAdd", new MapConfigEntry(spawnReinforcementsAdd, 0.1));

        // 根据randomAttribute生成可随机选择的配置项列表
        List<MapConfigEntry> dynamicRandomList = new ArrayList<>();
        for (String attr : randomAttribute) {
            MapConfigEntry entry = attributeConfigs.get(attr);
            if (entry != null) {
                dynamicRandomList.add(entry);
            }
        }

        if (dynamicRandomList.isEmpty()) {
            return; // 没有可用的随机属性，不执行生成
        }

        // 所有配置项列表用于检查实体是否存在
        List<MapConfigEntry> allEntries = Arrays.asList(
                new MapConfigEntry(damageMul, 0),
                new MapConfigEntry(damageAdd, 0),
                new MapConfigEntry(armorMul, 0),
                new MapConfigEntry(armorAdd, 0),
                new MapConfigEntry(toughnessMul, 0),
                new MapConfigEntry(toughnessAdd, 0),
                new MapConfigEntry(knockbackMul, 0),
                new MapConfigEntry(knockbackAdd, 0),
                new MapConfigEntry(knockbackResistanceMul, 0),
                new MapConfigEntry(knockbackResistanceAdd, 0),
                new MapConfigEntry(followRangeMul, 0),
                new MapConfigEntry(followRangeAdd, 0),
                new MapConfigEntry(healthMul, 0),
                new MapConfigEntry(healthAdd, 0),
                new MapConfigEntry(moveSpeedMul, 0),
                new MapConfigEntry(moveSpeedAdd, 0),
                new MapConfigEntry(flyingSpeedMul, 0),
                new MapConfigEntry(flyingSpeedAdd, 0),
                new MapConfigEntry(spawnReinforcementsMul, 0),
                new MapConfigEntry(spawnReinforcementsAdd, 0)
        );

        Random random = new Random();

        registry.stream()
                .filter(entityType -> !entityType.getCategory().isFriendly() && !banMobs.contains(registry.getKey(entityType).toString()))
                .forEach(entityType -> {
                    ResourceLocation id = registry.getKey(entityType);
                    String key = id.toString();

                    boolean existsInAny = allEntries.stream()
                            .anyMatch(entry -> entry.map.containsKey(key));

                    if (!existsInAny) {
                        // 从dynamicRandomList随机选择配置项并设置默认值
                        MapConfigEntry selected = dynamicRandomList.get(random.nextInt(dynamicRandomList.size()));
                        selected.map.put(key, selected.defaultValue);
                    }
                });
    }

    private record MapConfigEntry(Map<String, Double> map, double defaultValue) {}
}
