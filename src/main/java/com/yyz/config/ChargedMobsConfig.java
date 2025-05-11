package com.yyz.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.entity.mob.VindicatorEntity;
import net.minecraft.entity.mob.WitchEntity;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Set;

public class ChargedMobsConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public final Set<String> ChargedMobs = Set.of(
            "minecraft:skeleton",
            "minecraft:zombie",
            "minecraft:stray",
            "minecraft:bogged",
            "minecraft:drowned",
            "minecraft:husk",
            "minecraft:slime",
            "minecraft:witch",
            "minecraft:zombie_villager",
            "minecraft:pillager",
            "minecraft:ravager",
            "minecraft:spider",
            "minecraft:enderman",
            "minecraft:wolf",
            "minecraft:panda",
            "minecraft:llama",
            "minecraft:trader_llama",
            "minecraft:bee",
            "minecraft:polar_bear",
            "minecraft:cave_spider"
    );


    public double RangedIntervalScale = 0.5;
    public double MeleeDamageScale = 2;

    public static ChargedMobsConfig loadConfig(File file) {
        ChargedMobsConfig config;

        if (file.exists() && file.isFile()) {
            try (
                    FileInputStream fileInputStream = new FileInputStream(file);
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            ) {
                config = GSON.fromJson(bufferedReader, ChargedMobsConfig.class);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config", e);
            }
        } else {
            config = new ChargedMobsConfig();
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



}
