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
/*import com.lofodras.songbirds.entity.SparrowEntity;
import net.minecraft.client.model.HierarchicalModel;
*//*?}*/

public class SparrowModel extends /*? if >= 1.21.2 {*/ EntityModel<BirdRenderState> /*?} else {*/ /*HierarchicalModel<SparrowEntity> *//*?}*/ {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Songbirds.MOD_ID, "sparrow"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart beak;
    private final ModelPart tail;
    private final ModelPart right_leg;
    private final ModelPart left_leg;
    private final ModelPart right_wing;
    private final ModelPart left_wing;

    public SparrowModel(ModelPart root) {
        /*? if >= 1.21.2 {*/
        super(root);
        /*?}*/
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.head = this.root.getChild("head");
        this.beak = this.head.getChild("beak");
        this.tail = this.root.getChild("tail");
        this.right_leg = this.root.getChild("right_leg");
        this.left_leg = this.root.getChild("left_leg");
        this.right_wing = this.root.getChild("right_wing");
        this.left_wing = this.root.getChild("left_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.0F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -1.0F, 0.48F, 0.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 8).addBox(-1.5F, -2.2F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(11, 15).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -4.0F, 1.5F, 0.1745F, 0.0F, 0.0F));
        PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(20, 18).addBox(-0.5F, -0.5F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.7F, 2.0F));
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -0.5F, -2.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -2.0F));
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(20, 15).addBox(-0.5F, 1.0F, -0.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.0F, 0.0F));
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(16, 4).addBox(-1.5F, 1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -1.0F, -0.5F));
        PartDefinition right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(14, 8).addBox(0.0F, -0.4F, -4.2F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -3.8F, 1.0F, 0.6109F, 0.0F, 0.0F));
        PartDefinition left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 15).addBox(-1.0F, -0.4F, -4.2F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -3.8F, 1.0F, 0.6109F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    /*? if >= 1.21.2 {*/
    @Override
    public void setupAnim(BirdRenderState state) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.root.yRot = Mth.PI;
        this.head.yRot -= state.yRot * Mth.DEG_TO_RAD;
        this.head.xRot += state.xRot * Mth.DEG_TO_RAD;
        this.animate(state.idleAnimationState, SparrowAnimations.idle, state.ageInTicks);
        this.animate(state.flyAnimationState, SparrowAnimations.fly, state.ageInTicks);
        if (state.isBaby) {
            this.root().xScale = 0.5F;
            this.root().yScale = 0.5F;
            this.root().zScale = 0.5F;
            this.head.xScale = 1.4F;
            this.head.yScale = 1.4F;
            this.head.zScale = 1.4F;
        }
    }
    /*?} else {*/
    /*@Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(SparrowEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.root.yRot = Mth.PI;
        this.head.yRot -= netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD;
        this.animate(entity.idleAnimationState, SparrowAnimations.idle, ageInTicks);
        this.animate(entity.flyAnimationState, SparrowAnimations.fly, ageInTicks);
        if (entity.isBaby()) {
            this.root().xScale = 0.5F;
            this.root().yScale = 0.5F;
            this.root().zScale = 0.5F;
            this.head.xScale = 1.4F;
            this.head.yScale = 1.4F;
            this.head.zScale = 1.4F;
        }
    }
    *//*?}*/
}
