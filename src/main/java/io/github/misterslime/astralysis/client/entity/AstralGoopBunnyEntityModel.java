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
	private final ModelPart tail;
	//private final ModelPart head;
	//private final ModelPart hat;
	private final ModelPart Right;
	private final ModelPart Left;
	//private final ModelPart right_arm;
	//private final ModelPart left_arm;
	//private final ModelPart left_leg;
	//private final ModelPart right_leg;

	public AstralGoopBunnyEntityModel(ModelPart root) {
		super(root);

		//this.body = root.getChild("body");
		this.tail = this.body.getChild("tail");
		//this.head = root.getChild("head");
		//this.hat = this.head.getChild("hat");
		this.Right = this.hat.getChild("Right");
		this.Left = this.hat.getChild("Left");
		//this.right_arm = root.getChild("right_arm");
		//this.left_arm = root.getChild("left_arm");
		//this.left_leg = root.getChild("left_leg");
		//this.right_leg = root.getChild("right_leg");
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(66, 20).addBox(-4.0F, -1.0F, -1.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-0.001F)), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(64, 63).addBox(-4.0F, -7.4226F, -1.9063F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2678F, 1.2811F, 0.4363F, 0.0F, 0.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, -1.0F, 1.0F, 6.0F, 4.0F, 11.0F, new CubeDeformation(0.0F))
			.texOffs(0, 0).addBox(-2.0F, 0.0F, 12.0F, 4.0F, 3.0F, 13.0F, new CubeDeformation(0.0F))
			.texOffs(0, 77).addBox(-1.0F, 2.0F, 25.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
			.texOffs(64, 30).addBox(-3.0F, 3.0F, 25.0F, 6.0F, 0.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 2.0F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 31).addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -3.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, -6.7322F, -3.2811F));

		PartDefinition Right = hat.addOrReplaceChild("Right", CubeListBuilder.create().texOffs(86, 34).addBox(-4.2F, 1.9F, -45.3F, 10.0F, 0.0F, 13.0F, new CubeDeformation(0.0F))
			.texOffs(32, 31).addBox(-2.2F, -1.1F, -13.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(34, 15).addBox(-2.2F, -1.1F, -25.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(0, 47).addBox(-2.2F, -1.1F, -37.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(80, 8).addBox(-2.2F, -7.1F, -13.3F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.2F, -0.1678F, 1.5811F));

		PartDefinition Left = hat.addOrReplaceChild("Left", CubeListBuilder.create().texOffs(68, 50).addBox(-5.8F, 1.9F, -45.3F, 10.0F, 0.0F, 13.0F, new CubeDeformation(0.0F))
			.texOffs(32, 61).addBox(-1.8F, -1.1F, -37.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(34, 0).addBox(-1.8F, -1.1F, -13.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(32, 46).addBox(-1.8F, -1.1F, -25.3F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
			.texOffs(80, 0).addBox(-1.8F, -7.1F, -13.3F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.2F, -0.1678F, 1.5811F));

		PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(66, 0).addBox(-2.25F, -1.5F, -2.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
			.texOffs(89, 68).addBox(-7.25F, -5.5F, 2.0F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.75F, 2.5F, -1.0F));

		PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(64, 74).addBox(-0.75F, -1.5F, -2.0F, 3.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
			.texOffs(89, 79).addBox(-0.75F, -5.5F, 2.0F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(4.75F, 2.5F, -1.0F));

		PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(32, 76).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 13.0F, 0.0F));

		PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(48, 76).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 13.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(@NonNull AstralGoopBunnyEntityRenderState state) {
		super.setupAnim(state);

		// unflip the head
		this.head.yRot += (float) (Math.PI);
		this.head.xRot = state.xRot * (float) -(Math.PI / 180.0);
		if (state.isFallFlying) {
			this.head.xRot = (float) (-Math.PI / 4);
		}

		// move the body to a more sensible crouching position when crouching
		if (state.isCrouching) {
			this.body.y -= 1.0F;
			this.body.z += 3.2F;
		}
	}
}
