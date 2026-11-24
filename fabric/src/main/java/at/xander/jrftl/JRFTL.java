package at.xander.jrftl;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.Identifier;

public class JRFTL implements ModInitializer {
    public static final String MODID = "jrftl";
    private static boolean hardMode;

    @Override
    public void onInitialize() {
        hardMode = Config.loadHardMode();
        ResourceConditions.register(HardModeCondition.TYPE);
        JrftlItems.initialize();
    }

    static boolean isHardMode() {
        return hardMode;
    }

    static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
