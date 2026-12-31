package io.github.misterslime.astralysis.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.misterslime.astralysis.Astralysis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.jspecify.annotations.NonNull;

public class MiniGolemEntityModel extends HumanoidModel<MiniGolemEntityRenderState> {
	private final ModelPart astralysisTransformation;
	private final ModelPart Waist;
	//private final ModelPart Head;
	//private final ModelPart TwinTails;
	private final ModelPart Left;
	private final ModelPart TipCOral;
	private final ModelPart miscCoral;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart Right;
	private final ModelPart TipCOral2;
	private final ModelPart Misc_Coral2;
	private final ModelPart bone2;
	//private final ModelPart rightArm;
	private final ModelPart Coral3;
	//private final ModelPart leftArm;
	private final ModelPart Coral2;
	//private final ModelPart body;
	private final ModelPart Tail;
	private final ModelPart Coral;
	//private final ModelPart left_leg;
	//private final ModelPart right_leg;

	public MiniGolemEntityModel(ModelPart root) {
		super(root);
		this.astralysisTransformation = root.getChild("astralysisTransformation");
		this.Waist = this.astralysisTransformation.getChild("Waist");
		//this.head = this.Waist.getChild("Head");
		//this.TwinTails = this.head.getChild("TwinTails");
		this.Left = this.hat.getChild("Left");
		this.TipCOral = this.Left.getChild("TipCOral");
		this.miscCoral = this.Left.getChild("miscCoral");
		this.bone = this.miscCoral.getChild("bone");
		this.bone3 = this.miscCoral.getChild("bone3");
		this.Right = this.hat.getChild("Right");
		this.TipCOral2 = this.Right.getChild("TipCOral2");
		this.Misc_Coral2 = this.Right.getChild("Misc_Coral2");
		this.bone2 = this.Misc_Coral2.getChild("bone2");
		//this.rightArm = this.Waist.getChild("rightArm");
		this.Coral3 = this.rightArm.getChild("Coral3");
		//this.leftArm = this.Waist.getChild("leftArm");
		this.Coral2 = this.leftArm.getChild("Coral2");
		//this.body = this.Waist.getChild("body");
		this.Tail = this.body.getChild("Tail");
		this.Coral = this.Tail.getChild("Coral");
		//this.left_leg = this.astralysisTransformation.getChild("left_leg");
		//this.right_leg = this.astralysisTransformation.getChild("right_leg");
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition astralysisTransformation = partdefinition.addOrReplaceChild("astralysisTransformation", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 1.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Waist = astralysisTransformation.addOrReplaceChild("Waist", CubeListBuilder.create(), PartPose.offset(-4.0F, -22.0F, 3.0F));

		PartDefinition Head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, -1.6552F, -0.1024F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition TwinTails = Head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0F, 0.0F));

