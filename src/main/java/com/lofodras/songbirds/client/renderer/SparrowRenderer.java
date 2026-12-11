package com.lofodras.songbirds.client.renderer;

import com.lofodras.songbirds.Songbirds;
import com.lofodras.songbirds.client.model.SparrowModel;
import com.lofodras.songbirds.entity.SparrowEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/*? if <1.21.2 {*/
/*import net.minecraft.client.renderer.MultiBufferSource;
 *//*?}*/

public class SparrowRenderer extends /*? if <1.21.2 {*/ /*MobRenderer<SparrowEntity, SparrowModel> *//*?} else {*/ MobRenderer<SparrowEntity, BirdRenderState, SparrowModel> /*?}*/ {
    private static final ResourceLocation MALE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/sparrow.png");
    private static final ResourceLocation FEMALE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "textures/entity/sparrow_female.png");

    public SparrowRenderer(EntityRendererProvider.Context context) {
        super(context, new SparrowModel(context.bakeLayer(SparrowModel.LAYER_LOCATION)), 0.25F);
    }

    /*? if <1.21.2 {*/
    /*@Override
    public ResourceLocation getTextureLocation(SparrowEntity entity) {
        return entity.getVariant() == 1 ? FEMALE_TEXTURE : MALE_TEXTURE;
    }

    @Override
    public void render(SparrowEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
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
    public void extractRenderState(SparrowEntity entity, BirdRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.flyAnimationState.copyFrom(entity.flyAnimationState);
        state.variant = entity.getVariant();
    }

    @Override
    public ResourceLocation getTextureLocation(BirdRenderState state) {
        return state.variant == 1 ? FEMALE_TEXTURE : MALE_TEXTURE;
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
