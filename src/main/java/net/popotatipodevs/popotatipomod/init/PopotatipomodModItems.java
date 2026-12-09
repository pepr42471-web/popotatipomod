/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.item.*;
import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

public class PopotatipomodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(PopotatipomodMod.MODID);
	public static final DeferredItem<Item> POPOTATIPO_SPAWN_EGG;
	public static final DeferredItem<Item> HAMMER;
	public static final DeferredItem<Item> GENADI_GORIN_SPAWN_EGG;
	public static final DeferredItem<Item> EMPTY_CAN;
	public static final DeferredItem<Item> STEW;
	public static final DeferredItem<Item> GENADI_GORIN_SHOOTER_SPAWN_EGG;
	public static final DeferredItem<Item> CYANIDE;
	public static final DeferredItem<Item> EATABLE_HAMMER;
	public static final DeferredItem<Item> TROWABLE_HAMER;
	public static final DeferredItem<Item> ELECRIC_PANEL;
	public static final DeferredItem<Item> WRENCH;
	public static final DeferredItem<Item> THROWABLE_WRENCH;
	public static final DeferredItem<Item> POPRATIPIUM_INGOT;
	public static final DeferredItem<Item> POPRATIPIUM_BLOCK;
	public static final DeferredItem<Item> POPRATIPIUM_RUDA;
	public static final DeferredItem<Item> ANTIMATTER;
	public static final DeferredItem<Item> ANTIMATTER_BLOCK;
	public static final DeferredItem<Item> NUKE;
	public static final DeferredItem<Item> TSAR_BOMBA;
	public static final DeferredItem<Item> COPPER_BALL;
	public static final DeferredItem<Item> MISUWAWA_SPAWN_EGG;
	public static final DeferredItem<Item> POPRATIPIUM_NUGGET;
	public static final DeferredItem<Item> MINI_NUKE;
	public static final DeferredItem<Item> IGNATI_LAPKIN_SPAWN_EGG;
	public static final DeferredItem<Item> SON_OF_POPOTATIPO_SPAWN_EGG;
	public static final DeferredItem<Item> TOM_PEARL_SPAWN_EGG;
	static {
		POPOTATIPO_SPAWN_EGG = register("popotatipo_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.POPOTATIPO.get())));
		HAMMER = register("hammer", HammerItem::new);
		GENADI_GORIN_SPAWN_EGG = register("genadi_gorin_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.GENADI_GORIN.get())));
		EMPTY_CAN = register("empty_can", EmptyCanItem::new);
		STEW = register("stew", StewItem::new);
		GENADI_GORIN_SHOOTER_SPAWN_EGG = register("genadi_gorin_shooter_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.GENADI_GORIN_SHOOTER.get())));
		CYANIDE = register("cyanide", CyanideItem::new);
		EATABLE_HAMMER = register("eatable_hammer", EatableHammerItem::new);
		TROWABLE_HAMER = register("trowable_hamer", TrowableHamerItem::new);
		ELECRIC_PANEL = block(PopotatipomodModBlocks.ELECRIC_PANEL);
		WRENCH = register("wrench", WrenchItem::new);
		THROWABLE_WRENCH = register("throwable_wrench", ThrowableWrenchItem::new);
		POPRATIPIUM_INGOT = register("popratipium_ingot", PopratipiumIngotItem::new);
		POPRATIPIUM_BLOCK = block(PopotatipomodModBlocks.POPRATIPIUM_BLOCK, new Item.Properties().rarity(Rarity.RARE));
		POPRATIPIUM_RUDA = block(PopotatipomodModBlocks.POPRATIPIUM_RUDA);
		ANTIMATTER = register("antimatter", AntimatterItem::new);
		ANTIMATTER_BLOCK = block(PopotatipomodModBlocks.ANTIMATTER_BLOCK, new Item.Properties().rarity(Rarity.EPIC));
		NUKE = register("nuke", NukeItem::new);
		TSAR_BOMBA = register("tsar_bomba", TsarBombaItem::new);
		COPPER_BALL = register("copper_ball", CopperBallItem::new);
		MISUWAWA_SPAWN_EGG = register("misuwawa_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.MISUWAWA.get())));
		POPRATIPIUM_NUGGET = register("popratipium_nugget", PopratipiumNuggetItem::new);
		MINI_NUKE = register("mini_nuke", MiniNukeItem::new);
		IGNATI_LAPKIN_SPAWN_EGG = register("ignati_lapkin_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.IGNATI_LAPKIN.get())));
		SON_OF_POPOTATIPO_SPAWN_EGG = register("son_of_popotatipo_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.SON_OF_POPOTATIPO.get())));
		TOM_PEARL_SPAWN_EGG = register("tom_pearl_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(PopotatipomodModEntities.TOM_PEARL.get())));
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}