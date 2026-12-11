package com.lofodras.songbirds.client.renderer;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.RobinModel;
import com.lofodras.songbirds.entity.RobinEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/*? if <1.21.2 {*/
/*import net.minecraft.client.renderer.MultiBufferSource;
 *//*?}*/

public class RobinRenderer extends /*? if <1.21.2 {*/ /*MobRenderer<RobinEntity, RobinModel> *//*?} else {*/ MobRenderer<RobinEntity, BirdRenderState, RobinModel> /*?}*/ {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/robin.png");

    public RobinRenderer(EntityRendererProvider.Context context) {
        super(context, new RobinModel(context.bakeLayer(RobinModel.LAYER_LOCATION)), 0.25F);
    }

    /*? if <1.21.2 {*/
    /*@Override
    public ResourceLocation getTextureLocation(RobinEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(RobinEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.isBaby()) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
            this.shadowRadius = 0.125F;
        } else {
            this.shadowRadius = 0.25F;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
    *//*?} else {*/
    @Override
    public BirdRenderState createRenderState() {
        return new BirdRenderState();
    }

    @Override
    public void extractRenderState(RobinEntity entity, BirdRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.flyAnimationState.copyFrom(entity.flyAnimationState);
    }

    @Override
    public ResourceLocation getTextureLocation(BirdRenderState state) {
        return TEXTURE;
    }

    @Override
    protected void scale(BirdRenderState state, PoseStack poseStack) {
        if (state.isBaby) {
            poseStack.scale(0.5F, 0.5F, 0.5F);
            this.shadowRadius = 0.125F;
        } else {
            this.shadowRadius = 0.25F;
        }
    }
    /*?}*/
}
