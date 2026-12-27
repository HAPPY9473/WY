package example.taczcosmetic;

import net.minecraftforge.common.ForgeConfigSpec;

public final class CosmeticConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.BooleanValue RUN_SWAY;
    public static final ForgeConfigSpec.BooleanValue JUMP_LANDING;
    public static final ForgeConfigSpec.DoubleValue INTENSITY;
    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("general");
        ENABLED = BUILDER.comment("Master switch for cosmetic movement camera effects.")
                .define("enabled", true);
        RUN_SWAY = BUILDER.comment("Enable subtle camera roll while moving on the ground.")
                .define("runSway", true);
        JUMP_LANDING = BUILDER.comment("Enable subtle camera feedback on jump and landing.")
                .define("jumpLanding", true);
        INTENSITY = BUILDER.comment("Overall effect strength. 0 disables the effect; 1 is the default.")
                .defineInRange("intensity", 1.0D, 0.0D, 2.0D);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private CosmeticConfig() {}
}
