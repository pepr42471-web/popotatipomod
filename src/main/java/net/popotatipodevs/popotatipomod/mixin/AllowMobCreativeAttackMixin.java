package net.popotatipodevs.popotatipomod.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class AllowMobCreativeAttackMixin {

    // Разрешает мобам считать игрока в креативе врагом при поиске цели
    @Inject(method = "canBeSeenAsEnemy", at = @At("HEAD"), cancellable = true)
    private void allowMobsToSeeCreativePlayer(CallbackInfoReturnable<Boolean> cir) {
        Player self = (Player) (Object) this;
        if (!self.isSpectator()) {
            cir.setReturnValue(true);
        }
    }

    // Скрывает статус креатива, когда ИИ моба проверяет, можно ли напасть на игрока
    @Inject(method = "isCreative", at = @At("HEAD"), cancellable = true)
    private void pretendNotCreativeForMobs(CallbackInfoReturnable<Boolean> cir) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (int i = 2; i < Math.min(stack.length, 9); i++) {
            String className = stack[i].getClassName();
            if (className.contains(".entity.ai.") || className.contains(".entity.monster.") || className.contains("TargetingConditions")) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}
