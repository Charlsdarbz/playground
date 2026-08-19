package me.darbz.playground.attachment;

import com.mojang.serialization.Codec;
import me.darbz.playground.Playground;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(
                    NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                    Playground.MODID
            );

    public static final Supplier<AttachmentType<Integer>> PLAYER_MANA =
            ATTACHMENTS.register(
                    "player_mana",
                    () -> AttachmentType.builder(() -> 0)
                            .serialize(Codec.INT.fieldOf("mana"))
                            .build()
            );

    /**
     * Ticks left until the ruby axe leaves the hand mid-animation. Deliberately not
     * serialized - a wind-up should not survive a relog.
     */
    public static final Supplier<AttachmentType<Integer>> RUBY_AXE_THROW_DELAY =
            ATTACHMENTS.register(
                    "ruby_axe_throw_delay",
                    () -> AttachmentType.builder(() -> 0).build()
            );

}
