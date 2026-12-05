package net.popotatipodevs.popotatipomod.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class MortalCreativeMixin {

    @Shadow
    public abstract Abilities getAbilities();

    @Unique
    private int popotatipomod$savedFireTicks = 0;

    // 1. В начале tick(): выключаем неуязвимость и запоминаем текущее время горения
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTickHead(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (player.isCreative() && !player.isSpectator()) {
            Abilities abilities = this.getAbilities();
            if (abilities.invulnerable) {
                abilities.invulnerable = false;
            }
            this.popotatipomod$savedFireTicks = player.getRemainingFireTicks();
        }
    }

    // 2. В конце tick(): возвращаем нормальное затухание огня, если игра сбросила его из-за креатива
    @Inject(method = "tick", at = @At("TAIL"))
    private void onTickTail(CallbackInfo ci) {
        Player player = (Player) (Object) this;
        if (player.isCreative() && !player.isSpectator()) {
            if (this.popotatipomod$savedFireTicks > 1 && !player.isInWaterOrRain()) {
                if (player.getRemainingFireTicks() < this.popotatipomod$savedFireTicks - 1) {
                    player.setRemainingFireTicks(this.popotatipomod$savedFireTicks - 1);
                }
            }
        }
    }

    // 3. Разрешаем любой урон на уровне проверки неуязвимости
    @Inject(method = "isInvulnerableTo", at = @At("HEAD"), cancellable = true)
    private void makeCreativeVulnerable(ServerLevel level, DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) (Object) this;
        if (player.isCreative() && !player.isSpectator()) {
            cir.setReturnValue(false);
        }
    }

    // 4. Разрешаем мобам атаковать игрока в творческом режиме
    @Inject(method = "canBeSeenAsEnemy", at = @At("HEAD"), cancellable = true)
    private void allowMobsToTargetCreative(CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player) (Object) this;
        if (player.isCreative() && !player.isSpectator()) {
            cir.setReturnValue(true);
        }
    }
}
