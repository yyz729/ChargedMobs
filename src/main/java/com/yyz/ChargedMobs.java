package com.yyz;

import com.yyz.config.ChargedMobsConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.InvalidIdentifierException;

import java.io.File;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class ChargedMobs implements ModInitializer {


    private static ChargedMobsConfig config;
    @Override
    public void onInitialize() {
        config = ChargedMobsConfig.loadConfig(new File(FabricLoader.getInstance().getConfigDir() + "/charged_mobs.json"));
    }

    public static ChargedMobsConfig getConfig() {
        return config;
    }

    public static boolean enabledCharged(EntityType entityType) {
        Identifier id = Registries.ENTITY_TYPE.getId(entityType);
        return convertStringSetToIdentifierSet(getConfig().ChargedMobs).contains(id);
    }

    private static Set<Identifier> convertStringSetToIdentifierSet(Set<String> stringSet) {
        return stringSet.stream()
                .map(s -> {
                    try {
                        return new Identifier(s);
                    } catch (InvalidIdentifierException e) {
                        System.err.println("Invalid Identifier: " + s);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }
}
