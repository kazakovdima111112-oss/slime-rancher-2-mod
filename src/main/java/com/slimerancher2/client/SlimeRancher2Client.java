package com.slimerancher2.client;

import com.slimerancher2.item.SlimepediaItem;
import com.slimerancher2.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.Minecraft;

public class SlimeRancher2Client implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(SlimeRancherRenderer.SLIME_LAYER, SlimeRancherModel::createBodyLayer);
        ModEntities.SLIME_ENTITIES.values().forEach(type ->
                EntityRendererRegistry.register(type, SlimeRancherRenderer::new));
        SlimepediaItem.clientOpenHook = () -> Minecraft.getInstance().setScreen(new SlimepediaScreen());
    }
}
