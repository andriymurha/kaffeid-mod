package me.ahartmann.kaffeid.attachment;

import java.util.function.Supplier;
import me.ahartmann.kaffeid.KaffeidMod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, KaffeidMod.MODID);

    public static final Supplier<AttachmentType<MetabolismData>> METABOLISM = ATTACHMENTS.register(
            "metabolism",
            () -> AttachmentType.builder(() -> MetabolismData.EMPTY)
                    .serialize(MetabolismData.CODEC)
                    .build()
    );
}