package at.xander.jrftl;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.mixin.itemgroup.ItemGroupsMixin;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class JrftlItems {
//	public static Item register(Item item, String id) {
//		return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(JRFTL.MODID, id), item);
//	}
//	
//	public static final Item PreparedFlesh = register(new Item(new Item.Properties()), "prepared_flesh");
	

	public static void initialize() {
//		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register((itemGroup) -> itemGroup.addAfter(JrftlItems.PreparedFlesh, new ItemStack(JrftlItems.PreparedFlesh)));
	}
}
