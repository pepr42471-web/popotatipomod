package net.popotatipodevs.popotatipomod.item;

import net.popotatipodevs.popotatipomod.procedures.WrenchLivingEntityIsHitWithToolProcedure;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class WrenchItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 250, 4f, 0, 2, TagKey.create(Registries.ITEM, Identifier.parse("popotatipomod:wrench_repair_items")));

	public WrenchItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 3f, -2.5f));
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		WrenchLivingEntityIsHitWithToolProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}
}