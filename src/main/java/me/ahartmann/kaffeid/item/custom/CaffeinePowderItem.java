package me.ahartmann.kaffeid.item.custom;

import me.ahartmann.kaffeid.component.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

import java.util.List;

public class CaffeinePowderItem extends Item {
    private final int defaultCaffeineMg;

    public CaffeinePowderItem(Properties properties, int defaultCaffeineMg) {
        super(properties);
        this.defaultCaffeineMg = defaultCaffeineMg;
    }

    public int getCaffeineMg(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.CAFFEINE_MG.get(), defaultCaffeineMg);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 24; // трохи швидше за стандартну їжу (32 тіки)
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.EAT;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        ItemStack result = super.finishUsingItem(stack, level, livingEntity);

        if (!level.isClientSide && livingEntity instanceof Player player) {
            int mg = getCaffeineMg(stack);

            // Базовий кофеїновий ефект
            int durationTicks = Math.max(200, mg * 2);
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, durationTicks, 0, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, durationTicks, 0, false, true));

            // Якщо вже є швидкість вищого рівня або побічка — додаємо легкий "передоз"
            MobEffectInstance existingSpeed = player.getEffect(MobEffects.MOVEMENT_SPEED);
            if (existingSpeed != null && existingSpeed.getAmplifier() >= 1) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 0, false, true));
            } else if (player.hasEffect(MobEffects.MOVEMENT_SPEED)) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, durationTicks, 1, false, true));
            }
        }

        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        int mg = getCaffeineMg(stack);
        tooltipComponents.add(
                Component.literal("Coffeine: " + mg + " mg").withStyle(ChatFormatting.GRAY)
        );
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}