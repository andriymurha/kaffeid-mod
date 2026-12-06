package me.ahartmann.kaffeid.drink;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public record DrinkVariant(
        String brand,
        Optional<String> fallbackName,
        int baseColor,
        int waveColor,
        int caffeine,
        int alcohol,
        int nutrition,
        float saturation,
        List<EffectSpec> effects
) {
    public record EffectSpec(ResourceKey<MobEffect> effectKey, int duration, int amplifier) {
        public static final Codec<EffectSpec> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                ResourceKey.codec(Registries.MOB_EFFECT).fieldOf("effect").forGetter(EffectSpec::effectKey),
                Codec.INT.fieldOf("duration").forGetter(EffectSpec::duration),
                Codec.INT.optionalFieldOf("amplifier", 0).forGetter(EffectSpec::amplifier)
        ).apply(instance, EffectSpec::new));

        public MobEffectInstance toInstance() {
            Holder<MobEffect> holder = BuiltInRegistries.MOB_EFFECT.getHolder(effectKey).orElse(null);
            if (holder == null) {
                return null;
            }
            return new MobEffectInstance(holder, duration, amplifier);
        }
    }

    public static final Codec<Integer> HEX_COLOR_CODEC = Codec.STRING.xmap(
            str -> {
                String clean = str.trim().replace("#", "");
                long parsed = Long.parseUnsignedLong(clean, 16);
                if (clean.length() <= 6) {
                    return (int) (0xFF000000L | (parsed & 0xFFFFFFL));
                }
                return (int) parsed;
            },
            val -> String.format("#%06X", val & 0xFFFFFF)
    );

    public static final Codec<DrinkVariant> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("brand").forGetter(DrinkVariant::brand),
            Codec.STRING.optionalFieldOf("name").forGetter(DrinkVariant::fallbackName),
            HEX_COLOR_CODEC.fieldOf("base_color").forGetter(DrinkVariant::baseColor),
            HEX_COLOR_CODEC.fieldOf("wave_color").forGetter(DrinkVariant::waveColor),
            Codec.INT.optionalFieldOf("caffeine", 30).forGetter(DrinkVariant::caffeine),
            Codec.INT.optionalFieldOf("alcohol", 0).forGetter(DrinkVariant::alcohol),
            Codec.INT.optionalFieldOf("nutrition", 2).forGetter(DrinkVariant::nutrition),
            Codec.FLOAT.optionalFieldOf("saturation", 0.2f).forGetter(DrinkVariant::saturation),
            EffectSpec.CODEC.listOf().optionalFieldOf("effects", List.of()).forGetter(DrinkVariant::effects)
    ).apply(instance, DrinkVariant::new));
}