		PartDefinition Left = TwinTails.addOrReplaceChild("Left", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -30.0937F, -0.5774F, 0.4422F, -0.158F, -0.0744F));

		PartDefinition cube_r2 = Left.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 47).addBox(-5.1312F, -11.8987F, -1.3434F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -7.0F, -8.0F, 1.8589F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Left.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(56, 52).addBox(-2.0F, -11.0F, -3.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -1.0F, 1.0F, 0.8117F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Left.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(14, 47).addBox(-6.4727F, -11.0972F, -1.4039F, 4.0F, 12.0F, 3.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(3.3414F, -3.7429F, -18.775F, 2.81F, 0.0F, 0.0F));

		PartDefinition TipCOral = Left.addOrReplaceChild("TipCOral", CubeListBuilder.create().texOffs(66, 20).addBox(0.0F, -1.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(24, 63).addBox(-3.0F, 0.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(18, 62).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 37).addBox(-2.0F, -1.0F, -1.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(42, 51).addBox(2.0F, -5.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(64, 49).addBox(2.0F, -3.0F, -1.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(38, 66).addBox(1.0F, -3.0F, -1.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(28, 47).addBox(1.0F, -7.0F, -1.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 66).addBox(-3.0F, -5.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1313F, 11.3569F, -21.5063F, -0.3491F, 0.0F, 0.0F));

		PartDefinition miscCoral = Left.addOrReplaceChild("miscCoral", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.8232F, -8.9089F, -9.0967F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r5 = miscCoral.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(62, 45).addBox(-8.4727F, -6.0972F, -1.4039F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 39).addBox(-7.4727F, -5.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1646F, 8.1647F, -7.3277F, -3.1241F, 0.0F, 0.0F));

		PartDefinition bone = miscCoral.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(66, 38).addBox(1.0F, -3.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 22).addBox(1.0F, -6.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(62, 47).addBox(0.0F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(26, 62).addBox(-1.0F, -5.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 24).addBox(-2.0F, -6.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.1768F, 0.5941F, 2.1044F));

		PartDefinition bone3 = miscCoral.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(1.4878F, 7.3788F, -4.2067F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(66, 10).addBox(-1.1313F, -8.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(62, 46).addBox(-0.1312F, -7.8987F, -1.3434F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(40, 66).addBox(-0.1312F, -9.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3354F, -5.96F, 5.8902F, 2.208F, 0.0F, 0.0F));

		PartDefinition Right = TwinTails.addOrReplaceChild("Right", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -30.0937F, -0.5774F, 0.4422F, 0.158F, 0.0744F));

		PartDefinition cube_r7 = Right.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(42, 52).addBox(1.1313F, -11.8987F, -1.3434F, 4.0F, 12.0F, 3.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-2.0F, -7.0F, -8.0F, 1.8589F, 0.0F, 0.0F));

		PartDefinition cube_r8 = Right.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 62).addBox(-2.0F, -11.0F, -3.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, 1.0F, 0.8117F, 0.0F, 0.0F));

		PartDefinition cube_r9 = Right.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(28, 51).addBox(2.4727F, -11.0972F, -1.4039F, 4.0F, 12.0F, 3.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(-3.3414F, -3.7429F, -18.775F, 2.81F, 0.0F, 0.0F));

		PartDefinition TipCOral2 = Right.addOrReplaceChild("TipCOral2", CubeListBuilder.create().texOffs(64, 47).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(64, 10).addBox(2.0F, 1.0F, -1.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(14, 62).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 26).addBox(1.0F, -1.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(24, 65).addBox(-3.0F, -6.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(26, 65).addBox(-3.0F, -3.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 40).addBox(-2.0F, -3.0F, -1.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(30, 47).addBox(-2.0F, -7.0F, -1.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(28, 66).addBox(2.0F, -5.0F, -1.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(62, 50).addBox(1.0F, -6.0F, -1.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1313F, 11.3569F, -21.5063F, -0.3491F, 0.0F, 0.0F));

		PartDefinition Misc_Coral2 = Right.addOrReplaceChild("Misc_Coral2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8232F, -8.9089F, -9.0967F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r10 = Misc_Coral2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(48, 67).addBox(9.4727F, -6.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 51).addBox(7.4727F, -6.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 50).addBox(6.4727F, -6.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 49).addBox(8.4727F, -5.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 48).addBox(6.4727F, -5.0972F, -1.4039F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1646F, 8.1647F, -7.3277F, -3.1241F, 0.0F, 0.0F));

		PartDefinition cube_r11 = Misc_Coral2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(66, 36).addBox(0.1312F, -8.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 47).addBox(-0.8688F, -9.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 46).addBox(-0.8688F, -8.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 45).addBox(-1.8688F, -8.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 44).addBox(-1.8688F, -7.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 43).addBox(-2.8688F, -9.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 42).addBox(-2.8688F, -7.8987F, -1.3434F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8232F, 1.4187F, 1.6835F, 2.208F, 0.0F, 0.0F));

		PartDefinition bone2 = Misc_Coral2.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(66, 41).addBox(-2.0F, -3.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 28).addBox(-2.0F, -5.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(30, 66).addBox(-1.0F, -3.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 30).addBox(0.0F, -4.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.1768F, 0.5941F, 2.1044F));

		PartDefinition rightArm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(32, 31).addBox(-3.0F, -2.0F, -3.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Coral3 = rightArm.addOrReplaceChild("Coral3", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(34, 66).addBox(-4.0F, 1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(42, 67).addBox(-3.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(64, 9).addBox(-4.0F, 9.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(44, 67).addBox(-4.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 34).addBox(-3.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(46, 67).addBox(-6.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(36, 66).addBox(-5.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -1.0F, -3.0F));

		PartDefinition leftArm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 11).addBox(0.0F, -2.0F, -3.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 0.0F, 0.0F));

		PartDefinition Coral2 = leftArm.addOrReplaceChild("Coral2", CubeListBuilder.create().texOffs(0, 0).addBox(6.0F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(66, 32).addBox(3.0F, 1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(26, 67).addBox(2.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(64, 8).addBox(2.0F, 6.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 63).addBox(3.0F, -2.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(24, 67).addBox(2.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(62, 51).addBox(5.0F, 0.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(40, 67).addBox(4.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(38, 67).addBox(4.0F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(32, 66).addBox(5.0F, -3.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.0F, -3.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(46, 11).addBox(-3.998F, -3.999F, -0.998F, 8.0F, 5.001F, 4.0F, new CubeDeformation(-0.002F)), PartPose.offset(4.0F, 9.0F, -4.0F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -6.0F, -1.0F, 8.0F, 7.001F, 4.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -5.001F, 0.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Tail = body.addOrReplaceChild("Tail", CubeListBuilder.create(), PartPose.offset(0.0F, 13.0F, 0.0F));

		PartDefinition cube_r13 = Tail.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(56, 0).addBox(-1.0F, -0.8874F, -7.1508F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, -16.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r14 = Tail.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 16).addBox(-1.0F, -0.1446F, -10.1842F, 3.0F, 3.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, -7.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r15 = Tail.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -10.0F, 5.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.0F, -2.0F, 1.0472F, 0.0F, 0.0F));

		PartDefinition Coral = Tail.addOrReplaceChild("Coral", CubeListBuilder.create(), PartPose.offset(0.0F, -14.0F, -2.0F));

		PartDefinition cube_r16 = Coral.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(62, 24).addBox(-4.0F, 0.1126F, -10.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 27).addBox(-4.0F, 0.1126F, -11.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 22).addBox(-4.0F, 0.1126F, -12.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 44).addBox(-3.0F, 0.1126F, -8.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 43).addBox(-3.0F, 0.1126F, -9.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 23).addBox(-2.0F, 0.1126F, -9.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 25).addBox(-2.0F, 0.1126F, -10.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 26).addBox(-2.0F, 0.1126F, -11.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 9).addBox(-2.0F, 0.1126F, -12.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 32).addBox(-1.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 31).addBox(0.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 33).addBox(-1.0F, 0.1126F, -2.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 35).addBox(-1.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 29).addBox(0.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 34).addBox(-1.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 30).addBox(0.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(22, 62).addBox(1.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 36).addBox(-1.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 21).addBox(1.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 37).addBox(-1.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 28).addBox(0.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 10).addBox(-5.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 39).addBox(-6.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(60, 8).addBox(-5.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(60, 9).addBox(-5.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 40).addBox(-7.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 38).addBox(-6.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(60, 10).addBox(-5.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 42).addBox(-6.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 20).addBox(-5.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(62, 41).addBox(-7.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 8).addBox(-5.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 13.0F, -14.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(46, 20).addBox(2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -11.0F, -1.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(46, 36).addBox(-6.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -11.0F, -1.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	/*@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Waist.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Left_Leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Right_Leg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}*/

	/*@Override
	public void setupAnim(@NonNull MiniGolemEntityRenderState state) {
		super.setupAnim(state);


		this.Head.xRot = state.xRot * -Mth.DEG_TO_RAD;
		this.Head.yRot = state.yRot * Mth.DEG_TO_RAD;
		float animationPos = state.walkAnimationPos;
		float animationSpeed = state.walkAnimationSpeed;
		this.rightArm.xRot = Mth.cos(animationPos * 0.6662F + (float) Math.PI) * 2.0F * animationSpeed * 0.5F / state.speedValue;
		this.leftArm.xRot = Mth.cos(animationPos * 0.6662F) * 2.0F * animationSpeed * 0.5F / state.speedValue;
		this.right_leg.xRot = Mth.cos(animationPos * 0.6662F) * 1.4F * animationSpeed / state.speedValue;
		this.left_leg.xRot = Mth.cos(animationPos * 0.6662F + (float) Math.PI) * 1.4F * animationSpeed / state.speedValue;

		HumanoidArm prioritizeArm;
		if (state.isUsingItem) {
			prioritizeArm = state.useItemHand.asArm(state.mainArm);
		} else {
			HumanoidArm offHandArm = InteractionHand.OFF_HAND.asArm(state.mainArm);
			prioritizeArm = state.getArmPose(offHandArm).isTwoHanded() ? state.mainArm : offHandArm;
		}

		if (prioritizeArm == HumanoidArm.RIGHT) {
			this.poseRightArm(state);
			if (!state.rightArmPose.affectsOffhandPose()) {
				this.poseLeftArm(state);
			}
		} else {
			this.poseLeftArm(state);
			if (!state.leftArmPose.affectsOffhandPose()) {
				this.poseRightArm(state);
			}
		}

		if (state.isCrouching) {
			this.body.xRot = 0.5F;
			this.rightArm.xRot += 0.4F;
			this.leftArm.xRot += 0.4F;
			this.right_leg.z += 4.0F;
			this.left_leg.z += 4.0F;
			this.Head.y += 4.2F;
			this.body.y += 3.2F;
			this.leftArm.y += 3.2F;
			this.rightArm.y += 3.2F;
		}

	}*/
}
