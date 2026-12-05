package net.popotatipodevs.popotatipomod.mixin;

import java.util.Comparator;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.popotatipodevs.popotatipomod.entity.GenadiGorinShooterEntity;

@Mixin({Creeper.class, Ghast.class, Warden.class})
public abstract class GennadiGorinShooterAttacksMixin extends Mob {

    protected GennadiGorinShooterAttacksMixin(EntityType<? extends Mob> type, Level level) {
        super(type, level);
    }

    // 1. Для Гаста и Крипера: добавляем моба с высшим приоритетом (1), сохраняя старую цель на игрока (приоритет 2)
    @Inject(method = "registerGoals", at = @At("TAIL"), require = 0)
    private void addHighPriorityGenadiTarget(CallbackInfo ci) {
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, GenadiGorinShooterEntity.class, true));
    }

    // 2. Для Вардена: если рядом есть ваш моб — игнорируем игрока и всех остальных. Если моба нет — возвращаем обычное поведение
    @Inject(method = "canTargetEntity", at = @At("HEAD"), cancellable = true, require = 0)
    private void prioritizeGenadiOverOthers(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof Warden && !(entity instanceof GenadiGorinShooterEntity)) {
            boolean hasGenadiNearby = !this.level()
                .getEntitiesOfClass(GenadiGorinShooterEntity.class, this.getBoundingBox().inflate(32.0), Entity::isAlive)
                .isEmpty();

            if (hasGenadiNearby) {
                cir.setReturnValue(false);
            }
        }
    }

    // 3. Для Вардена: мгновенно выдаем максимальную ярость на вашего моба, если он есть рядом
    @Inject(method = "customServerAiStep", at = @At("TAIL"), require = 0)
    private void instantAggroOnGenadi(CallbackInfo ci) {
        if ((Object) this instanceof Warden warden && this.tickCount % 10 == 0) {
            List<GenadiGorinShooterEntity> targets = this.level()
                .getEntitiesOfClass(GenadiGorinShooterEntity.class, this.getBoundingBox().inflate(32.0), Entity::isAlive);

            GenadiGorinShooterEntity closest = targets.stream()
                .min(Comparator.comparingDouble(this::distanceToSqr))
                .orElse(null);

            if (closest != null) {
                // Если Варден до этого гнался за игроком — сбрасываем игрока, чтобы он сразу переключился на вашего моба
                if (this.getTarget() != null && !(this.getTarget() instanceof GenadiGorinShooterEntity)) {
                    this.setTarget(null);
                }
                warden.increaseAngerAt(closest, 150, true);
            }
        }
    }
}
