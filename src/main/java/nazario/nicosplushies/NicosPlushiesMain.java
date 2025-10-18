package nazario.nicosplushies;

import dev.onyxstudios.cca.api.v3.block.BlockComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.block.BlockComponentInitializer;
import nazario.liby.api.registry.auto.LibyEntrypoints;
import nazario.liby.api.registry.auto.LibyRegistryLoader;
import nazario.liby.internal.registry.LibyInternalTagRegistry;
import nazario.nicosplushies.block.custom.PlushBlockEntity;
import nazario.nicosplushies.cardinal.PlushDataComponent;
import net.fabricmc.api.ModInitializer;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NicosPlushiesMain implements ModInitializer, BlockComponentInitializer {
    public static final String MOD_ID = "nicos_plushies";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LibyRegistryLoader.load("nazario.nicosplushies", LOGGER, LibyEntrypoints.MAIN);
    }

    @Override
    public void registerBlockComponentFactories(BlockComponentFactoryRegistry registry) {
        registry.registerFor(PlushBlockEntity.class, PlushDataComponent.KEY, PlushDataComponent::new);
    }

    public static Identifier id(String name) {
        return Identifier.of(MOD_ID, name);
    }
}
