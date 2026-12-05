/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.block.PopratipiumRudaBlock;
import net.popotatipodevs.popotatipomod.block.PopratipiumBlockBlock;
import net.popotatipodevs.popotatipomod.block.ElecricPanelBlock;
import net.popotatipodevs.popotatipomod.block.AntimatterBlockBlock;
import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public class PopotatipomodModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(PopotatipomodMod.MODID);
	public static final DeferredBlock<Block> ELECRIC_PANEL;
	public static final DeferredBlock<Block> POPRATIPIUM_BLOCK;
	public static final DeferredBlock<Block> POPRATIPIUM_RUDA;
	public static final DeferredBlock<Block> ANTIMATTER_BLOCK;
	static {
		ELECRIC_PANEL = register("elecric_panel", ElecricPanelBlock::new);
		POPRATIPIUM_BLOCK = register("popratipium_block", PopratipiumBlockBlock::new);
		POPRATIPIUM_RUDA = register("popratipium_ruda", PopratipiumRudaBlock::new);
		ANTIMATTER_BLOCK = register("antimatter_block", AntimatterBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}