package com.skd.mysticwilds.init;

import com.skd.mysticwilds.MysticWilds;
import com.skd.mysticwilds.capability.AnimalCooldownCapability;
import com.skd.mysticwilds.capability.PlayerShoulderCapability;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

/**
 * Data attachments replacing the original entity capabilities: the player shoulder data and the
 * squid milking cooldown. Both types are {@code INBTSerializable}, so they are persisted with the
 * entity exactly like the old capabilities were.
 */
public final class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MysticWilds.MODID);

    public static final Supplier<AttachmentType<PlayerShoulderCapability>> PLAYER_SHOULDER =
            ATTACHMENT_TYPES.register("player_shoulder",
                    () -> AttachmentType.serializable(PlayerShoulderCapability::new).build());

    public static final Supplier<AttachmentType<AnimalCooldownCapability>> ANIMAL_COOLDOWN =
            ATTACHMENT_TYPES.register("animal_cooldown",
                    () -> AttachmentType.serializable(AnimalCooldownCapability::new).build());

    private ModAttachments() {
    }
}
