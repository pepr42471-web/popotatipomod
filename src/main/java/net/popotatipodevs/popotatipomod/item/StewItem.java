package net.popotatipodevs.popotatipomod.item;

import net.popotatipodevs.popotatipomod.init.PopotatipomodModItems;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class StewItem extends Item {
	public StewItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(17).saturationModifier(0.3f).alwaysEdible().build()));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(PopotatipomodModItems.STEW.get(), (builder, _, _) -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(PopotatipomodModItems.EMPTY_CAN.get()))));
	}
}