package me.ahartmann.kaffeid.item;

import java.util.List;
import java.util.function.Supplier;
import me.ahartmann.kaffeid.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;

public class RevoAlcoCanItem extends EnergyCanItem {
    public RevoAlcoCanItem(Properties properties, Supplier<Item> emptyCanSupplier) {
        super(
                properties,
                "REVO",
                0x171124,
                0xE82C7A,
                40,
                50,
                2,
                0.2f,
                emptyCanSupplier,
                List.of(
                        () -> new MobEffectInstance(ModEffects.VIGOR, 1800, 0),
                        () -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0),
                        () -> new MobEffectInstance(ModEffects.INTOXICATION, 1600, 0)
                )
        );
    }
}