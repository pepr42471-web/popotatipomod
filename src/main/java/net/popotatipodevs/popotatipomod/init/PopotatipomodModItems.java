package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.item.StewItem;
import net.popotatipodevs.popotatipomod.item.HammerItem;
import net.popotatipodevs.popotatipomod.item.EmptyCanItem;
import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class PopotatipomodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(PopotatipomodMod.MODID);
	public static final DeferredItem<Item> POPOTATIPO_SPAWN_EGG;
	public static final DeferredItem<Item> HAMMER;
	public static final DeferredItem<Item> GENADI_GORIN_SPAWN_EGG;
	public static final DeferredItem<Item> EMPTY_CAN;
	public static final DeferredItem<Item> STEW;
	public static final DeferredItem<Item> GENADI_GORIN_SHOOTER_SPAWN_EGG;
	static {
		POPOTATIPO_SPAWN_EGG = register("popotatipo_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.POPOTATIPO.get())));
		HAMMER = register("hammer", HammerItem::new);
		GENADI_GORIN_SPAWN_EGG = register("genadi_gorin_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.GENADI_GORIN.get())));
		EMPTY_CAN = register("empty_can", EmptyCanItem::new);
		STEW = register("stew", StewItem::new);
		GENADI_GORIN_SHOOTER_SPAWN_EGG = register("genadi_gorin_shooter_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.GENADI_GORIN_SHOOTER.get())));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}