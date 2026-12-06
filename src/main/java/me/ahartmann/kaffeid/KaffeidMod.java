package me.ahartmann.kaffeid;

import me.ahartmann.kaffeid.attachment.ModAttachments;
import me.ahartmann.kaffeid.block.ModBlocks;
import me.ahartmann.kaffeid.drink.ModDataComponents;
import me.ahartmann.kaffeid.effect.ModEffects;
import me.ahartmann.kaffeid.item.ModCreativeTabs;
import me.ahartmann.kaffeid.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(KaffeidMod.MODID)
public class KaffeidMod {
    public static final String MODID = "kaffeid";

    public KaffeidMod(IEventBus modEventBus) {
        ModDataComponents.DATA_COMPONENTS.register(modEventBus);
        ModAttachments.ATTACHMENTS.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }
}