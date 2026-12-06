package me.ahartmann.kaffeid.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class CardiacArrestEffect extends MobEffect {
    public CardiacArrestEffect() {
        super(MobEffectCategory.HARMFUL, 0x8B0000);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        // Аритмічний пульс: частіше б'є при вищому amplifier
        int interval = Math.max(8, 22 - (amplifier * 4));
        return duration % interval == 0;
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (entity.level().isClientSide) {
            return true;
        }

        // Важка задишка й слабкість у грудях
        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, Math.min(3, 1 + amplifier), false, false, false));
        entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, Math.min(2, amplifier), false, false, false));

        // Провали темряви при сильнішому спазмі
        if (amplifier >= 1 || entity.getRandom().nextFloat() < 0.45F) {
            entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 45, 0, false, false, false));
        }

        // Хвиля аритмії: не кожен пульс б'є по хп, але коли б'є — відчутно
        float spikeChance = Math.min(0.85F, 0.45F + amplifier * 0.15F);
        if (entity.getRandom().nextFloat() < spikeChance) {
            float damage = 1.0F + (amplifier * 1.25F) + (entity.getRandom().nextFloat() * 0.75F);
            entity.hurt(ModDamageTypes.cardiacArrest(entity), damage);

            // Легкий спазм/тремор тіла при ударі серця
            if (entity.onGround()) {
                double jitter = 0.04 * (amplifier + 1);
                Vec3 v = entity.getDeltaMovement();
                entity.setDeltaMovement(
                        v.x + (entity.getRandom().nextDouble() - 0.5) * jitter,
                        v.y,
                        v.z + (entity.getRandom().nextDouble() - 0.5) * jitter
                );
                entity.hurtMarked = true;
            }
        }

        return true;
    }
}