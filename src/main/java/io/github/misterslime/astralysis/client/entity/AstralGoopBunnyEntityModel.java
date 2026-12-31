package io.github.misterslime.astralysis.client.entity;

import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.effects.SpearAnimations;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.NonNull;

public class AstralGoopBunnyEntityModel extends HumanoidModel<AstralGoopBunnyEntityRenderState> {
	//private final ModelPart body;
	private final ModelPart Tail;
	private final ModelPart Coral;
	//private final ModelPart head;
	//private final ModelPart hat;
	private final ModelPart Left;
	private final ModelPart Coral5;
	private final ModelPart Tip2;
	private final ModelPart Sid2;
	private final ModelPart top2;
	private final ModelPart Right;
	private final ModelPart Coral4;
	private final ModelPart Tip;
	private final ModelPart Sid;
	private final ModelPart top;
	private final ModelPart Side;
	//private final ModelPart right_arm;
	private final ModelPart Coral7;
	private final ModelPart Coral8;
	//private final ModelPart left_arm;
	private final ModelPart Coral2;
	private final ModelPart Coral3;
	//private final ModelPart left_leg;
	//private final ModelPart right_leg;

	public AstralGoopBunnyEntityModel(ModelPart root) {
		super(root);
		//this.body = root.getChild("body");
		this.Tail = this.body.getChild("Tail");
		this.Coral = this.Tail.getChild("Coral");
		//this.head = root.getChild("head");
		//this.hat = this.head.getChild("hat");
		this.Left = this.hat.getChild("Left");
		this.Coral5 = this.Left.getChild("Coral5");
		this.Tip2 = this.Coral5.getChild("Tip2");
		this.Sid2 = this.Coral5.getChild("Sid2");
		this.top2 = this.Coral5.getChild("top2");
		this.Right = this.hat.getChild("Right");
		this.Coral4 = this.Right.getChild("Coral4");
		this.Tip = this.Coral4.getChild("Tip");
		this.Sid = this.Coral4.getChild("Sid");
		this.top = this.Coral4.getChild("top");
		this.Side = this.Coral4.getChild("Side");
		//this.right_arm = root.getChild("right_arm");
		this.Coral7 = this.rightArm.getChild("Coral7");
		this.Coral8 = this.rightArm.getChild("Coral8");
		//this.left_arm = root.getChild("left_arm");
		this.Coral2 = this.leftArm.getChild("Coral2");
		this.Coral3 = this.leftArm.getChild("Coral3");
		//this.left_leg = root.getChild("left_leg");
		//this.right_leg = root.getChild("right_leg");
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 56).addBox(-3.998F, -3.998F, -0.998F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-0.002F)), PartPose.offset(0.0F, 11.0F, 0.0F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(40, 31).addBox(-4.0F, -5.999F, -1.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.001F, -4.4811F, 0.332F, -0.4363F, 0.0F, 0.0F));

		PartDefinition Tail = body.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(39, 16).addBox(-1.0F, -12.0F, -13.0F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
			.texOffs(39, 0).addBox(0.0F, -11.0F, -26.0F, 4.0F, 3.0F, 13.0F, new CubeDeformation(0.0F))
			.texOffs(64, 31).addBox(1.0F, -9.0F, -33.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 13.0F, 1.0F));

		PartDefinition Coral = Tail.addOrReplaceChild("Coral", CubeListBuilder.create(), PartPose.offsetAndRotation(0.625F, -9.6451F, -33.5468F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Coral.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(66, 77).addBox(-4.0F, 0.1126F, -10.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(20, 66).addBox(-5.0F, 0.1126F, -11.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(20, 65).addBox(-5.0F, 0.1126F, -12.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 77).addBox(-4.0F, 0.1126F, -8.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 77).addBox(-4.0F, 0.1126F, -9.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 41).addBox(-3.0F, 0.1126F, -8.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 70).addBox(-3.0F, 0.1126F, -10.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 30).addBox(-3.0F, 0.1126F, -11.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 69).addBox(-2.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 71).addBox(-1.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 69).addBox(-2.0F, 0.1126F, -2.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 69).addBox(-2.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 71).addBox(-1.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 69).addBox(-2.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 71).addBox(-1.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 40).addBox(0.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 70).addBox(-2.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 39).addBox(0.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 70).addBox(-2.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 70).addBox(-1.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(30, 77).addBox(-5.0F, 0.1126F, -1.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 72).addBox(-6.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(34, 77).addBox(-5.0F, 0.1126F, -3.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(38, 77).addBox(-5.0F, 0.1126F, -4.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 72).addBox(-7.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 71).addBox(-6.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(42, 77).addBox(-5.0F, 0.1126F, -5.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 72).addBox(-6.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(46, 77).addBox(-5.0F, 0.1126F, -6.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 72).addBox(-7.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(26, 77).addBox(-5.0F, 0.1126F, -7.1508F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.375F, 1.1963F, 7.7572F, 0.0436F, 0.0F, 0.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.3448F, 4.8976F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 40).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 25.0F, 0.0F));

		PartDefinition Left = hat.addOrReplaceChild("Left", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, -30.0937F, -0.5774F, 0.4422F, -0.158F, -0.0744F));

		PartDefinition cube_r4 = Left.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(52, 74).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5916F, -4.7297F, -14.348F, -1.2217F, -0.1745F, -3.1416F));

		PartDefinition cube_r5 = Left.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(70, 0).addBox(-1.0F, 0.0F, -1.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4704F, -0.2834F, -2.3176F, -1.2217F, -0.1745F, -3.1416F));

		PartDefinition cube_r6 = Left.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(38, 62).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5498F, -8.8339F, -25.453F, -1.2217F, -0.1745F, -3.1416F));

		PartDefinition Coral5 = Left.addOrReplaceChild("Coral5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2538F, -8.1499F, -23.9495F, 0.0F, 0.3491F, 0.0F));

		PartDefinition Side_r1 = Coral5.addOrReplaceChild("Side_r1", CubeListBuilder.create().texOffs(76, 67).addBox(-2.0F, -23.0F, 7.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 66).addBox(3.0F, -23.0F, 5.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2972F, 30.42F, 12.8532F, -2.7925F, 0.1745F, 3.1416F));

		PartDefinition Tip2 = Coral5.addOrReplaceChild("Tip2", CubeListBuilder.create(), PartPose.offset(-4.2972F, 30.42F, 12.8532F));

		PartDefinition cube_r7 = Tip2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(76, 64).addBox(3.0F, -23.0F, 33.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 63).addBox(3.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 62).addBox(-2.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 61).addBox(-3.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 60).addBox(-3.0F, -23.0F, 35.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 59).addBox(-2.0F, -23.0F, 33.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 58).addBox(-2.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 57).addBox(3.0F, -23.0F, 35.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 56).addBox(4.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 55).addBox(4.0F, -23.0F, 32.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 54).addBox(5.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 53).addBox(5.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 52).addBox(4.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 51).addBox(3.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 50).addBox(3.0F, -23.0F, 30.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(24, 59).addBox(1.0F, -23.0F, 38.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
			.texOffs(14, 67).addBox(2.0F, -23.0F, 36.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(0, 20).addBox(2.0F, -23.0F, 24.0F, 0.0F, 0.0F, 20.0F, new CubeDeformation(0.0F))
			.texOffs(76, 49).addBox(0.0F, -23.0F, 38.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 68).addBox(0.0F, -23.0F, 37.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(32, 41).addBox(-1.0F, -23.0F, 36.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(52, 66).addBox(-1.0F, -23.0F, 38.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(14, 65).addBox(-2.0F, -23.0F, 39.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7925F, 0.1745F, 3.1416F));

		PartDefinition Sid2 = Coral5.addOrReplaceChild("Sid2", CubeListBuilder.create(), PartPose.offset(-4.2972F, 30.42F, 12.8532F));

		PartDefinition cube_r8 = Sid2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(66, 76).addBox(4.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(22, 77).addBox(4.0F, -23.0F, 14.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(30, 78).addBox(3.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(26, 78).addBox(5.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 65).addBox(3.0F, -23.0F, 13.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7925F, 0.1745F, 3.1416F));

		PartDefinition top2 = Coral5.addOrReplaceChild("top2", CubeListBuilder.create(), PartPose.offset(-2.7353F, 1.5417F, 9.7538F));

		PartDefinition cube_r9 = top2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(78, 77).addBox(-5.0F, -1.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 76).addBox(-6.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 75).addBox(-5.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 74).addBox(-4.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 78).addBox(-3.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 40).addBox(-4.0F, -1.0F, 3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 39).addBox(-3.0F, -1.0F, 2.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(20, 68).addBox(-3.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 30).addBox(-2.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 69).addBox(-1.0F, -1.0F, 2.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 68).addBox(-1.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.7563F, 0.3435F, 1.5077F));

		PartDefinition Right = hat.addOrReplaceChild("Right", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, -30.0937F, -0.5774F, 0.4422F, 0.158F, 0.0744F));

		PartDefinition cube_r10 = Right.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(70, 15).addBox(-3.0F, -1.0F, -1.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5498F, -8.8339F, -25.453F, -1.2217F, 0.1745F, 3.1416F));

		PartDefinition cube_r11 = Right.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 65).addBox(-3.0F, -1.0F, -2.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5323F, -5.6694F, -14.0112F, -1.2217F, 0.1745F, 3.1416F));

		PartDefinition cube_r12 = Right.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(24, 62).addBox(-3.0F, 0.0F, -1.0F, 4.0F, 12.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4704F, -0.2834F, -2.3176F, -1.2217F, 0.1745F, 3.1416F));

		PartDefinition Coral4 = Right.addOrReplaceChild("Coral4", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2538F, -8.1499F, -23.9495F, 0.0F, -0.3491F, 0.0F));

		PartDefinition Side_r2 = Coral4.addOrReplaceChild("Side_r2", CubeListBuilder.create().texOffs(76, 46).addBox(1.0F, -23.0F, 7.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 45).addBox(-4.0F, -23.0F, 5.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2972F, 30.42F, 12.8532F, -2.7925F, -0.1745F, -3.1416F));

		PartDefinition Tip = Coral4.addOrReplaceChild("Tip", CubeListBuilder.create(), PartPose.offset(4.2972F, 30.42F, 12.8532F));

		PartDefinition cube_r13 = Tip.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(74, 39).addBox(-4.0F, -23.0F, 33.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 30).addBox(-4.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 75).addBox(1.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 75).addBox(2.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(66, 75).addBox(2.0F, -23.0F, 35.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 75).addBox(1.0F, -23.0F, 33.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 75).addBox(1.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(56, 73).addBox(-4.0F, -23.0F, 35.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(66, 74).addBox(-5.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 40).addBox(-5.0F, -23.0F, 32.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 41).addBox(-6.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 74).addBox(-6.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 74).addBox(-5.0F, -23.0F, 34.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(70, 74).addBox(-4.0F, -23.0F, 31.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(74, 74).addBox(-4.0F, -23.0F, 30.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(24, 56).addBox(-2.0F, -23.0F, 38.0F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
			.texOffs(52, 64).addBox(-3.0F, -23.0F, 36.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(0, 0).addBox(-2.0F, -23.0F, 24.0F, 0.0F, 0.0F, 20.0F, new CubeDeformation(0.0F))
			.texOffs(52, 73).addBox(-1.0F, -23.0F, 38.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(64, 41).addBox(-2.0F, -23.0F, 37.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(32, 40).addBox(-2.0F, -23.0F, 36.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(64, 39).addBox(0.0F, -23.0F, 38.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F))
			.texOffs(52, 62).addBox(1.0F, -23.0F, 39.0F, 1.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7925F, -0.1745F, -3.1416F));

		PartDefinition Sid = Coral4.addOrReplaceChild("Sid", CubeListBuilder.create(), PartPose.offset(4.2972F, 30.42F, 12.8532F));

		PartDefinition cube_r14 = Sid.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(18, 76).addBox(-5.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 77).addBox(-5.0F, -23.0F, 14.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(18, 78).addBox(-4.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 78).addBox(-6.0F, -23.0F, 12.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(14, 76).addBox(-4.0F, -23.0F, 13.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.7925F, -0.1745F, -3.1416F));

		PartDefinition top = Coral4.addOrReplaceChild("top", CubeListBuilder.create(), PartPose.offset(2.7353F, 1.5417F, 9.7538F));

		PartDefinition cube_r15 = top.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(70, 78).addBox(4.0F, -1.0F, -1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(66, 78).addBox(5.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(46, 78).addBox(4.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(42, 78).addBox(3.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(78, 41).addBox(2.0F, -1.0F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(38, 78).addBox(3.0F, -1.0F, 3.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(34, 78).addBox(2.0F, -1.0F, 2.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(20, 67).addBox(2.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(22, 78).addBox(1.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 48).addBox(0.0F, -1.0F, 2.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
			.texOffs(76, 47).addBox(0.0F, -1.0F, 1.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.7563F, -0.3435F, -1.5077F));

		PartDefinition Side = Coral4.addOrReplaceChild("Side", CubeListBuilder.create(), PartPose.offset(4.2972F, 30.42F, 12.8532F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(46, 42).addBox(-3.0F, -2.0F, -3.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 3.0F, 4.0F));

		PartDefinition Coral7 = right_arm.addOrReplaceChild("Coral7", CubeListBuilder.create().texOffs(58, 65).addBox(-3.0F, -3.0F, 0.999F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 73).addBox(-5.0F, -4.0F, 0.999F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(28, 79).addBox(-2.0F, -1.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 75).addBox(-3.0F, 0.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(30, 79).addBox(-2.0F, 0.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(76, 72).addBox(-6.0F, -1.0F, 0.999F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(32, 79).addBox(-4.0F, -2.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(0, 0).addBox(-7.0F, -1.0F, 0.999F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(76, 73).addBox(-3.0F, 5.0F, 0.999F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -1.0F, -4.0F));

		PartDefinition Coral8 = right_arm.addOrReplaceChild("Coral8", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(36, 79).addBox(-7.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(38, 79).addBox(-6.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(14, 79).addBox(-5.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(74, 76).addBox(-7.0F, 9.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -1.0F, -3.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 42).addBox(0.0F, -2.0F, -3.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 3.0F, 4.0F));

		PartDefinition Coral2 = left_arm.addOrReplaceChild("Coral2", CubeListBuilder.create().texOffs(0, 0).addBox(5.0F, -1.0F, 0.999F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 79).addBox(1.0F, 0.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(18, 73).addBox(1.0F, 5.0F, 0.999F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(58, 62).addBox(2.0F, -3.0F, 0.999F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(58, 68).addBox(1.0F, -1.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(14, 73).addBox(4.0F, -1.0F, 0.999F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(24, 79).addBox(3.0F, -2.0F, 0.999F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(22, 69).addBox(4.0F, -4.0F, 0.999F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.0F, -4.0F));

		PartDefinition Coral3 = left_arm.addOrReplaceChild("Coral3", CubeListBuilder.create().texOffs(0, 0).addBox(1.0F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(42, 79).addBox(5.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(14, 77).addBox(5.0F, 9.0F, 0.0F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
			.texOffs(16, 79).addBox(4.0F, -1.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -1.0F, -3.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(60, 42).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 13.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(60, 58).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 13.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NonNull AstralGoopBunnyEntityRenderState state) {
		this.resetPose();

		float swimAmount = state.swimAmount;
		this.head.xRot = state.xRot * (float) -(Math.PI / 180.0);
		this.head.yRot = state.yRot * (float) (Math.PI / 180.0);
		if (state.isFallFlying) {
			this.head.xRot = (float) (-Math.PI / 4);
		}

		float animationPos = state.walkAnimationPos;
		float animationSpeed = state.walkAnimationSpeed;
		this.rightArm.xRot = Mth.cos(animationPos * 0.6662F + (float) Math.PI) * 2.0F * animationSpeed * 0.5F / state.speedValue;
		this.leftArm.xRot = Mth.cos(animationPos * 0.6662F) * 2.0F * animationSpeed * 0.5F / state.speedValue;
		this.rightLeg.xRot = Mth.cos(animationPos * 0.6662F) * 1.4F * animationSpeed / state.speedValue;
		this.leftLeg.xRot = Mth.cos(animationPos * 0.6662F + (float) Math.PI) * 1.4F * animationSpeed / state.speedValue;
		this.rightLeg.yRot = 0.005F;
		this.leftLeg.yRot = -0.005F;
		this.rightLeg.zRot = 0.005F;
		this.leftLeg.zRot = -0.005F;
		if (state.isPassenger) {
			this.rightArm.xRot += (float) (-Math.PI / 5);
			this.leftArm.xRot += (float) (-Math.PI / 5);
			this.rightLeg.xRot = -1.4137167F;
			this.rightLeg.yRot = (float) (Math.PI / 10);
			this.rightLeg.zRot = 0.07853982F;
			this.leftLeg.xRot = -1.4137167F;
			this.leftLeg.yRot = (float) (-Math.PI / 10);
			this.leftLeg.zRot = -0.07853982F;
		}

		HumanoidArm prioritizeArm;
		if (state.isUsingItem) {
			prioritizeArm = state.useItemHand.asArm(state.mainArm);
		} else {
			HumanoidArm offHandArm = InteractionHand.OFF_HAND.asArm(state.mainArm);
			prioritizeArm = state.getArmPose(offHandArm).isTwoHanded() ? state.mainArm : offHandArm;
		}

		// flipped because the model is flipped
		if (prioritizeArm == HumanoidArm.LEFT) {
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

		this.setupAttackAnimation(state);
		if (state.isCrouching) {
			this.body.xRot = -0.5F;
			this.rightArm.xRot -= 0.4F;
			this.leftArm.xRot -= 0.4F;
			this.rightLeg.z -= 4.0F;
			this.leftLeg.z -= 4.0F;
			this.head.y += 4.2F;
			this.body.y += 2.2F;
			this.body.z -= 4.2F;
			this.leftArm.y += 3.2F;
			this.rightArm.y += 3.2F;
		}

		if (state.rightArmPose != HumanoidModel.ArmPose.SPYGLASS) {
			AnimationUtils.bobModelPart(this.rightArm, state.ageInTicks, 1.0F);
		}

		if (state.leftArmPose != HumanoidModel.ArmPose.SPYGLASS) {
			AnimationUtils.bobModelPart(this.leftArm, state.ageInTicks, -1.0F);
		}

		if (swimAmount > 0.0F) {
			this.setupSwimAnimation(state, animationPos, swimAmount);
		}
	}

	private void poseRightArm(final AstralGoopBunnyEntityRenderState state) {
		switch (state.rightArmPose) {
			case EMPTY:
				this.rightArm.yRot = 0.0F;
				break;
			case ITEM:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - (float) (Math.PI / 10);
				this.rightArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.poseBlockingArm(this.rightArm, true);
				break;
			case BOW_AND_ARROW:
				this.rightArm.yRot = -0.1F + this.head.yRot;
				this.leftArm.yRot = 0.1F + this.head.yRot + 0.4F;
				this.rightArm.xRot = (float) (-Math.PI / 2) + this.head.xRot;
				this.leftArm.xRot = (float) (-Math.PI / 2) + this.head.xRot;
				break;
			case THROW_TRIDENT:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - (float) Math.PI;
				this.rightArm.yRot = 0.0F;
				break;
			case CROSSBOW_CHARGE:
				AnimationUtils.animateCrossbowCharge(this.rightArm, this.leftArm, state.maxCrossbowChargeDuration, state.ticksUsingItem, true);
				break;
			case CROSSBOW_HOLD:
				AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, true);
				break;
			case SPYGLASS:
				this.rightArm.xRot = Math.clamp(this.head.xRot - 1.9198622F - (state.isCrouching ? (float) (Math.PI / 12) : 0.0F), -2.4F, 3.3F);
				this.rightArm.yRot = this.head.yRot - (float) (Math.PI / 12);
				break;
			case TOOT_HORN:
				this.rightArm.xRot = Math.clamp(this.head.xRot, -1.2F, 1.2F) - 1.4835298F;
				this.rightArm.yRot = this.head.yRot - (float) (Math.PI / 6);
				break;
			case BRUSH:
				this.rightArm.xRot = this.rightArm.xRot * 0.5F - (float) (Math.PI / 5);
				this.rightArm.yRot = 0.0F;
				break;
			case SPEAR:
				SpearAnimations.thirdPersonHandUse(this.rightArm, this.head, HumanoidArm.RIGHT, state.getUseItemStackForArm(HumanoidArm.RIGHT), state);
		}
	}

	private void poseLeftArm(final AstralGoopBunnyEntityRenderState state) {
		switch (state.leftArmPose) {
			case EMPTY:
				this.leftArm.yRot = 0.0F;
				break;
			case ITEM:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - (float) (Math.PI / 10);
				this.leftArm.yRot = 0.0F;
				break;
			case BLOCK:
				this.poseBlockingArm(this.leftArm, false);
				break;
			case BOW_AND_ARROW:
				this.rightArm.yRot = -0.1F + this.head.yRot - 0.4F;
				this.leftArm.yRot = 0.1F + this.head.yRot;
				this.rightArm.xRot = (float) (-Math.PI / 2) + this.head.xRot;
				this.leftArm.xRot = (float) (-Math.PI / 2) + this.head.xRot;
				break;
			case THROW_TRIDENT:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - (float) Math.PI;
				this.leftArm.yRot = 0.0F;
				break;
			case CROSSBOW_CHARGE:
				AnimationUtils.animateCrossbowCharge(this.rightArm, this.leftArm, state.maxCrossbowChargeDuration, state.ticksUsingItem, false);
				break;
			case CROSSBOW_HOLD:
				AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, false);
				break;
			case SPYGLASS:
				this.leftArm.xRot = Math.clamp(this.head.xRot - 1.9198622F - (state.isCrouching ? (float) (Math.PI / 12) : 0.0F), -2.4F, 3.3F);
				this.leftArm.yRot = this.head.yRot + (float) (Math.PI / 12);
				break;
			case TOOT_HORN:
				this.leftArm.xRot = Math.clamp(this.head.xRot, -1.2F, 1.2F) - 1.4835298F;
				this.leftArm.yRot = this.head.yRot + (float) (Math.PI / 6);
				break;
			case BRUSH:
				this.leftArm.xRot = this.leftArm.xRot * 0.5F - (float) (Math.PI / 5);
				this.leftArm.yRot = 0.0F;
				break;
			case SPEAR:
				SpearAnimations.thirdPersonHandUse(this.leftArm, this.head, HumanoidArm.LEFT, state.getUseItemStackForArm(HumanoidArm.LEFT), state);
		}
	}

	private void poseBlockingArm(final ModelPart arm, final boolean right) {
		arm.xRot = arm.xRot * 0.5F - 0.9424779F + Math.clamp(this.head.xRot, (float) (-Math.PI * 4.0 / 9.0), 0.43633232F);
		arm.yRot = (right ? -30.0F : 30.0F) * (float) (Math.PI / 180.0) + Math.clamp(this.head.yRot, (float) (-Math.PI / 6), (float) (Math.PI / 6));
	}

	protected void setupAttackAnimation(final AstralGoopBunnyEntityRenderState state) {
		float swingAnimation = state.swingAnimation;
		LivingEntity.SwingDescription swing = state.currentSwing;
		if (!(swingAnimation <= 0.0F) && swing != null) {
			HumanoidArm swingArm = swing.hand().asArm(state.mainArm);
			this.body.yRot = Mth.sin(Mth.sqrt(swingAnimation) * (float) (Math.PI * 2)) * 0.2F;
			if (swingArm == HumanoidArm.LEFT) {
				this.body.yRot *= -1.0F;
			}

			float ageScale = state.ageScale;
			this.rightArm.z = Mth.sin(this.body.yRot) * 5.0F * ageScale;
			this.rightArm.x = -Mth.cos(this.body.yRot) * 5.0F * ageScale;
			this.leftArm.z = -Mth.sin(this.body.yRot) * 5.0F * ageScale;
			this.leftArm.x = Mth.cos(this.body.yRot) * 5.0F * ageScale;
			this.rightArm.yRot = this.rightArm.yRot + this.body.yRot;
			this.leftArm.yRot = this.leftArm.yRot + this.body.yRot;
			this.leftArm.xRot = this.leftArm.xRot + this.body.yRot;
			switch (swing.animation().type()) {
				case WHACK:
					float aa = Mth.sin(Ease.outQuart(swingAnimation) * (float) Math.PI);
					float bb = Mth.sin(swingAnimation * (float) Math.PI) * -(this.head.xRot - 0.7F) * 0.75F;
					ModelPart attackArm = this.getArm(swingArm);
					attackArm.xRot -= aa * 1.2F + bb;
					attackArm.yRot = attackArm.yRot + this.body.yRot * 2.0F;
					attackArm.zRot = attackArm.zRot + Mth.sin(swingAnimation * (float) Math.PI) * -0.4F;
				case NONE:
				default:
					break;
				case STAB:
					SpearAnimations.thirdPersonAttackHand(this, swingAnimation, swingArm);
			}
		}
	}

}
