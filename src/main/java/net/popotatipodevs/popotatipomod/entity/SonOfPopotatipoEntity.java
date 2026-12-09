package net.popotatipodevs.popotatipomod.entity;

import net.popotatipodevs.popotatipomod.init.PopotatipomodModItems;
import net.popotatipodevs.popotatipomod.init.PopotatipomodModEntities;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.*;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.Difficulty;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

public class SonOfPopotatipoEntity extends Monster {
	public SonOfPopotatipoEntity(EntityType<SonOfPopotatipoEntity> type, Level world) {
		super(type, world);
		xpReward = 10;
		setNoAi(false);
		this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(PopotatipomodModItems.WRENCH.get()));
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, false) {
			@Override
			protected boolean canPerformAttack(LivingEntity entity) {
				return this.isTimeToAttack() && this.mob.distanceToSqr(entity) < (this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth()) && this.mob.getSensing().hasLineOfSight(entity);
			}
		});
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, false, false));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal(this, MisuwawaEntity.class, false, false));
		this.goalSelector.addGoal(4, new RandomStrollGoal(this, 1));
		this.targetSelector.addGoal(5, new HurtByTargetGoal(this));
		this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
		this.goalSelector.addGoal(7, new FloatGoal(this));// 1. Следовать за popotatipomod:popotatipo
		this.goalSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.Goal() {
			private net.minecraft.world.entity.LivingEntity friend;

			private boolean isFriend(net.minecraft.world.entity.Entity e) {
				var key = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
				return key != null && "popotatipomod:popotatipo".equals(key.toString());
			}

			@Override
			public boolean canUse() {
				var list = SonOfPopotatipoEntity.this.level().getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, SonOfPopotatipoEntity.this.getBoundingBox().inflate(16.0D), this::isFriend);
				if (!list.isEmpty()) {
					this.friend = list.get(0);
					return SonOfPopotatipoEntity.this.distanceToSqr(this.friend) > 9.0D;
				}
				return false;
			}

			@Override
			public boolean canContinueToUse() {
				return this.friend != null && this.friend.isAlive() && SonOfPopotatipoEntity.this.distanceToSqr(this.friend) > 4.0D;
			}

			@Override
			public void tick() {
				if (this.friend != null) {
					SonOfPopotatipoEntity.this.getLookControl().setLookAt(this.friend, 10.0F, SonOfPopotatipoEntity.this.getMaxHeadXRot());
					SonOfPopotatipoEntity.this.getNavigation().moveTo(this.friend, 1.1D);
				}
			}
		});
		// 2. Защищать popotatipomod:popotatipo
		this.targetSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.target.TargetGoal(this, false) {
			private net.minecraft.world.entity.LivingEntity attacker;

			private boolean isFriend(net.minecraft.world.entity.Entity e) {
				var key = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType());
				return key != null && "popotatipomod:popotatipo".equals(key.toString());
			}

			@Override
			public boolean canUse() {
				var friends = this.mob.level().getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, this.mob.getBoundingBox().inflate(16.0D), this::isFriend);
				for (var f : friends) {
					net.minecraft.world.entity.LivingEntity hurtBy = f.getLastHurtByMob();
					if (hurtBy != null && hurtBy.isAlive() && hurtBy != this.mob && !isFriend(hurtBy)) {
						this.attacker = hurtBy;
						return true;
					}
				}
				return false;
			}

			@Override
			public void start() {
				this.mob.setTarget(this.attacker);
				super.start();
			}
		});
		// 3. Не бить popotatipomod:popotatipo в ответ на случайный удар
		this.targetSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal(this) {
			@Override
			public boolean canUse() {
				net.minecraft.world.entity.LivingEntity attacker = this.mob.getLastHurtByMob();
				if (attacker != null) {
					var key = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(attacker.getType());
					if (key != null && "popotatipomod:popotatipo".equals(key.toString())) {
						return false;
					}
				}
				return super.canUse();
			}
		});
	}

	@Override
	public Vec3 getPassengerRidingPosition(Entity entity) {
		return super.getPassengerRidingPosition(entity).add(0, -0.35F, 0);
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.death"));
	}

	@Override
	public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
		return this.level().dimension() == Level.OVERWORLD ? super.checkSpawnRules(level, reason) : true;
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
		event.register(PopotatipomodModEntities.SON_OF_POPOTATIPO.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> world.getDifficulty() != Difficulty.PEACEFUL
				&& (EntitySpawnReason.ignoresLightRequirements(reason) || Monster.isDarkEnoughToSpawn(world, pos, random)) && Mob.checkMobSpawnRules(entityType, world, reason, pos, random), RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		builder = builder.add(Attributes.MAX_HEALTH, 26);
		builder = builder.add(Attributes.ARMOR, 0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 3);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.STEP_HEIGHT, 0.6);
		return builder;
	}
}