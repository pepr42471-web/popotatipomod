/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.popotatipodevs.popotatipomod.init;

import net.popotatipodevs.popotatipomod.entity.*;
import net.popotatipodevs.popotatipomod.PopotatipomodMod;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

@EventBusSubscriber
public class PopotatipomodModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, PopotatipomodMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<PopotatipoEntity>> POPOTATIPO = register("popotatipo",
			EntityType.Builder.<PopotatipoEntity>of(PopotatipoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<GenadiGorinEntity>> GENADI_GORIN = register("genadi_gorin",
			EntityType.Builder.<GenadiGorinEntity>of(GenadiGorinEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlyingHammerEntity>> FLYING_HAMMER = register("flying_hammer",
			EntityType.Builder.<FlyingHammerEntity>of(FlyingHammerEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<GenadiGorinShooterEntity>> GENADI_GORIN_SHOOTER = register("genadi_gorin_shooter",
			EntityType.Builder.<GenadiGorinShooterEntity>of(GenadiGorinShooterEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlyingWrenchEntity>> FLYING_WRENCH = register("flying_wrench",
			EntityType.Builder.<FlyingWrenchEntity>of(FlyingWrenchEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlyingNukeEntity>> FLYING_NUKE = register("flying_nuke",
			EntityType.Builder.<FlyingNukeEntity>of(FlyingNukeEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FallingTsarBombaEntity>> FALLING_TSAR_BOMBA = register("falling_tsar_bomba",
			EntityType.Builder.<FallingTsarBombaEntity>of(FallingTsarBombaEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlyingCopperBallEntity>> FLYING_COPPER_BALL = register("flying_copper_ball",
			EntityType.Builder.<FlyingCopperBallEntity>of(FlyingCopperBallEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<MisuwawaEntity>> MISUWAWA = register("misuwawa",
			EntityType.Builder.<MisuwawaEntity>of(MisuwawaEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f)

					.sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<FlyingMiniNukeEntity>> FLYING_MINI_NUKE = register("flying_mini_nuke",
			EntityType.Builder.<FlyingMiniNukeEntity>of(FlyingMiniNukeEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<IgnatiLapkinEntity>> IGNATI_LAPKIN = register("ignati_lapkin",
			EntityType.Builder.<IgnatiLapkinEntity>of(IgnatiLapkinEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<SonOfPopotatipoEntity>> SON_OF_POPOTATIPO = register("son_of_popotatipo",
			EntityType.Builder.<SonOfPopotatipoEntity>of(SonOfPopotatipoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f).notInPeaceful().sized(0.6f, 1.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<TomPearlEntity>> TOM_PEARL = register("tom_pearl",
			EntityType.Builder.<TomPearlEntity>of(TomPearlEntity::new, MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.ridingOffset(-0.6f)

					.sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(PopotatipomodMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		PopotatipoEntity.init(event);
		GenadiGorinEntity.init(event);
		GenadiGorinShooterEntity.init(event);
		MisuwawaEntity.init(event);
		IgnatiLapkinEntity.init(event);
		SonOfPopotatipoEntity.init(event);
		TomPearlEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(POPOTATIPO.get(), PopotatipoEntity.createAttributes().build());
		event.put(GENADI_GORIN.get(), GenadiGorinEntity.createAttributes().build());
		event.put(GENADI_GORIN_SHOOTER.get(), GenadiGorinShooterEntity.createAttributes().build());
		event.put(MISUWAWA.get(), MisuwawaEntity.createAttributes().build());
		event.put(IGNATI_LAPKIN.get(), IgnatiLapkinEntity.createAttributes().build());
		event.put(SON_OF_POPOTATIPO.get(), SonOfPopotatipoEntity.createAttributes().build());
		event.put(TOM_PEARL.get(), TomPearlEntity.createAttributes().build());
	}
}