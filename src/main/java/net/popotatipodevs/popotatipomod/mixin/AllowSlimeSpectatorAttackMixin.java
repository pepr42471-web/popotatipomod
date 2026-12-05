package net.popotatipodevs.popotatipomod.mixin;

import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.cubemob.AbstractCubeMob;
import net.minecraft.world.entity.monster.cubemob.MagmaCube;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractCubeMob.class)
public abstract class AllowSlimeSpectatorAttackMixin extends Mob {

    @Shadow
    public abstract int getSize();

    protected AllowSlimeSpectatorAttackMixin(EntityType<? extends Mob> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void damageNearbySpectators(CallbackInfo ci) {
        boolean canDealDamage = ((Object) this instanceof MagmaCube) ? this.getSize() >= 1 : this.getSize() > 1;
        if (this.level() instanceof ServerLevel serverLevel && this.isAlive() && canDealDamage) {
            List<Player> players = serverLevel.getEntitiesOfClass(
                    Player.class,
                    this.getBoundingBox().inflate(0.15),
                    player -> player.isAlive() && player.isSpectator()
            );

            for (Player spectator : players) {
                EntityAccessorMixin accessor = (EntityAccessorMixin) spectator;
                if (accessor.getInvulnerableTime() <= 10) {
                    float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
                    if (damage > 0) {
                        spectator.setHealth(spectator.getHealth() - damage);
                        accessor.setInvulnerableTime(20);

                        if ((Object) this instanceof MagmaCube) {
                            this.playSound(SoundEvents.MAGMA_CUBE_SQUISH, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                        } else {
                            this.playSound(SoundEvents.SLIME_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                        }

                        if (spectator.getHealth() <= 0.0F) {
                            spectator.die(this.damageSources().mobAttack(this));
                        }
                    }
                }
            }
        }
    }
}
