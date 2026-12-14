package com.slimerancher2.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.slimerancher2.SlimeRancher2Mod;
import com.slimerancher2.entity.SlimeRancherEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SlimeRancherRenderer extends MobRenderer<SlimeRancherEntity, SlimeRancherRenderState, SlimeRancherModel> {
    public static final ModelLayerLocation SLIME_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, "slime_rancher"), "main");

    public SlimeRancherRenderer(EntityRendererProvider.Context context) {
        super(context, new SlimeRancherModel(context.bakeLayer(SLIME_LAYER)), 0.45f);
    }

    @Override
    public SlimeRancherRenderState createRenderState() {
        return new SlimeRancherRenderState();
    }

    @Override
    public void extractRenderState(SlimeRancherEntity entity, SlimeRancherRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.species = entity.getSpecies();
        state.squish = entity.getSquish(partialTick);
        state.isLargo = entity.isLargo();
        state.isPetrified = entity.isPetrified();
    }

    @Override
    protected void scale(SlimeRancherRenderState state, PoseStack poseStack) {
        float s = state.isLargo ? 1.45f : 1.0f;
        poseStack.scale(s, s, s);
    }

    @Override
    public ResourceLocation getTextureLocation(SlimeRancherRenderState state) {
        return ResourceLocation.fromNamespaceAndPath(
                SlimeRancher2Mod.MOD_ID,
                "textures/entity/slime/" + state.species.getId() + ".png"
        );
    }
}
