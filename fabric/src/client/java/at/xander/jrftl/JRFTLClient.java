package at.xander.jrftl;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.crafting.RecipePropertySet;

public class JRFTLClient implements ClientModInitializer {
    private static final ResourceKey<CreativeModeTab> INGREDIENTS =
        ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("ingredients"));

    @Override
    public void onInitializeClient() {
        CreativeModeTabEvents.modifyOutputEvent(INGREDIENTS).register(output -> {
            var level = Minecraft.getInstance().level;
            if (level == null) {
                return;
            }

            var preparedFlesh = output.getContext().holders().lookupOrThrow(Registries.ITEM)
                .getOrThrow(JrftlItems.PREPARED_FLESH_KEY).value().getDefaultInstance();
            // The cooking inputs reflect the server's recipes even when the client uses the default config.
            var recipes = level.recipeAccess();
            if (recipes.propertySet(RecipePropertySet.FURNACE_INPUT).test(preparedFlesh)
                || recipes.propertySet(RecipePropertySet.SMOKER_INPUT).test(preparedFlesh)) {
                output.accept(preparedFlesh);
            }
        });
    }
}
