package com.slimerancher2.block;

import com.slimerancher2.entity.SlimeSpecies;
import com.slimerancher2.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class PlortMarketBlock extends Block {
    public PlortMarketBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (id.getNamespace().equals("slimerancher2") && id.getPath().endsWith("_plort")) {
            if (!level.isClientSide()) {
                SlimeSpecies species = SlimeSpecies.byId(id.getPath().replace("_plort", ""));
                int count = stack.getCount();
                // Daily market multiplier (0.85x to 1.25x based on world day)
                long day = level.getDayTime() / 24000L;
                double mult = 0.85 + (((day * 31 + species.ordinal() * 17) % 40) / 100.0);
                int totalNewbucks = Math.max(1, (int) Math.round(species.getBasePlortValue() * mult * count));
                int coins = Math.max(1, totalNewbucks / 10);
                stack.shrink(count);
                player.getInventory().add(new ItemStack(ModItems.NEWBUCK_COIN, coins));
                player.displayClientMessage(Component.translatable("message.slimerancher2.market.sold", count, totalNewbucks), true);
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
            }
            return InteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }
}
