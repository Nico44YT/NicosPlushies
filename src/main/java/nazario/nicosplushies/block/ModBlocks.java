package nazario.nicosplushies.block;

import io.wispforest.accessories.api.AccessoriesAPI;
import nazario.liby.api.recipe.LibyIngredient;
import nazario.liby.api.recipe.types.LibyStoneCuttingRecipe;
import nazario.liby.api.registry.auto.LibyAutoRegisterMethod;
import nazario.liby.api.registry.helper.*;
import nazario.nicosplushies.NicosPlushiesMain;
import nazario.nicosplushies.block.custom.PlushBlock;
import nazario.nicosplushies.block.custom.PlushBlockEntity;
import nazario.nicosplushies.block.custom.PlushBlockItem;
import nazario.nicosplushies.sound.ModSounds;
import nazario.nicosplushies.util.SoundInstance;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

import java.util.List;

public class ModBlocks {

    public static final LibyBlockRegistry REGISTRY = LibyBlockRegistry.of(NicosPlushiesMain.MOD_ID);
    public static final LibyTagRegistry TAG_REGISTRY = LibyTagRegistry.of(NicosPlushiesMain.MOD_ID);
    public static final LibyRecipeRegistry RECIPE_REGISTRY = LibyRecipeRegistry.of(NicosPlushiesMain.MOD_ID);

