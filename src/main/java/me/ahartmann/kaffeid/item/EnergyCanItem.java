package me.ahartmann.kaffeid.item;

import java.util.List;
import java.util.function.Supplier;
import me.ahartmann.kaffeid.attachment.MetabolismData;
import me.ahartmann.kaffeid.attachment.ModAttachments;
import me.ahartmann.kaffeid.effect.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class EnergyCanItem extends Item {
    private final String brand;
    private final int baseColor;
    private final int waveColor;
    private final int caffeine;
    private final int alcohol;
    private final int nutrition;
    private final float saturation;
    private final Supplier<Item> emptyCanSupplier;
    private final List<Supplier<MobEffectInstance>> effectSuppliers;

    public EnergyCanItem(
            Properties properties,
            String brand,
            int baseColor,
            int waveColor,
            int caffeine,
            int alcohol,
            int nutrition,
            float saturation,
            Supplier<Item> emptyCanSupplier,
            List<Supplier<MobEffectInstance>> effectSuppliers
    ) {
        super(properties);
        this.brand = brand;
        this.baseColor = normalizeColor(baseColor);
        this.waveColor = normalizeColor(waveColor);
        this.caffeine = caffeine;
        this.alcohol = alcohol;
        this.nutrition = nutrition;
        this.saturation = saturation;
        this.emptyCanSupplier = emptyCanSupplier;
        this.effectSuppliers = effectSuppliers;
    }

    private static int normalizeColor(int hex) {
        if ((hex & 0xFF000000) == 0) {
            return 0xFF000000 | (hex & 0xFFFFFF);
        }
        return hex;
    }

    public int getBaseColor() {
        return baseColor;
    }

    public int getWaveColor() {
        return waveColor;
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
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal(brand).withStyle(ChatFormatting.GRAY));
        if (caffeine > 0) {
            tooltip.add(Component.translatable("tooltip.kaffeid.caffeine", caffeine)
                    .withStyle(ChatFormatting.AQUA));
        }
        if (alcohol > 0) {
            tooltip.add(Component.translatable("tooltip.kaffeid.alcohol", alcohol)
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
        }
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide) {
            for (Supplier<MobEffectInstance> supplier : effectSuppliers) {
                MobEffectInstance inst = supplier.get();
                if (inst != null) {
                    entity.addEffect(inst);
                }
            }

            if (entity instanceof Player player) {
                player.getFoodData().eat(nutrition, saturation);

                MetabolismData updated = player.getData(ModAttachments.METABOLISM)
                        .add(caffeine, alcohol);
                player.setData(ModAttachments.METABOLISM, updated);

                if (updated.caffeine() >= 100) {
                    int severity = (updated.caffeine() - 100) / 40;
                    player.addEffect(new MobEffectInstance(ModEffects.CARDIAC_ARREST, 200, severity));
                }
                if (updated.alcohol() >= 40) {
                    int intoxLevel = (updated.alcohol() - 40) / 45;
                    player.addEffect(new MobEffectInstance(ModEffects.INTOXICATION, 1200, intoxLevel));
                }
            }
        }

        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            stack.shrink(1);
            ItemStack empty = new ItemStack(emptyCanSupplier.get());
            if (stack.isEmpty()) {
                return empty;
            }
            if (!player.getInventory().add(empty)) {
                player.drop(empty, false);
            }
        }
        return stack;
    }
}