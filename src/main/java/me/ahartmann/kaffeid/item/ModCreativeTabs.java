package me.ahartmann.kaffeid.item;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaffeidMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> KAFFEID_TAB = CREATIVE_TABS.register(
            "kaffeid_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.kaffeid"))
                    .icon(() -> new ItemStack(ModItems.NON_STOP_ORIGINAL.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.GREEN_COFFEE_BEAN.get());
                        output.accept(ModItems.ROASTED_COFFEE_BEAN.get());
                        output.accept(ModItems.GROUND_COFFEE.get());
                        output.accept(ModItems.CAFFEINE_POWDER.get());
                        output.accept(ModItems.TAURINE_POWDER.get());
                        output.accept(ModItems.SWEETENER_POWDER.get());
                        output.accept(ModItems.EMPTY_CAN.get());

                        for (DeferredHolder<Item, ? extends Item> entry : ModItems.ITEMS.getEntries()) {
                            if (entry.get() instanceof EnergyCanItem can) {
                                output.accept(can);
                            }
                        }
                    })
                    .build()
    );
}