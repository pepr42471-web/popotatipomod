package net.popotatipodevs.popotatipomod.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import java.util.Comparator;

public class ThermonuclearTriggerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(200 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				{
					Entity _ent = entityiterator;
					if (_ent.level() instanceof ServerLevel _serverLevel) {
						_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.parse("popotatipomod:electric_shock")))), 838123218);
					}
				}
			}
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				entityiterator.igniteForSeconds(15);
			}
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6000 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				{
					Entity _ent = entityiterator;
					if (_ent.level() instanceof ServerLevel _serverLevel) {
						_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.parse("popotatipomod:secret_death")))), (float) 0.000001);
					}
				}
			}
		}
		double radius = 50;
		int r = (int) radius;
		// 1. Мгновенное удаление блоков в форме сферы без партиклов и анимации
		for (int sx = -r; sx <= r; sx++) {
			for (int sy = -r; sy <= r; sy++) {
				for (int sz = -r; sz <= r; sz++) {
					if (sx * sx + sy * sy + sz * sz <= radius * radius) {
						BlockPos pos = BlockPos.containing(x + sx, y + sy, z + sz);
						if (!world.getBlockState(pos).is(Blocks.BEDROCK) && !world.isEmptyBlock(pos)) {
							world.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
						}
					}
				}
			}
		}
		// 2. Спавн огня на поверхности внутри кратера (на границе сферы)
		for (int sx = -r; sx <= r; sx++) {
			for (int sy = -r; sy <= r; sy++) {
				for (int sz = -r; sz <= r; sz++) {
					double distSq = sx * sx + sy * sy + sz * sz;
					// Проверяем только тонкий внутренний край сферы (от r-1.5 до r)
					if (distSq <= radius * radius && distSq >= (radius - 1.5) * (radius - 1.5)) {
						BlockPos pos = BlockPos.containing(x + sx, y + sy, z + sz);
						// Ставим огонь с шансом 25%, если блок пуст, а снизу есть опора
						if (world.isEmptyBlock(pos) && !world.isEmptyBlock(pos.below()) && Math.random() < 0.25) {
							world.setBlock(pos, Blocks.FIRE.defaultBlockState(), 2);
						}
					}
				}
			}
		}
		// 3. Нанесение урона, поджог и отбрасывание сущностей (без партиклов взрыва)
		Vec3 center = new Vec3(x, y, z);
		AABB area = new AABB(center, center).inflate(radius);
		for (Entity target : world.getEntitiesOfClass(Entity.class, area)) {
			double dist = Math.sqrt(target.distanceToSqr(center));
			if (dist <= radius) {
				float damage = (float) ((1.0 - (dist / radius)) * 40.0);
				if (damage > 0 && world instanceof Level _lvl) {
					target.hurt(_lvl.damageSources().explosion(null, null), damage);
					target.igniteForSeconds(5); // Поджигает мобов/игроков на 5 секунд
				}
				Vec3 push = target.position().subtract(center).normalize().scale((1.0 - (dist / radius)) * 2.5);
				target.setDeltaMovement(target.getDeltaMovement().add(push));
			}
		}
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("popotatipomod:nuclear.explosion")), SoundSource.NEUTRAL, 100, (float) 0.5);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("popotatipomod:nuclear.explosion")), SoundSource.NEUTRAL, 100, (float) 0.5, false);
			}
		}
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = EntityTypes.LIGHTNING_BOLT.spawn(_level, BlockPos.containing(x, 300, z), EntitySpawnReason.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setDeltaMovement(0, 0, 0);
			}
		}
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
					"particle minecraft:campfire_cosy_smoke ~ ~12 ~ 1.5 10 1.5 0.01 400 force");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
					"particle minecraft:campfire_cosy_smoke ~ ~26 ~ 9 3 9 0.01 700 force");
		if (world instanceof ServerLevel _level)
			_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
					"particle minecraft:flame ~ ~25 ~ 6 2 6 0.02 350 force");
	}
}