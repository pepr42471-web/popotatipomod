package net.popotatipodevs.popotatipomod.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class PopratipiumIngotItem extends Item {
	public PopratipiumIngotItem(Item.Properties properties) {
		super(properties.rarity(Rarity.RARE));
	}
}