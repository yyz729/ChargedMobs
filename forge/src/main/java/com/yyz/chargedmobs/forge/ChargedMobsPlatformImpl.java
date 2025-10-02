package com.yyz.chargedmobs.forge;

import com.yyz.chargedmobs.ChargedMobsPlatform;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

public class ChargedMobsPlatformImpl {
    /**
     * This is our actual method to {@link ChargedMobsPlatform#getConfigDirectory()}.
     */
    public static Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();

    }
}
