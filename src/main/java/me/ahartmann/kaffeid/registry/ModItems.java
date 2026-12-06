package me.ahartmann.kaffeid.registry;

import me.ahartmann.kaffeid.KaffeidMod;
import me.ahartmann.kaffeid.component.ModDataComponents;
import me.ahartmann.kaffeid.item.custom.EnergyCanItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(KaffeidMod.MOD_ID);

    // Базові компоненти
    public static final DeferredItem<Item> CAFFEINE_POWDER = ITEMS.registerSimpleItem("caffeine_powder");
    public static final DeferredItem<Item> TAURINE_POWDER = ITEMS.registerSimpleItem("taurine_powder");
    public static final DeferredItem<Item> SWEETENER_POWDER = ITEMS.registerSimpleItem("sweetener_powder");

    // Кава та бляшанка
    public static final DeferredItem<Item> GREEN_COFFEE_BEAN = ITEMS.registerSimpleItem("green_coffee_bean");
    public static final DeferredItem<Item> ROASTED_COFFEE_BEAN = ITEMS.registerSimpleItem("roasted_coffee_bean");
    public static final DeferredItem<Item> GROUND_COFFEE = ITEMS.registerSimpleItem("ground_coffee");
    public static final DeferredItem<Item> EMPTY_CAN = ITEMS.registerSimpleItem("empty_can");

    // Енергетики (Нон Стоп — база та буст)
    public static final DeferredItem<EnergyCanItem> NON_STOP_ORIGINAL = ITEMS.register("non_stop_original",
            () -> new EnergyCanItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .component(ModDataComponents.CAFFEINE_MG.get(), 160)
                            .component(ModDataComponents.TEMPERATURE_C.get(), 8),
                    160, 8, 0, 0, 900, true
            )
    );

    public static final DeferredItem<EnergyCanItem> NON_STOP_BOOST = ITEMS.register("non_stop_boost",
            () -> new EnergyCanItem(
                    new Item.Properties()
                            .stacksTo(16)
                            .component(ModDataComponents.CAFFEINE_MG.get(), 220)
                            .component(ModDataComponents.TEMPERATURE_C.get(), 7),
                    220, 7, 1, 1, 1200, true
            )
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}