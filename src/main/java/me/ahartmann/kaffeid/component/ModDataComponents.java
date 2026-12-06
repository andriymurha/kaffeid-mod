package me.ahartmann.kaffeid.component;

import com.mojang.serialization.Codec;
import me.ahartmann.kaffeid.KaffeidMod;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, KaffeidMod.MOD_ID);

    // Скільки міліграмів кофеїну сидить усередині порошку або бляшанки
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> CAFFEINE_MG =
            register("caffeine_mg", builder -> builder
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
            );

    // Температура напою у °C (щоб холодна банка давала файніший ефект, а тепла — слабший)
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> TEMPERATURE_C =
            register("temperature_c", builder -> builder
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
            );

    // Кількість ковтків або порцій у тарі (якщо колись захочеш робити не одноразову порцію)
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SERVINGS =
            register("servings", builder -> builder
                    .persistent(Codec.INT)
                    .networkSynchronized(ByteBufCodecs.VAR_INT)
            );

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(
            String name,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    ) {
        return DATA_COMPONENTS.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }
}