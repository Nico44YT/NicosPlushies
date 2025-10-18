package nazario.nicosplushies.block.custom;

import io.wispforest.accessories.api.Accessory;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;

public class PlushBlockItem extends BlockItem implements Accessory {
    public PlushBlockItem(Block block, Settings settings) {
        super(block, settings);
    }

    @Override
    public boolean canEquipFromUse(ItemStack stack) {
        return false;
    }
}
