package me.ahartmann.kaffeid.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class IntoxicationEffect extends MobEffect {
    public IntoxicationEffect() {
        super(MobEffectCategory.NEUTRAL, 0xD63384);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int interval = Math.max(12, 26 - (amplifier * 4));
        return duration % interval == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide) {
            return true;
        }

        // Хитка хода на землі
        if (entity.onGround()) {
            double sway = 0.09 * (amplifier + 1);
            double dx = (entity.getRandom().nextDouble() - 0.5) * sway;
            double dz = (entity.getRandom().nextDouble() - 0.5) * sway;
            double hop = (amplifier >= 1 && entity.getRandom().nextFloat() < 0.20F) ? 0.14 : 0.0;
            Vec3 current = entity.getDeltaMovement();
            entity.setDeltaMovement(current.x + dx, Math.max(current.y, hop), current.z + dz);
            entity.hurtMarked = true;
        }

        // Запаморочення та п'яний розфокус
        if (amplifier >= 0 && !entity.hasEffect(MobEffects.CONFUSION)) {
            entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 110, 0, false, false, false));
        }

        // П'яні витівки гравця: крутить слот або випадково упускає щось із руки
        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            if (amplifier >= 1 && player.getRandom().nextFloat() < 0.25F) {
                int nextSlot = player.getRandom().nextInt(9);
                player.getInventory().selected = nextSlot;
            }
            if (amplifier >= 1 && !player.getMainHandItem().isEmpty() && player.getRandom().nextFloat() < 0.12F) {
                player.drop(player.getMainHandItem().split(1), false);
            }
        }

        return true;
    }
}