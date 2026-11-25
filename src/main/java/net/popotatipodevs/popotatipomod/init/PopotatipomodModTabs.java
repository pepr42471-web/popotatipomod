/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

public class PopotatipomodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PopotatipomodMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> POPOTATIPOMOD = REGISTRY.register("popotatipomod",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.popotatipomod.popotatipomod")).icon(() -> new ItemStack(PopotatipomodModItems.POPOTATIPO_SPAWN_EGG.get())).displayItems((parameters, tabData) -> {
				tabData.accept(PopotatipomodModItems.POPOTATIPO_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.GENADI_GORIN_SHOOTER_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.GENADI_GORIN_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.EMPTY_CAN.get());
				tabData.accept(PopotatipomodModItems.STEW.get());
				tabData.accept(PopotatipomodModItems.HAMMER.get());
			}).build());
}