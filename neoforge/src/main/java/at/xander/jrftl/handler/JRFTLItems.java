package at.xander.jrftl.handler;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

import at.xander.jrftl.ConditionHardMode;
import at.xander.jrftl.JRFTL;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;


public class JRFTLItems {
	//Registries
	private final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, JRFTL.MODID);
	private final DeferredRegister<MapCodec<? extends ICondition>> CONDITION_SERIALIZERS = DeferredRegister.create(NeoForgeRegistries.CONDITION_SERIALIZERS, JRFTL.MODID);
	
	// Items
	public final DeferredHolder<Item, Item> PreparedFlesh = ITEMS.register("prepared_flesh", () -> new Item(new Item.Properties()));
	
	// Conditions
	public final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<ConditionHardMode>> HardMode = CONDITION_SERIALIZERS.register("hard_mode", () -> ConditionHardMode.CODEC);
	
	// Init Function

	public JRFTLItems(IEventBus bus) {
		ITEMS.register(bus);
		CONDITION_SERIALIZERS.register(bus);
		bus.addListener(this::handleCreativeModeTabPopulation);
//		bus.addListener(this::handleAdditionalModels);
	}
	
//	private void handleAdditionalModels(ModelEvent.RegisterAdditional event) {
//		event.register(ModelResourceLocation.(JRFTL.MODID, "prepared_flesh"));
//	}
	
	private void handleCreativeModeTabPopulation(BuildCreativeModeTabContentsEvent event) {
		if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			if (JRFTL.instance.isHardMode()) {
				event.accept(PreparedFlesh.get());
			}
		}
	}
}
