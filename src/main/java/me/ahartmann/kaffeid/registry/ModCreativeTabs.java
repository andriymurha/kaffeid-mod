package me.ahartmann.kaffeid.registry;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaffeidMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> KAFFEID_TAB =
            CREATIVE_MODE_TABS.register("kaffeid_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.kaffeid.main"))
                    .icon(ModItems.NON_STOP_ORIGINAL::toStack)
                    .displayItems((parameters, output) -> {
                        // Сировина та порошки
                        output.accept(ModItems.CAFFEINE_POWDER.get());
                        output.accept(ModItems.TAURINE_POWDER.get());
                        output.accept(ModItems.SWEETENER_POWDER.get());

                        // Кавовий цикл
                        output.accept(ModItems.GREEN_COFFEE_BEAN.get());
                        output.accept(ModItems.ROASTED_COFFEE_BEAN.get());
                        output.accept(ModItems.GROUND_COFFEE.get());

                        // Тара та готові енергетики
                        output.accept(ModItems.EMPTY_CAN.get());
                        output.accept(ModItems.NON_STOP_ORIGINAL.get());
                        output.accept(ModItems.NON_STOP_BOOST.get());
                    })
                    .build()
            );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}