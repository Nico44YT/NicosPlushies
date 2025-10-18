package nazario.nicosplushies.util;

import net.minecraft.sound.SoundEvent;

public record SoundInstance(SoundEvent soundEvent, float volume, float pitch, float pitchRandomness) {

}
