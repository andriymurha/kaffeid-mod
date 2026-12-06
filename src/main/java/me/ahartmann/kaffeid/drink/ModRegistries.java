package me.ahartmann.kaffeid.drink;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;

@EventBusSubscriber(modid = KaffeidMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModRegistries {
    public static final ResourceKey<Registry<DrinkVariant>> DRINK_VARIANT_KEY =
            ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath(KaffeidMod.MODID, "drink_variant"));

    @SubscribeEvent
    public static void registerDatapackRegistries(DataPackRegistryEvent.NewRegistry event) {
        event.dataPackRegistry(DRINK_VARIANT_KEY, DrinkVariant.CODEC, DrinkVariant.CODEC);
    }
}