    public static final Item ITEMGROUP_ICON_BLOCK = LibyItemRegistry.of(NicosPlushiesMain.MOD_ID).registerItem("icon_block", new Item(new Item.Settings()));
    public static final RegistryKey<ItemGroup> GROUP_REGISTRY_KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP, NicosPlushiesMain.id("group"));

    private static final SoundInstance GENERIC = new SoundInstance(SoundEvents.BLOCK_WOOL_HIT, 1f, 0.5f, 0.5f);

    public static final List<PlushBlock> plushies = List.of(
            registerPlush("1nkcrow_plush", new SoundInstance(ModSounds.INKCROW_PLUSH, 1f, 0.25f, 0.25f)),
            registerPlush("azura_plush", new SoundInstance(SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, 1f, 0.25f, 0.25f)),
            registerPlush("beesul_plush", new SoundInstance(ModSounds.BEESUL_PLUSH, 0.5f, 0f, 0.05f)),
            registerPlush("benton_plush", new SoundInstance(ModSounds.BENTON_PLUSH, 1f, 0f, 0.05f)),
            registerPlush("blank_plush", GENERIC),
            registerPlush("bob_soul_plush", new SoundInstance(ModSounds.BOB_SOUL_PLUSH, 1f, 0f, 0.05f)),
            registerPlush("c_ar_plush", new SoundInstance(ModSounds.C_AR_PLUSH, 0.5f, 0.2f, 0.25f)),
            registerPlush("crabbiernote_plush", new SoundInstance(ModSounds.CRABBIERNOTE_PLUSH, 1f, 0.25f, 0.25f)),
            registerPlush("creeper_plush", new SoundInstance(SoundEvents.ENTITY_CREEPER_PRIMED, 1f, 0.25f, 0.25f)),
            registerPlush("dio_plush", GENERIC),
            registerPlush("eya_plush", new SoundInstance(ModSounds.EYA_PLUSH, 0.5f, 0.05f, 0.05f)),
            registerPlush("fallenwing_plush", new SoundInstance(ModSounds.FALLENWING_PLUSH, 1f, 0.1f, 0.25f)),
            registerPlush("fire_charged_plush", new SoundInstance(SoundEvents.ENTITY_CREEPER_PRIMED, 1f, 0.25f, 0.25f)),
            registerPlush("foxracoon_plush", GENERIC), // TODO sound
            registerPlush("hypernova_plush", new SoundInstance(ModSounds.HYPERNOVA_PLUSH, 1f, 0, 0)),
            registerPlush("jk_plush", new SoundInstance(ModSounds.JK_PLUSH, 0.5f, 0.1f, 0.5f)),
            registerPlush("justsomeguy_plush", GENERIC), // TODO sound
            registerPlush("lazy_raccoon_plush", new SoundInstance(ModSounds.LAZY_RACCOON_PLUSH, 5f, 0.5f, 0.25f)),
            registerPlush("lazyspace_plush", new SoundInstance(ModSounds.ZWEIWIL_PLUSH, 0.5f, 0.25f, 0.25f)),
            registerPlush("lost_plush", new SoundInstance(ModSounds.LOST_PLUSH, 1f, 0.25f, 0.25f)),
            registerPlush("mackrel_plush", new SoundInstance(ModSounds.MACKREL_PLUSH, 1f, 0.05f, 0.025f)),
            registerPlush("minibolts_plush", GENERIC),
            registerPlush("mokus_plush", new SoundInstance(ModSounds.MOKUS_PLUSH, 1f, 0f, 0.05f)),
            registerPlush("nautilux_plush", new SoundInstance(SoundEvents.ENTITY_AXOLOTL_IDLE_WATER, 2f, 0.25f, 0.25f)),
            registerPlush("nico_plush", new SoundInstance(ModSounds.NICO_PLUSH, 1f, 0.25f, 0.25f)),
            registerPlush("nightmare_plush", new SoundInstance(ModSounds.NIGHTMARE_PLUSH, 1f, 0.00f, 0.05f)),
            registerPlush("noxintrus_plush", new SoundInstance(SoundEvents.BLOCK_FIRE_AMBIENT, 1f, 0.25f, 0.25f)),
            registerPlush("pinkcupcakegirl_plush", GENERIC), // TODO sound
            registerPlush("raz_plush", new SoundInstance(ModSounds.RAZ_PLUSH, 1f, 0.00f, 0.05f)),
            registerPlush("rex_plush", GENERIC), // TODO sound (grimoire whispers)
            registerPlush("rusticbunter_plush", GENERIC), // TODO sound
            registerPlush("siuolplex_plush", new SoundInstance(SoundEvents.ENTITY_SLIME_JUMP, 1f, 0.25f, 0.25f)),
            registerPlush("skrumblie_plush", GENERIC), // TODO sound
            registerPlush("smolshade_plush", GENERIC),
            registerPlush("sonny_plush", new SoundInstance(ModSounds.SONNY_PLUSH, 1f, 0f, 0.05f)),
            registerPlush("wither_plush", new SoundInstance(SoundEvents.ENTITY_WITHER_AMBIENT, 1f, 0.25f, 0.25f)),
            registerPlush("witherlord_plush", new SoundInstance(SoundEvents.ENTITY_WITHER_SKELETON_HURT, 1f, 0.25f, 0.25f)),
            registerPlush("yuuki_plush", new SoundInstance(SoundEvents.BLOCK_NOTE_BLOCK_GUITAR.value(), 1f, 0.25f, 0.25f)),
            registerPlush("zeeple_plush", new SoundInstance(ModSounds.C_AR_PLUSH, 0.5f, 0.2f, 0.25f)),
            registerPlush("zombie_plush", new SoundInstance(SoundEvents.ENTITY_ZOMBIE_AMBIENT, 1f, 0.25f, 0.25f)),
            registerPlush("zweiwil_plush", new SoundInstance(ModSounds.ZWEIWIL_PLUSH, 0.25f, 0.05f, 0.1f))
    );

    private static PlushBlock registerPlush(String name, SoundInstance... sounds) {
        PlushBlock plushBlock = REGISTRY.registerBlock(name, new PlushBlock(FabricBlockSettings.copy(Blocks.WHITE_WOOL), sounds), PlushBlockItem::new);
        if(plushBlock.asItem() instanceof PlushBlockItem item) AccessoriesAPI.registerAccessory(item, item);
        return plushBlock;
    }

    @LibyAutoRegisterMethod
    public static void register() {
        Registry.register(Registries.ITEM_GROUP, NicosPlushiesMain.id("group"), FabricItemGroup.builder()
                .icon(ModBlocks.ITEMGROUP_ICON_BLOCK::getDefaultStack)
                .displayName(Text.translatable("itemGroup.nicos_plushies"))
                .build());

        ItemGroupEvents.modifyEntriesEvent(GROUP_REGISTRY_KEY).register(lis -> lis.addAll(plushies.stream().map(ItemStack::new).toList()));

        TAG_REGISTRY.registerItemTag(NicosPlushiesMain.id("plushies"), plushies.toArray(Block[]::new));

        plushies.forEach(block -> {
            RECIPE_REGISTRY.registerRecipe(block.liby$getId(), new LibyStoneCuttingRecipe.Builder()
                            .setIngredient(LibyIngredient.ofTag(NicosPlushiesMain.id("plushies"), null))
                            .setResult(block)
                    .build());
        });

        Entities.register();
    }

    public static class Entities {
        public static final LibyBlockEntityRegistry ENTITY_REGISTRY = LibyBlockEntityRegistry.of(NicosPlushiesMain.MOD_ID);
        public static BlockEntityType<PlushBlockEntity> PLUSH_TYPE;

        public static void register() {
            PLUSH_TYPE = ENTITY_REGISTRY.registerBlockEntityType("plushie", FabricBlockEntityTypeBuilder.create(PlushBlockEntity::new, plushies.toArray(PlushBlock[]::new)).build());
        }
    }
}
