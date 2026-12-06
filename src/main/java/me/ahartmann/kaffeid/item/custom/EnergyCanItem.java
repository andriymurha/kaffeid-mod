package me.ahartmann.kaffeid.item.custom;

import me.ahartmann.kaffeid.component.ModDataComponents;
import me.ahartmann.kaffeid.registry.ModItems;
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

public class EnergyCanItem extends Item {
    private final int defaultCaffeineMg;
    private final int defaultTempC;
    private final int speedAmplifier;
    private final int hasteAmplifier;
    private final int durationTicks;
    private final boolean returnEmptyCan;

    public EnergyCanItem(
            Properties properties,
            int defaultCaffeineMg,
            int defaultTempC,
            int speedAmplifier,
            int hasteAmplifier,
            int durationTicks,
            boolean returnEmptyCan
    ) {
        super(properties);
        this.defaultCaffeineMg = defaultCaffeineMg;
        this.defaultTempC = defaultTempC;
        this.speedAmplifier = speedAmplifier;
        this.hasteAmplifier = hasteAmplifier;
        this.durationTicks = durationTicks;
        this.returnEmptyCan = returnEmptyCan;
    }

    public int getCaffeineMg(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.CAFFEINE_MG.get(), defaultCaffeineMg);
    }

    public int getTemperatureC(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.TEMPERATURE_C.get(), defaultTempC);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        int mg = getCaffeineMg(stack);
        int tempC = getTemperatureC(stack);
        boolean isChilled = tempC <= 10;

        ItemStack result = super.finishUsingItem(stack, level, livingEntity);

        if (!level.isClientSide && livingEntity instanceof Player player) {
            int bonusDuration = isChilled ? 200 : 0;
            int totalDuration = durationTicks + bonusDuration + (mg / 2);

            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, totalDuration, speedAmplifier, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, totalDuration, hasteAmplifier, false, true));

            if (isChilled) {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, 240, 0, false, true));
            }

            if (returnEmptyCan && !player.getAbilities().instabuild) {
                ItemStack emptyCan = ModItems.EMPTY_CAN.toStack();
                if (result.isEmpty()) {
                    return emptyCan;
                }
                if (!player.getInventory().add(emptyCan)) {
                    player.drop(emptyCan, false);
                }
            }
        }

        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        int mg = getCaffeineMg(stack);
        int tempC = getTemperatureC(stack);

        tooltipComponents.add(
                Component.literal("Coffeine: " + mg + " mg | " + tempC + "°C")
                        .withStyle(ChatFormatting.GRAY)
        );
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Override
    public net.minecraft.world.InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            net.minecraft.world.InteractionHand usedHand
    ) {
        return net.minecraft.world.item.ItemUtils.startUsingInstantly(level, player, usedHand);
    }
}