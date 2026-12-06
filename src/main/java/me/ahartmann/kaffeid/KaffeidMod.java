package me.ahartmann.kaffeid;

import me.ahartmann.kaffeid.component.ModDataComponents;
import me.ahartmann.kaffeid.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(KaffeidMod.MOD_ID)
public class KaffeidMod {
    public static final String MOD_ID = "kaffeid";

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> KAFFEID_TAB =
            CREATIVE_MODE_TABS.register("kaffeid_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.kaffeid.main"))
                    .icon(() -> new ItemStack(ModItems.NON_STOP_ORIGINAL.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CAFFEINE_POWDER.get());
                        output.accept(ModItems.TAURINE_POWDER.get());
                        output.accept(ModItems.SWEETENER_POWDER.get());
                        output.accept(ModItems.GREEN_COFFEE_BEAN.get());
                        output.accept(ModItems.ROASTED_COFFEE_BEAN.get());
                        output.accept(ModItems.GROUND_COFFEE.get());
                        output.accept(ModItems.EMPTY_CAN.get());
                        output.accept(ModItems.NON_STOP_ORIGINAL.get());
                        output.accept(ModItems.NON_STOP_BOOST.get());
                    })
                    .build()
            );

    public KaffeidMod(IEventBus modEventBus) {
        // Спершу компоненти, потім предмети, а тоді вкладка — і все лягає рівно
        ModDataComponents.register(modEventBus);
        ModItems.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}