package com.lofodras.songbirds.client.model;

import com.lofodras.songbirds.Songbirds;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/*? if >= 1.21.2 {*/
import com.lofodras.songbirds.client.renderer.BirdRenderState;
import net.minecraft.client.model.EntityModel;
/*?} else {*/
/*import com.lofodras.songbirds.entity.KingfisherEntity;
import net.minecraft.client.model.HierarchicalModel;
*//*?}*/

public class KingfisherModel extends /*? if >= 1.21.2 {*/ EntityModel<BirdRenderState> /*?} else {*/ /*HierarchicalModel<KingfisherEntity> *//*?}*/ {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "kingfisher"), "main");

    private final ModelPart mainRoot;
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart beak;
    private final ModelPart tail;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart left_wing;
    private final ModelPart right_wing;

    public KingfisherModel(ModelPart mainRoot) {
        /*? if >= 1.21.2 {*/
        super(mainRoot);
        /*?}*/
        this.mainRoot = mainRoot;
        this.root = mainRoot.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.root.getChild("head");
        this.beak = this.head.getChild("beak");
        this.tail = this.root.getChild("tail");
        this.left_leg = mainRoot.getChild("left_leg");
        this.right_leg = mainRoot.getChild("right_leg");
        this.left_wing = mainRoot.getChild("left_wing");
        this.right_wing = mainRoot.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.0F, 0.0F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -1.0F, 0.6109F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -3.2F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, 1.5F, 0.1745F, 0.0F, 0.0F));
        PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(12, 16).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.7F, 2.0F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -0.5F, -2.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, -0.3491F, 0.0F, 0.0F));
        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(18, 4).addBox(-1.5F, 0.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 23.0F, -0.5F));
        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(12, 21).addBox(-0.5F, 0.0F, -0.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 23.0F, 0.0F));
        PartDefinition left_wing = partdefinition.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 15).addBox(-1.0F, -0.4F, -4.2F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 20.2F, 1.0F, 0.6109F, 0.0F, 0.0F));
        PartDefinition right_wing = partdefinition.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(14, 8).addBox(0.0F, -0.4F, -4.2F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 20.2F, 1.0F, 0.6109F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    /*? if >= 1.21.2 {*/
    @Override
    public void setupAnim(BirdRenderState state) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.mainRoot.yRot = Mth.PI;
        this.head.yRot -= state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.animate(state.idleAnimationState, KingfisherAnimations.idle, state.ageInTicks);
        this.animate(state.flyAnimationState, KingfisherAnimations.fly, state.ageInTicks);
        if (state.isBaby) {
            this.head.xScale = 1.4F;
            this.head.yScale = 1.4F;
            this.head.zScale = 1.4F;
        }
    }
    /*?} else {*/
    /*@Override
    public ModelPart root() {
        return this.mainRoot;
    }

    @Override
    public void setupAnim(KingfisherEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.mainRoot.yRot = Mth.PI;
        this.head.yRot -= netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD;
        this.animate(entity.idleAnimationState, KingfisherAnimations.idle, ageInTicks);
        this.animate(entity.flyAnimationState, KingfisherAnimations.fly, ageInTicks);
        if (entity.isBaby()) {
            this.head.xScale = 1.4F;
            this.head.yScale = 1.4F;
            this.head.zScale = 1.4F;
        }
    }
    *//*?}*/
}
