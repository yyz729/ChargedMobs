package com.yyz.chargedmobs.fabric;

import com.yyz.chargedmobs.ChargedMobsPlatform;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public class ChargedMobsPlatformImpl {
    /**
     * This is our actual method to {@link ChargedMobsPlatform#getConfigDirectory()}.
     */
    public static Path getConfigDirectory() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
