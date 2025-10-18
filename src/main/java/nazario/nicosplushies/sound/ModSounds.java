package nazario.nicosplushies.sound;

import nazario.liby.api.registry.auto.LibyAutoRegisterMethod;
import nazario.liby.api.registry.helper.LibySoundRegistry;
import nazario.nicosplushies.NicosPlushiesMain;
import net.minecraft.sound.SoundEvent;

public class ModSounds {
    public static final LibySoundRegistry REGISTRY = LibySoundRegistry.of(NicosPlushiesMain.MOD_ID);

    public static final SoundEvent NICO_PLUSH = REGISTRY.registerSoundEvent("block.nico_plush");
    public static final SoundEvent INKCROW_PLUSH = REGISTRY.registerSoundEvent("block.1nkcrow_plush");
    public static final SoundEvent RAZ_PLUSH = REGISTRY.registerSoundEvent("block.raz_plush");
    public static final SoundEvent NIGHTMARE_PLUSH = REGISTRY.registerSoundEvent("block.nightmare_plush");
    public static final SoundEvent LOST_PLUSH = REGISTRY.registerSoundEvent("block.lost_plush");
    public static final SoundEvent HYPERNOVA_PLUSH = REGISTRY.registerSoundEvent("block.hypernova_plush");
    public static final SoundEvent MOKUS_PLUSH = REGISTRY.registerSoundEvent("block.mokus_plush");
    public static final SoundEvent BOB_SOUL_PLUSH = REGISTRY.registerSoundEvent("block.bob_soul_plush");
    public static final SoundEvent SONNY_PLUSH = REGISTRY.registerSoundEvent("block.sonny_plush");
    public static final SoundEvent C_AR_PLUSH = REGISTRY.registerSoundEvent("block.c_ar_plush");
    public static final SoundEvent MACKREL_PLUSH = REGISTRY.registerSoundEvent("block.mackrel_plush");
    public static final SoundEvent BEESUL_PLUSH = REGISTRY.registerSoundEvent("block.beesul_plush");
    public static final SoundEvent FALLENWING_PLUSH = REGISTRY.registerSoundEvent("block.fallenwing_plush");
    public static final SoundEvent LAZY_RACCOON_PLUSH = REGISTRY.registerSoundEvent("block.lazy_raccoon_plush");
    public static final SoundEvent BENTON_PLUSH = REGISTRY.registerSoundEvent("block.benton_plush");
    public static final SoundEvent CRABBIERNOTE_PLUSH = REGISTRY.registerSoundEvent("block.crabbiernote_plush");
    public static final SoundEvent EYA_PLUSH = REGISTRY.registerSoundEvent("block.eya_plush");
    public static final SoundEvent JK_PLUSH = REGISTRY.registerSoundEvent("block.jk_plush");
    public static final SoundEvent ZWEIWIL_PLUSH = REGISTRY.registerSoundEvent("block.zweiwil_plush");

    @LibyAutoRegisterMethod
    public static void register() {

    }
}
