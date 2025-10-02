package com.yyz.chargedmobs.forge;

import com.yyz.chargedmobs.ChargedMobs;
import net.minecraftforge.fml.common.Mod;

@Mod(ChargedMobs.MOD_ID)
public final class ChargedMobsForge {
    public ChargedMobsForge() {
        // Run our common setup.
        ChargedMobs.init();
    }
}
