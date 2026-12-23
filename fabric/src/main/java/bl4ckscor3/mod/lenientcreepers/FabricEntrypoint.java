package bl4ckscor3.mod.lenientcreepers;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class FabricEntrypoint implements ModInitializer {
	@Override
	public void onInitialize() {
		ConfigRegistry.INSTANCE.register(LenientCreepers.MODID, ModConfig.Type.SYNCED, Configuration.CONFIG_SPEC);
	}
}
