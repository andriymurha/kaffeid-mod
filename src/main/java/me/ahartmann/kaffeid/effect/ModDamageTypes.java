package me.ahartmann.kaffeid.effect;

import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> CARDIAC_ARREST = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(KaffeidMod.MODID, "cardiac_arrest")
    );

    public static DamageSource cardiacArrest(Entity entity) {
        return new DamageSource(
                entity.level().registryAccess()
                        .lookupOrThrow(Registries.DAMAGE_TYPE)
                        .getOrThrow(CARDIAC_ARREST)
        );
    }
}