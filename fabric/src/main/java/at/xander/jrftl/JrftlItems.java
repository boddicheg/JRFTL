package at.xander.jrftl;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

final class JrftlItems {
    static final ResourceKey<Item> PREPARED_FLESH_KEY =
        ResourceKey.create(Registries.ITEM, JRFTL.id("prepared_flesh"));

    static void initialize() {
        Registry.register(
            BuiltInRegistries.ITEM, PREPARED_FLESH_KEY, new Item(new Item.Properties().setId(PREPARED_FLESH_KEY))
        );
    }
}
