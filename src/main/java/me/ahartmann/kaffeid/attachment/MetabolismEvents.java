package me.ahartmann.kaffeid.attachment;

import me.ahartmann.kaffeid.KaffeidMod;
import me.ahartmann.kaffeid.effect.ModEffects;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = KaffeidMod.MODID, bus = EventBusSubscriber.Bus.GAME)
public class MetabolismEvents {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide || player.tickCount % 40 != 0) return;

        MetabolismData data = player.getData(ModAttachments.METABOLISM);
        if (data.caffeine() > 0 || data.alcohol() > 0) {
            player.setData(ModAttachments.METABOLISM, data.decay(1, 1));
        }
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        // Під дією сп'яніння "море по коліна" — 20% зниження вхідної шкоди
        if (event.getEntity().hasEffect(ModEffects.INTOXICATION)) {
            event.setAmount(event.getAmount() * 0.8F);
        }
    }
}