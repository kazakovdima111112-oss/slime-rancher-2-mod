package com.slimerancher2.item;

import com.slimerancher2.entity.SlimeRancherEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class VacpackItem extends Item {
    public VacpackItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        Vec3 look = player.getLookAngle();
        Vec3 eye = player.getEyePosition();

        if (player.isShiftKeyDown()) {
            // Pulse Wave: knock back nearby slimes & Tarrs!
            if (!level.isClientSide()) {
                AABB box = player.getBoundingBox().inflate(5.0);
                for (Entity e : level.getEntities(player, box)) {
                    Vec3 push = e.position().subtract(player.position()).normalize().scale(1.35);
                    e.setDeltaMovement(push.x, 0.45, push.z);
                }
                ((ServerLevel) level).sendParticles(ParticleTypes.SONIC_BOOM, eye.x + look.x * 2, eye.y + look.y * 2, eye.z + look.z * 2, 1, 0, 0, 0, 0);
                player.playSound(SoundEvents.BREEZE_WIND_CHARGE_BURST.value(), 1.0f, 1.2f);
            }
            return InteractionResult.SUCCESS;
        }

        // Vacuum Beam: pull items & slimes toward the player
        AABB beamBox = new AABB(eye, eye.add(look.scale(8.5))).inflate(2.2);
        List<Entity> targets = level.getEntities(player, beamBox, e -> e instanceof ItemEntity || e instanceof SlimeRancherEntity);

        for (Entity target : targets) {
            Vec3 pull = eye.subtract(target.position()).normalize().scale(0.55);
            target.setDeltaMovement(pull);
            if (!level.isClientSide() && target instanceof ItemEntity itemEntity && target.distanceTo(player) < 2.2) {
                if (player.getInventory().add(itemEntity.getItem())) {
                    player.displayClientMessage(Component.translatable("message.slimerancher2.vacpack.sucked", itemEntity.getItem().getHoverName()), true);
                    itemEntity.discard();
                }
            }
        }
        if (!level.isClientSide()) {
            ((ServerLevel) level).sendParticles(ParticleTypes.CLOUD, eye.x + look.x * 2.5, eye.y + look.y * 2.5, eye.z + look.z * 2.5, 4, 0.2, 0.2, 0.2, 0.02);
        }
        player.playSound(SoundEvents.ELYTRA_FLYING, 0.25f, 1.8f);
        return InteractionResult.SUCCESS;
    }
}
