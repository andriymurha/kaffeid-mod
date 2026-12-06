package me.ahartmann.kaffeid.effect;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class VigorEffect extends MobEffect {
    public VigorEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x38D9A9);
        this.addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                ResourceLocation.fromNamespaceAndPath(KaffeidMod.MODID, "vigor_speed"),
                0.15,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ATTACK_SPEED,
                ResourceLocation.fromNamespaceAndPath(KaffeidMod.MODID, "vigor_attack_speed"),
                0.20,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
    }
}