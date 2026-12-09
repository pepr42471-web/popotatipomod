package net.popotatipodevs.popotatipomod.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.List;

public class ElecricPanelOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		BlockPos _pos = BlockPos.containing(x, y, z);
		BlockState _bs = world.getBlockState(_pos);
		if (world instanceof ServerLevel _level) {
			// Определяем точку перед лицевой стороной щитка (если есть поворот) или над ним
			Direction _facing = Direction.UP;
			for (Property<?> _prop : _bs.getProperties()) {
				if (_prop instanceof EnumProperty<?> _enumProp && _bs.getValue(_enumProp) instanceof Direction _dir) {
					_facing = _dir;
					break;
				}
			}
			BlockPos _lightPos = _pos.relative(_facing);
			if (!_level.getBlockState(_lightPos).isAir() && !_level.getBlockState(_lightPos).is(Blocks.LIGHT)) {
				_lightPos = _pos.above();
			}
			if (_bs.getBlock().getStateDefinition().getProperty("broken") instanceof BooleanProperty _brokenProp && _bs.getValue(_brokenProp)) {
				// Звук искрения
				_level.playSound(null, BlockPos.containing(x + 0.5, y + 0.5, z + 0.5), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.fromNamespaceAndPath("popotatipomod", "panel.sparing")), SoundSource.BLOCKS, 1.0F, 1.0F);
				// Вспышка (FLASH) и кратковременный свет (мигает каждые 0.5 сек)
				if (_level.getBlockState(_lightPos).isAir()) {
					_level.setBlock(_lightPos, Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, 15), 3);
					_level.sendParticles(ColorParticleOption.create(ParticleTypes.FLASH, 0xFFCCEEFF), _lightPos.getX() + 0.5, _lightPos.getY() + 0.5, _lightPos.getZ() + 0.5, 1, 0.1, 0.1, 0.1, 0.0);
				} else if (_level.getBlockState(_lightPos).is(Blocks.LIGHT)) {
					_level.setBlock(_lightPos, Blocks.AIR.defaultBlockState(), 3);
				}
				// Урон током и поджигание игроков в радиусе 2 блоков
				Vec3 _center = new Vec3(x + 0.5, y + 0.5, z + 0.5);
				List<Player> _entfound = _level.getEntitiesOfClass(Player.class, new AABB(_center, _center).inflate(2.0), e -> true);
				for (Player _entity : _entfound) {
					_entity.igniteForSeconds(5.0F);
					_entity.hurtServer(_level, new DamageSource(_level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath("popotatipomod", "electric_shock")))),
							20.0F);
				}
			} else if (_level.getBlockState(_lightPos).is(Blocks.LIGHT)) {
				// Убираем свет, если щиток починили
				_level.setBlock(_lightPos, Blocks.AIR.defaultBlockState(), 3);
			}
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.explode")), SoundSource.NEUTRAL, 0, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.explode")), SoundSource.NEUTRAL, 0, 1, false);
			}
		}
	}
}