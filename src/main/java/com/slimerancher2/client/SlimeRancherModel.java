package com.slimerancher2.client;

import com.slimerancher2.entity.SlimeSpecies;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class SlimeRancherModel extends EntityModel<SlimeRancherRenderState> {
    private final ModelPart root;
    private final ModelPart bodyGroup;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart dervishRing;
    private final ModelPart twinOrbs;
    private final ModelPart lureStalk;

    // Feature parts toggled per species
    private final ModelPart bunnyEars, catEars, wingsGroup, rockSpikes, crystalSpikes,
            saberFangs, tangleFlower, sloomberHalo, fireCrown, luckyCoin;

    public SlimeRancherModel(ModelPart root) {
        super(root);
        this.root = root;
        this.bodyGroup = root.getChild("body_group");
        this.bunnyEars = bodyGroup.getChild("bunny_ears");
        this.catEars = bodyGroup.getChild("cat_ears");
        this.wingsGroup = bodyGroup.getChild("wings_group");
        this.leftWing = wingsGroup.getChild("left_wing");
        this.rightWing = wingsGroup.getChild("right_wing");
        this.dervishRing = bodyGroup.getChild("dervish_ring");
        this.twinOrbs = bodyGroup.getChild("twin_orbs");
        this.lureStalk = bodyGroup.getChild("lure_stalk");
        this.rockSpikes = bodyGroup.getChild("rock_spikes");
        this.crystalSpikes = bodyGroup.getChild("crystal_spikes");
        this.saberFangs = bodyGroup.getChild("saber_fangs");
        this.tangleFlower = bodyGroup.getChild("tangle_flower");
        this.sloomberHalo = bodyGroup.getChild("sloomber_halo");
        this.fireCrown = bodyGroup.getChild("fire_crown");
        this.luckyCoin = bodyGroup.getChild("lucky_coin");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Multi-layer rounded SR2 slime body (core + upper dome + lower squish + face cheek)
        PartDefinition body = root.addOrReplaceChild("body_group",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0f, -9.0f, -5.0f, 10.0f, 9.0f, 10.0f)
                        .texOffs(0, 19).addBox(-4.0f, -10.2f, -4.0f, 8.0f, 1.5f, 8.0f)
                        .texOffs(0, 29).addBox(-4.5f, -0.5f, -4.5f, 9.0f, 1.0f, 9.0f)
                        .texOffs(32, 0).addBox(-4.0f, -8.0f, -5.4f, 8.0f, 7.0f, 0.8f),
                PartPose.offset(0.0f, 24.0f, 0.0f));

        body.addOrReplaceChild("bunny_ears",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-4.0f, -16.5f, -1.0f, 2.5f, 6.5f, 2.0f)
                        .texOffs(36, 36).addBox(1.5f, -16.5f, -1.0f, 2.5f, 6.5f, 2.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("cat_ears",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-4.5f, -13.0f, -1.5f, 3.0f, 3.5f, 2.5f)
                        .texOffs(36, 36).addBox(1.5f, -13.0f, -1.5f, 3.0f, 3.5f, 2.5f),
                PartPose.ZERO);

        PartDefinition wings = body.addOrReplaceChild("wings_group", CubeListBuilder.create(), PartPose.ZERO);
        wings.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(36, 36).addBox(-4.0f, -3.0f, 0.0f, 4.0f, 6.0f, 1.0f),
                PartPose.offset(-5.0f, -6.0f, 2.0f));
        wings.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(36, 36).addBox(0.0f, -3.0f, 0.0f, 4.0f, 6.0f, 1.0f),
                PartPose.offset(5.0f, -6.0f, 2.0f));

        body.addOrReplaceChild("dervish_ring",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-7.5f, -5.0f, -7.5f, 15.0f, 1.0f, 1.5f)
                        .texOffs(36, 36).addBox(-7.5f, -5.0f, 6.0f, 15.0f, 1.0f, 1.5f),
                PartPose.rotation(0.25f, 0.0f, 0.2f));

        body.addOrReplaceChild("twin_orbs",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-7.5f, -7.0f, -1.5f, 2.5f, 2.5f, 2.5f)
                        .texOffs(36, 36).addBox(5.0f, -7.0f, -1.5f, 2.5f, 2.5f, 2.5f),
                PartPose.ZERO);

        body.addOrReplaceChild("lure_stalk",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-0.5f, -14.0f, -4.0f, 1.0f, 4.5f, 1.5f)
                        .texOffs(42, 42).addBox(-1.5f, -15.5f, -6.5f, 3.0f, 3.0f, 3.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("rock_spikes",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-1.5f, -14.0f, -1.5f, 3.0f, 4.0f, 3.0f)
                        .texOffs(36, 36).addBox(-6.5f, -7.5f, -1.5f, 2.0f, 3.0f, 3.0f)
                        .texOffs(36, 36).addBox(4.5f, -7.5f, -1.5f, 2.0f, 3.0f, 3.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("crystal_spikes",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-1.0f, -15.5f, -1.0f, 2.0f, 5.5f, 2.0f)
                        .texOffs(36, 36).addBox(-6.5f, -9.0f, -1.0f, 2.0f, 4.5f, 2.0f)
                        .texOffs(36, 36).addBox(4.5f, -9.0f, -1.0f, 2.0f, 4.5f, 2.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("saber_fangs",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-3.0f, -3.5f, -6.0f, 1.0f, 3.0f, 1.0f)
                        .texOffs(36, 36).addBox(2.0f, -3.5f, -6.0f, 1.0f, 3.0f, 1.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("tangle_flower",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-3.5f, -12.0f, -3.5f, 7.0f, 1.5f, 7.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("sloomber_halo",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-3.5f, -13.5f, -1.0f, 7.0f, 1.5f, 2.0f),
                PartPose.ZERO);

        body.addOrReplaceChild("fire_crown",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-3.0f, -13.5f, -3.0f, 6.0f, 3.5f, 6.0f, new CubeDeformation(-0.2f)),
                PartPose.ZERO);

        body.addOrReplaceChild("lucky_coin",
                CubeListBuilder.create()
                        .texOffs(36, 36).addBox(-1.5f, -9.5f, -5.8f, 3.0f, 3.0f, 1.0f),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(SlimeRancherRenderState state) {
        super.setupAnim(state);
        SlimeSpecies sp = state.species;

        // Toggle species-specific 3D attachments
        bunnyEars.visible = sp.hasFeature("bunny_ears");
        catEars.visible = sp.hasFeature("cat_ears") || sp.hasFeature("bat_ears") || sp.hasFeature("raccoon_ears");
        wingsGroup.visible = sp.hasFeature("phosphor_wings") || sp.hasFeature("bat_wings") || sp.hasFeature("butterfly_wings");
        dervishRing.visible = sp.hasFeature("dervish_ring");
        twinOrbs.visible = sp.hasFeature("twin_orbs");
        lureStalk.visible = sp.hasFeature("angler_lure");
        rockSpikes.visible = sp.hasFeature("rock_spikes");
        crystalSpikes.visible = sp.hasFeature("crystal_spikes") || sp.hasFeature("tarr_spikes");
        saberFangs.visible = sp.hasFeature("saber_fangs") || sp.hasFeature("fangs");
        tangleFlower.visible = sp.hasFeature("tangle_flower");
        sloomberHalo.visible = sp.hasFeature("sloomber_halo");
        fireCrown.visible = sp.hasFeature("fire_crown") || sp.hasFeature("hyper_crest");
        luckyCoin.visible = sp.hasFeature("lucky_coin");

        // SR2 Squash & Stretch bounce physics
        float squish = state.squish;
        float yScale = 1.0f + squish;
        float xzScale = 1.0f - squish * 0.5f;
        bodyGroup.xScale = xzScale;
        bodyGroup.yScale = yScale;
        bodyGroup.zScale = xzScale;

        // Wing flapping
        float flap = Mth.sin(state.ageInTicks * 0.45f) * 0.45f;
        leftWing.yRot = -0.35f + flap;
        rightWing.yRot = 0.35f - flap;

        // Continuous Dervish ring & Twin orb rotation
        dervishRing.yRot = state.ageInTicks * 0.14f;
        twinOrbs.yRot = state.ageInTicks * 0.08f;
        lureStalk.xRot = Mth.sin(state.ageInTicks * 0.15f) * 0.12f;
    }
}
