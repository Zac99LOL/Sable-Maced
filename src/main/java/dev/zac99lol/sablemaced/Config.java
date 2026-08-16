package dev.zac99lol.sablemaced;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = SableMaced.MOD_ID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.DoubleValue DENSITY_EFFECT = BUILDER.comment("The effect that density will have on the impulse, calculated at the very start").defineInRange("densityEffect", (double) 0.4, 0, 2147483647);
    private static final ModConfigSpec.DoubleValue FALL_DISTANCE_EFFECT = BUILDER.comment("The effect that fall distance will have on the impulse, calculated in between the enchantments").defineInRange("fallDistanceEffect", (double) 4, 0, 2147483647);
    private static final ModConfigSpec.DoubleValue WIND_BURST_EFFECT = BUILDER.comment("The effect that wind burst will have on the impulse, calculated at the end").defineInRange("windBurstEffect", (double) 0.6, 0, 2147483647);

    static final ModConfigSpec SPEC = BUILDER.build();

    public static double densityEffect;
    public static double fallDistanceEffect;
    public static double windBurstEffect;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        densityEffect = DENSITY_EFFECT.get();
        fallDistanceEffect = FALL_DISTANCE_EFFECT.get();
        windBurstEffect = WIND_BURST_EFFECT.get();
    }
}
