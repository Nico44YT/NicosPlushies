package nazario.nicosplushies.client;

import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import nazario.liby.api.assetgen.v1.client.LibyAssetRegistry;
import nazario.liby.api.assetgen.v1.client.blockstate.LibyVariantBlockState;
import nazario.liby.api.assetgen.v1.client.model.LibyModelHelper;
import nazario.liby.api.registry.auto.LibyEntrypoints;
import nazario.liby.api.registry.auto.LibyRegistryLoader;
import nazario.liby.api.util.LibyIdentifier;
import nazario.nicosplushies.NicosPlushiesMain;
import nazario.nicosplushies.block.ModBlocks;
import nazario.nicosplushies.block.custom.PlushBlockItem;
import nazario.nicosplushies.client.renderer.PlushBlockRenderer;
import nazario.nicosplushies.client.renderer.PlushHatRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class NicosPlushiesClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        LibyAssetRegistry assetRegistry = LibyAssetRegistry.of(NicosPlushiesMain.MOD_ID);

        LibyRegistryLoader.load("nazario.nicosplushies", NicosPlushiesMain.LOGGER, LibyEntrypoints.CLIENT);

        BlockEntityRendererFactories.register(ModBlocks.Entities.PLUSH_TYPE, PlushBlockRenderer::new);

        ModBlocks.plushies.forEach(block -> {
            BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getTranslucent(), block);

            if(block.asItem() instanceof PlushBlockItem item) {
                AccessoriesRendererRegistry.registerRenderer(item, PlushHatRenderer::new);
            }
        });

        ModBlocks.plushies.forEach(block -> {
            LibyIdentifier id = block.liby$getId();

            assetRegistry.registerBlockSate(new LibyVariantBlockState(block)
                    .addState("", id.prependPath("block/")));

            assetRegistry.registerModel(LibyModelHelper.createBlockItem(block));
        });
    }
}
