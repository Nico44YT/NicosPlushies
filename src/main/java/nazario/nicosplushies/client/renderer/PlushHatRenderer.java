package nazario.nicosplushies.client.renderer;

import io.wispforest.accessories.api.client.SimpleAccessoryRenderer;
import io.wispforest.accessories.api.slot.SlotReference;
import nazario.nicosplushies.block.custom.PlushBlock;
import nazario.nicosplushies.block.custom.PlushBlockItem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;

public class PlushHatRenderer implements SimpleAccessoryRenderer {

    protected static BlockRenderManager blockRenderManager;

    @Override
    public <M extends LivingEntity> void align(ItemStack itemStack, SlotReference slotReference, EntityModel<M> entityModel, MatrixStack matrices) {
        if(entityModel instanceof PlayerEntityModel<M> playerModel) {
            playerModel.head.rotate(matrices);
        }

        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180));
        matrices.translate(-0.375f, 0.5f, -0.375f);
        matrices.scale(0.75f, 0.75f, 0.75f);
    }

    @Override
    public <M extends LivingEntity> void render(ItemStack stack, SlotReference reference, MatrixStack matrices, EntityModel<M> model, VertexConsumerProvider multiBufferSource, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if(blockRenderManager == null) blockRenderManager = MinecraftClient.getInstance().getBlockRenderManager();

        if(stack.getItem() instanceof PlushBlockItem item && item.getBlock() instanceof PlushBlock plushBlock) {
            matrices.push();

            this.align(stack, reference, model, matrices);

            blockRenderManager.renderBlockAsEntity(
                    plushBlock.getDefaultState().with(PlushBlock.RENDERING, true),
                    matrices,
                    multiBufferSource,
                    light,
                    0
            );

            matrices.pop();
        }
    }
}
