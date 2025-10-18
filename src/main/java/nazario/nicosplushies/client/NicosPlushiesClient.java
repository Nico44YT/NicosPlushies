package nazario.nicosplushies.client;

import io.wispforest.accessories.api.Accessory;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import nazario.liby.api.client.entrypoint.LibyAssetLoadingEntrypoint;
import nazario.liby.api.client.entrypoint.LibyAssetRegistryAccess;
import nazario.liby.api.client.model.LibyModelHelper;
import nazario.liby.api.client.model.block.LibyVariantBlockState;
import nazario.liby.api.registry.auto.LibyEntrypoints;
import nazario.liby.api.registry.auto.LibyRegistryLoader;
import nazario.liby.api.util.LibyIdentifier;
import nazario.nicosplushies.NicosPlushiesMain;
import nazario.nicosplushies.block.ModBlocks;
import nazario.nicosplushies.block.custom.PlushBlockItem;
import nazario.nicosplushies.client.renderer.PlushBlockRenderer;
import nazario.nicosplushies.client.renderer.PlushHatRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class NicosPlushiesClient implements ClientModInitializer, LibyAssetLoadingEntrypoint {

    @Override
    public void onInitializeClient() {
        LibyRegistryLoader.load("nazario.nicosplushies", NicosPlushiesMain.LOGGER, LibyEntrypoints.CLIENT);

        BlockEntityRendererFactories.register(ModBlocks.Entities.PLUSH_TYPE, PlushBlockRenderer::new);

        ModBlocks.plushies.forEach(block -> {
            BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getTranslucent(), block);

            if(block.asItem() instanceof PlushBlockItem item) {
                AccessoriesRendererRegistry.registerRenderer(item, PlushHatRenderer::new);
            }
        });
    }

    @Override
    public void onLibyAssetLoading(LibyAssetRegistryAccess registryAccess) {
        //registryAccess.getLanguageRegistry().add("en_us", builder -> {
        //    builder
        //            .addKey("block.nicos_plushies.nico_plush", "Nico Plush")
        //            .addKey("block.nicos_plushies.creeper_plush", "Creeper Plush");
        //});

        ModBlocks.plushies.forEach(block -> {
            LibyIdentifier id = block.liby$getId();

            registryAccess.addBlockState(new LibyVariantBlockState(block)
                    .addState("", id.prependPath("block/")));

            registryAccess.addModel(LibyModelHelper.createBlockItem(block));
        });
    }
}
