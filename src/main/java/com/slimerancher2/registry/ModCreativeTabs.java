package com.slimerancher2.registry;

import com.slimerancher2.SlimeRancher2Mod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {
    public static CreativeModeTab MAIN_TAB;

    public static void register() {
        MAIN_TAB = Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, "main"),
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup.slimerancher2.main"))
                        .icon(() -> new ItemStack(ModItems.VACPACK))
                        .displayItems((ctx, entries) -> {
                            entries.accept(ModItems.VACPACK);
                            entries.accept(ModItems.SLIMEPEDIA);
                            entries.accept(ModItems.NEWBUCK_COIN);
                            ModItems.PLORTS.values().forEach(entries::accept);
                            ModItems.FOODS.values().forEach(entries::accept);
                            ModBlocks.BLOCKS.values().forEach(entries::accept);
                        })
                        .build()
        );
    }
}
