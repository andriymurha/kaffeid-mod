package me.ahartmann.kaffeid.item;

import java.util.List;
import me.ahartmann.kaffeid.KaffeidMod;
import me.ahartmann.kaffeid.block.ModBlocks;
import me.ahartmann.kaffeid.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KaffeidMod.MODID);

    public static final DeferredItem<Item> GREEN_COFFEE_BEAN = ITEMS.register(
            "green_coffee_bean",
            () -> new ItemNameBlockItem(ModBlocks.COFFEE_BUSH.get(), new Item.Properties())
    );

    public static final DeferredItem<Item> ROASTED_COFFEE_BEAN = ITEMS.registerSimpleItem("roasted_coffee_bean");
    public static final DeferredItem<Item> GROUND_COFFEE = ITEMS.registerSimpleItem("ground_coffee");
    public static final DeferredItem<Item> CAFFEINE_POWDER = ITEMS.registerSimpleItem("caffeine_powder");
    public static final DeferredItem<Item> TAURINE_POWDER = ITEMS.registerSimpleItem("taurine_powder");
    public static final DeferredItem<Item> SWEETENER_POWDER = ITEMS.registerSimpleItem("sweetener_powder");
    public static final DeferredItem<Item> EMPTY_CAN = ITEMS.registerSimpleItem("empty_can");

    public static final DeferredItem<EnergyCanItem> NON_STOP_ORIGINAL = ITEMS.register(
            "non_stop_original",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Non Stop",
                    0x12387A,
                    0x1FC5E8,
                    32,
                    0,
                    2,
                    0.2f,
                    EMPTY_CAN,
                    List.of(() -> new MobEffectInstance(ModEffects.VIGOR, 2400, 0))
            )
    );

    public static final DeferredItem<EnergyCanItem> NON_STOP_BOOST = ITEMS.register(
            "non_stop_boost",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Non Stop",
                    0x4A186E,
                    0xB84DFF,
                    45,
                    0,
                    2,
                    0.2f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 3000, 1),
                            () -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800, 0)
                    )
            )
    );

    public static final DeferredItem<EnergyCanItem> NON_STOP_STALKER = ITEMS.register(
            "non_stop_stalker",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Non Stop",
                    0x18261B,
                    0x7CE024,
                    38,
                    0,
                    3,
                    0.3f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 2800, 0),
                            () -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0)
                    )
            )
    );

    public static final DeferredItem<EnergyCanItem> NON_STOP_STALKER_RED = ITEMS.register(
            "non_stop_stalker_red",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Non Stop",
                    0x241013,
                    0xE62222,
                    42,
                    0,
                    3,
                    0.3f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 3000, 1),
                            () -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1600, 0)
                    )
            )
    );

    public static final DeferredItem<EnergyCanItem> PIT_BULL = ITEMS.register(
            "pit_bull",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Pit Bull",
                    0x171418,
                    0xE01E63,
                    35,
                    0,
                    2,
                    0.2f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 2400, 0),
                            () -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0)
                    )
            )
    );

    public static final DeferredItem<EnergyCanItem> BURN_ORIGINAL = ITEMS.register(
            "burn_original",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Burn",
                    0x141416,
                    0xFF3B14,
                    36,
                    0,
                    2,
                    0.2f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 2400, 0),
                            () -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0)
                    )
            )
    );

    public static final DeferredItem<EnergyCanItem> REVO_ALCO = ITEMS.register(
            "revo_alco",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "REVO",
                    0xC8D0D8,
                    0x141418,
                    40,
                    50,
                    2,
                    0.2f,
                    EMPTY_CAN,
                    List.of(
                            () -> new MobEffectInstance(ModEffects.VIGOR, 1800, 0),
                            () -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200, 0),
                            () -> new MobEffectInstance(ModEffects.INTOXICATION, 1600, 0)
                    )
            )
    );

    public static final DeferredItem<Item> JACOBS_3IN1 = ITEMS.registerSimpleItem("jacobs_3in1");
    public static final DeferredItem<Item> MACCOFFEE_3IN1 = ITEMS.registerSimpleItem("maccoffee_3in1");
    public static final DeferredItem<Item> COFFEE_CUP = ITEMS.registerSimpleItem("coffee_cup");

    public static final DeferredItem<EnergyCanItem> JACOBS_COFFEE = ITEMS.register(
            "jacobs_coffee",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "Jacobs Monarch",
                    0x196F3D,
                    0xE5B822,
                    18,
                    0,
                    3,
                    0.3f,
                    COFFEE_CUP,
                    List.of(() -> new MobEffectInstance(ModEffects.VIGOR, 1400, 0))
            )
    );

    public static final DeferredItem<EnergyCanItem> MACCOFFEE_COFFEE = ITEMS.register(
            "maccoffee_coffee",
            () -> new EnergyCanItem(
                    new Item.Properties().stacksTo(16),
                    "MacCoffee",
                    0xC81D25,
                    0xF4A226,
                    20,
                    0,
                    3,
                    0.3f,
                    COFFEE_CUP,
                    List.of(() -> new MobEffectInstance(ModEffects.VIGOR, 1500, 0))
            )
    );
}