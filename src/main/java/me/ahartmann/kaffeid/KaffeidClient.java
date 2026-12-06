package me.ahartmann.kaffeid;

import me.ahartmann.kaffeid.item.EnergyCanItem;
import me.ahartmann.kaffeid.item.ModItems;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(modid = KaffeidMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class KaffeidClient {

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        Item[] cans = ModItems.ITEMS.getEntries().stream()
                .map(DeferredHolder::get)
                .filter(item -> item instanceof EnergyCanItem)
                .toArray(Item[]::new);

        event.register(
                (stack, tintIndex) -> {
                    if (!(stack.getItem() instanceof EnergyCanItem can)) {
                        return 0xFFFFFFFF;
                    }
                    return switch (tintIndex) {
                        case 0 -> can.getBaseColor();
                        case 1 -> can.getWaveColor();
                        default -> 0xFFFFFFFF;
                    };
                },
                cans
        );
    }
}