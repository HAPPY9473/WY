package example.taczcosmetic;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

@Mod(TaCZCosmeticAddon.MOD_ID)
public final class TaCZCosmeticAddon {
    public static final String MOD_ID = "tacz_cosmetic_addon";

    public TaCZCosmeticAddon() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT,
                CosmeticConfig.SPEC, "tacz_cosmetic_addon-client.toml");
    }
}
