package me.ahartmann.kaffeid.drink;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, KaffeidMod.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceKey<DrinkVariant>>> DRINK_VARIANT =
            DATA_COMPONENTS.registerComponentType("drink_variant", builder -> builder
                    .persistent(ResourceKey.codec(ModRegistries.DRINK_VARIANT_KEY))
                    .networkSynchronized(ResourceKey.streamCodec(ModRegistries.DRINK_VARIANT_KEY))
            );
}