package me.ahartmann.kaffeid.effect;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, KaffeidMod.MODID);

    public static final DeferredHolder<MobEffect, VigorEffect> VIGOR =
            EFFECTS.register("vigor", VigorEffect::new);

    public static final DeferredHolder<MobEffect, IntoxicationEffect> INTOXICATION =
            EFFECTS.register("intoxication", IntoxicationEffect::new);

    public static final DeferredHolder<MobEffect, CardiacArrestEffect> CARDIAC_ARREST =
            EFFECTS.register("cardiac_arrest", CardiacArrestEffect::new);
}