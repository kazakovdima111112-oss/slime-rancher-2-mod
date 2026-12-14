package com.slimerancher2.client;

import com.slimerancher2.entity.SlimeSpecies;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class SlimeRancherRenderState extends LivingEntityRenderState {
    public SlimeSpecies species = SlimeSpecies.PINK;
    public float squish = 0.0f;
    public boolean isLargo = false;
    public boolean isPetrified = false;
}
