package com.project_mde;

import java.util.function.Function;

import com.project_mde.items.SuspiciousSubstance;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems 
{
    public static final Item SUSPICIOUS_SUBSTANCE = register(
		"suspicious_substance", 
		SuspiciousSubstance::new, 
		new SuspiciousSubstance.Properties());

	public static void initialize() 
	{ 
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
			.register((itemGroup) -> itemGroup.accept(ModItems.SUSPICIOUS_SUBSTANCE));

		CompostingChanceRegistry.INSTANCE.add(ModItems.SUSPICIOUS_SUBSTANCE, 0.3f);
		
		FuelRegistryEvents.BUILD.register((builder, context) -> 
		{
			builder.add(ModItems.SUSPICIOUS_SUBSTANCE, 30 * 20); // 20 ticks = 1 second.
		});
	}
    public static Item register(String name, Function<Item.Properties, Item> itemFactory, Item.Properties settings) 
    {
		// Create the item key.
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, 
            ResourceLocation.fromNamespaceAndPath(ProjectMDE.MOD_ID, name));

		// Create the item instance.
		Item item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}
}
