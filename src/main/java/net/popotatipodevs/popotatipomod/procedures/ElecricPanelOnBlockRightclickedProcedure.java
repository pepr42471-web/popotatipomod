package net.popotatipodevs.popotatipomod.procedures;

import net.neoforged.fml.loading.FMLLoader;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import java.util.Comparator;

public class ElecricPanelOnBlockRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide()) {
			Player _player = _level.getNearestPlayer(x + 0.5, y + 0.5, z + 0.5, 6.0, false);
			if (_player != null) {
				BlockState _bs = _level.getBlockState(BlockPos.containing(x, y, z));
				if (_bs.getBlock().getStateDefinition().getProperty("broken") instanceof BooleanProperty _brokenProp) {
					ItemStack _handItem = _player.getMainHandItem();
					if (_handItem.is(BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath("popotatipomod", "wrench")))) {
						if (_bs.getValue(_brokenProp)) {
							_level.setBlock(BlockPos.containing(x, y, z), _bs.setValue(_brokenProp, false), 3);
							_level.playSound(null, BlockPos.containing(x + 0.5, y + 0.5, z + 0.5), SoundEvents.ANVIL_DESTROY, SoundSource.BLOCKS, 1.0F, 1.0F);
						}
					} else if (!FMLLoader.getCurrent().isProduction()) {
						_level.setBlock(BlockPos.containing(x, y, z), _bs.setValue(_brokenProp, true), 3);
						_level.playSound(null, BlockPos.containing(x + 0.5, y + 0.5, z + 0.5), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.fromNamespaceAndPath("popotatipomod", "panel.sparing")), SoundSource.BLOCKS, 1.0F, 1.0F);
					}
				}
			}
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(0 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.explode")), SoundSource.NEUTRAL, 0, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.explode")), SoundSource.NEUTRAL, 0, 1, false);
					}
				}
			}
		}
	}
}