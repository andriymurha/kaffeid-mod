package me.ahartmann.kaffeid.registry;

import me.ahartmann.kaffeid.KaffeidMod;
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

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}