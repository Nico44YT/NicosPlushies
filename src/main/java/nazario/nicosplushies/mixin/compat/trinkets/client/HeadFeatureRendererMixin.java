package nazario.nicosplushies.mixin.compat.trinkets.client;

import nazario.nicosplushies.block.custom.PlushBlock;
import nazario.nicosplushies.util.TrinketsHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLoader;
import net.minecraft.client.render.entity.model.ModelWithHead;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeadFeatureRenderer.class)
public abstract class HeadFeatureRendererMixin {
    @Unique private BlockRenderManager blockRenderManager;
    @Unique private EntityModel<?> contextModel;

    @Inject(method = "<init>(Lnet/minecraft/client/render/entity/feature/FeatureRendererContext;Lnet/minecraft/client/render/entity/model/EntityModelLoader;FFFLnet/minecraft/client/render/item/HeldItemRenderer;)V", at = @At("TAIL"))
    public void nicos_plushies$trinkets$init(FeatureRendererContext context, EntityModelLoader loader, float scaleX, float scaleY, float scaleZ, HeldItemRenderer heldItemRenderer, CallbackInfo ci) {
        if(!FabricLoader.getInstance().isModLoaded("trinkets")) return;
        blockRenderManager = MinecraftClient.getInstance().getBlockRenderManager();
        contextModel = context.getModel();
    }

    @Inject(method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V", at = @At("HEAD"))
    public void nicos_plushies$trinkets$render(MatrixStack matrices, VertexConsumerProvider vertexConsumerProvider, int i, LivingEntity livingEntity, float f, float g, float h, float j, float k, float l, CallbackInfo ci) {
        if(!FabricLoader.getInstance().isModLoaded("trinkets")) return;

        if(livingEntity instanceof PlayerEntity playerEntity) {
            TrinketsHelper.findAllEquippedBy(playerEntity).forEach(stack -> {
                if(stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof PlushBlock plushBlock) {
                    matrices.push();

                    ((ModelWithHead)contextModel).getHead().rotate(matrices);

                    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180));
                    matrices.translate(-0.375f, 0.5f, -0.375f);
                    matrices.scale(0.75f, 0.75f, 0.75f);


                    this.blockRenderManager.renderBlockAsEntity(
                            plushBlock.getDefaultState().with(PlushBlock.RENDERING, true),
                            matrices,
                            vertexConsumerProvider,
                            i,
                            0
                    );

                    matrices.pop();
                }
            });
        }


    }
}
