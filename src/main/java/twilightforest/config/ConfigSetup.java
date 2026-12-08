package twilightforest.config;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v5.ModConfigEvents;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;
import twilightforest.TFCommon;

public final class ConfigSetup {

	private static final ModConfigSpec CLIENT_SPEC;
	private static final ModConfigSpec SYNCED_SPEC;
	private static final ModConfigSpec LOCAL_SPEC;

	static final TFClientConfig CLIENT_CONFIG;
	static final TFSyncedConfig SYNCED_CONFIG;
	static final TFLocalConfig LOCAL_CONFIG;

	static {
		final Pair<TFLocalConfig, ModConfigSpec> specPairCommon = new ModConfigSpec.Builder().configure(TFLocalConfig::new);
		final Pair<TFSyncedConfig, ModConfigSpec> specPairServer = new ModConfigSpec.Builder().configure(TFSyncedConfig::new);
		final Pair<TFClientConfig, ModConfigSpec> specPairClient = new ModConfigSpec.Builder().configure(TFClientConfig::new);

		LOCAL_CONFIG = specPairCommon.getLeft();
		SYNCED_CONFIG = specPairServer.getLeft();
		CLIENT_CONFIG = specPairClient.getLeft();

		LOCAL_SPEC = specPairCommon.getRight();
		SYNCED_SPEC = specPairServer.getRight();
		CLIENT_SPEC = specPairClient.getRight();

		ModConfigEvents.loading(TFCommon.ID).register(ConfigSetup::loadConfigs);
		ModConfigEvents.reloading(TFCommon.ID).register(ConfigSetup::reloadConfigs);

		ConfigRegistry.INSTANCE.register(TFCommon.ID, ModConfig.Type.COMMON, LOCAL_SPEC);
		ConfigRegistry.INSTANCE.register(TFCommon.ID, ModConfig.Type.SERVER, SYNCED_SPEC);
		ConfigRegistry.INSTANCE.register(TFCommon.ID, ModConfig.Type.CLIENT, CLIENT_SPEC);
	}

	public static void loadConfigs(ModConfig config) {
		if (config.getSpec() == CLIENT_SPEC) {
			TFConfig.rebakeClientOptions(CLIENT_CONFIG);
		} else if (config.getSpec() == SYNCED_SPEC) {
			TFConfig.rebakeSyncedOptions(SYNCED_CONFIG);
		} else if (config.getSpec() == LOCAL_SPEC) {
			TFConfig.rebakeLocalOptions(LOCAL_CONFIG);
		}
	}

	public static void reloadConfigs(ModConfig config) {
		if (config.getSpec() == CLIENT_SPEC) {
			TFConfig.rebakeClientOptions(CLIENT_CONFIG);
		} else if (config.getSpec() == SYNCED_SPEC) {
			TFConfig.rebakeSyncedOptions(SYNCED_CONFIG);
		} else if (config.getSpec() == LOCAL_SPEC) {
			TFConfig.rebakeLocalOptions(LOCAL_CONFIG);
		}
	}
}
