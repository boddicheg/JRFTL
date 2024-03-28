package at.xander.jrftl;

import at.xander.jrftl.handler.JRFTLItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod("jrftl")
public class JRFTL {
	public static final String MODID = "jrftl";

	public static JRFTL instance;

	private final Config config = new Config();

	public final JRFTLItems items;

	public JRFTL(IEventBus modEventBus) {
		modEventBus.addListener(this::clientInit);
		instance = this;
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, config.conf);
		// Register Item Registries at the end
		items = new JRFTLItems(modEventBus);
	}

	private void clientInit(FMLClientSetupEvent e) {

	}

	public boolean isHardMode() {
		if (!config.isLoaded()) {
			System.out.println("Warning config not loaded");
		}
		return config.isHardMode();
	}

}
