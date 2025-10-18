package nazario.nicosplushies.client.renderer;

import nazario.nicosplushies.block.custom.PlushBlock;
import nazario.nicosplushies.block.custom.PlushBlockEntity;
import nazario.nicosplushies.cardinal.PlushDataComponent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.Optional;

public class PlushBlockRenderer implements BlockEntityRenderer<PlushBlockEntity> {
    private final BlockRenderManager blockRenderManager;

    public PlushBlockRenderer(BlockEntityRendererFactory.Context context) {
        this.blockRenderManager = context.getRenderManager();
    }

    public void render(PlushBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (entity.liby$getBlockState() != null && entity.liby$getBlockState().getBlock() instanceof PlushBlock) {
            Optional<PlushDataComponent> optional = entity.getDataComponent();
            optional.ifPresent((data) -> {
                this.renderPlush(data, matrices, entity, vertexConsumers, light, overlay);
            });
        }

    }

    public void renderPlush(PlushDataComponent data, MatrixStack matrices, PlushBlockEntity entity, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        double squash = data.getSquash();
        Vector3f scale = data.getScale().toVector3f();
        Vector3f rotation = data.getRotation().toVector3f();
        matrices.push();
        matrices.translate(0.5, 0.0, 0.5);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation.y()));
        matrices.translate(-0.5, 0.0, -0.5);
        double outwardsScaleFactor = 1.5;
        matrices.scale((float)((double)scale.x + squash / outwardsScaleFactor), (float)((double)scale.y - squash), (float)((double)scale.z + squash / outwardsScaleFactor));
        matrices.translate(-squash / (outwardsScaleFactor * 2.0), 0.0, -squash / (outwardsScaleFactor * 2.0));
        this.blockRenderManager.renderBlockAsEntity((BlockState)entity.liby$getBlockState().with(PlushBlock.RENDERING, true), matrices, vertexConsumers, light, overlay);
        data.setSquash(entity.modifySquash(data.getSquash()));
        matrices.pop();
    }
}
