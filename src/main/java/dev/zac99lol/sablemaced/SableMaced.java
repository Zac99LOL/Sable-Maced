package dev.zac99lol.sablemaced;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(SableMaced.MOD_ID)
public class SableMaced {
    public static final String MOD_ID = "sablemaced";

    public SableMaced(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
