/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

@EventBusSubscriber
public class PopotatipomodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, PopotatipomodMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> POPOTATIPOMOD = REGISTRY.register("popotatipomod",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.popotatipomod.popotatipomod")).icon(() -> new ItemStack(PopotatipomodModItems.POPOTATIPO_SPAWN_EGG.get())).displayItems((parameters, tabData) -> {
				tabData.accept(PopotatipomodModItems.POPOTATIPO_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.GENADI_GORIN_SHOOTER_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.GENADI_GORIN_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.MISUWAWA_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.IGNATI_LAPKIN_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.SON_OF_POPOTATIPO_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.TOM_PEARL_SPAWN_EGG.get());
				tabData.accept(PopotatipomodModItems.EMPTY_CAN.get());
				tabData.accept(PopotatipomodModItems.STEW.get());
				tabData.accept(PopotatipomodModItems.CYANIDE.get());
				tabData.accept(PopotatipomodModItems.HAMMER.get());
				tabData.accept(PopotatipomodModItems.EATABLE_HAMMER.get());
				tabData.accept(PopotatipomodModItems.TROWABLE_HAMER.get());
				tabData.accept(PopotatipomodModItems.WRENCH.get());
				tabData.accept(PopotatipomodModItems.THROWABLE_WRENCH.get());
				tabData.accept(PopotatipomodModItems.ANTIMATTER.get());
				tabData.accept(PopotatipomodModItems.MINI_NUKE.get());
				tabData.accept(PopotatipomodModItems.NUKE.get());
				tabData.accept(PopotatipomodModItems.TSAR_BOMBA.get());
				tabData.accept(PopotatipomodModBlocks.ELECRIC_PANEL.get().asItem());
			}).build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(PopotatipomodModItems.POPRATIPIUM_INGOT.get());
			tabData.accept(PopotatipomodModItems.POPRATIPIUM_NUGGET.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(PopotatipomodModBlocks.POPRATIPIUM_BLOCK.get().asItem());
			tabData.accept(PopotatipomodModBlocks.ANTIMATTER_BLOCK.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(PopotatipomodModBlocks.POPRATIPIUM_RUDA.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(PopotatipomodModItems.COPPER_BALL.get());
		}
	}
}