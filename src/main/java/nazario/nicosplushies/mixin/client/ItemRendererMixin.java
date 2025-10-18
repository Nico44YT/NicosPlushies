package nazario.nicosplushies.mixin.client;

import nazario.nicosplushies.block.ModBlocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {

    @Unique private int modelIndex = 0;
    @Unique private long lastSwitchTime = -1;
    @Unique private static final long TICKS_PER_SWITCH = 20 * 8; // 8 seconds


    @Inject(method = "renderItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/render/model/BakedModel;)V", at = @At("HEAD"), cancellable = true)
    public void nicos_plushies$renderItem(ItemStack stack, ModelTransformationMode renderMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay, BakedModel model, CallbackInfo ci) {
        if (stack.getItem().equals(ModBlocks.ITEMGROUP_ICON_BLOCK)) {
            MinecraftClient client = MinecraftClient.getInstance();
            long currentTime = client.world.getTime();

            if (lastSwitchTime == -1) lastSwitchTime = currentTime;

            if (currentTime - lastSwitchTime >= TICKS_PER_SWITCH) {
                lastSwitchTime = currentTime;
                modelIndex = (modelIndex + 1) % ModBlocks.plushies.size();
            }

            ItemStack newStack = new ItemStack(ModBlocks.plushies.get(modelIndex).asItem());
            ItemRenderer renderer = (ItemRenderer)(Object)this;

            renderer.renderItem(newStack, renderMode, leftHanded, matrices, vertexConsumers, light, overlay, renderer.getModel(newStack, client.world, client.player, 0));
            ci.cancel();
        }
    }
}
