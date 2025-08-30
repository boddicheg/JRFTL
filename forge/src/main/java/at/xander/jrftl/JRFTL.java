package at.xander.jrftl;

import at.xander.jrftl.handler.JRFTLItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("jrftl")
public class JRFTL {
	public static final String MODID = "jrftl";

	public static JRFTL instance;

	private final Config config = new Config();

	public final JRFTLItems items;

	public JRFTL(FMLJavaModLoadingContext ctx) {
		instance = this;
		ctx.registerConfig(Type.COMMON, config.conf);
		// Register Item Registries at the end
		items = new JRFTLItems(ctx);
	}

	public boolean isHardMode() {
		if (!config.isLoaded()) {
			System.out.println("Warning config not loaded");
		}
		return config.isHardMode();
	}

}
