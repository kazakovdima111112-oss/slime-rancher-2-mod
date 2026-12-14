package com.slimerancher2.registry;

import com.slimerancher2.SlimeRancher2Mod;
import com.slimerancher2.block.PlortMarketBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModBlocks {
    public static final Map<String, Block> BLOCKS = new LinkedHashMap<>();

    public static void register() {
        BLOCKS.put("rainbow_grass_block", registerBlock("rainbow_grass_block", new Block(props("rainbow_grass_block").strength(1.5f))));
        BLOCKS.put("starlight_moss", registerBlock("starlight_moss", new Block(props("starlight_moss").strength(1.5f))));
        BLOCKS.put("ember_basalt", registerBlock("ember_basalt", new Block(props("ember_basalt").strength(1.5f))));
        BLOCKS.put("powderfall_stone", registerBlock("powderfall_stone", new Block(props("powderfall_stone").strength(1.5f))));
        BLOCKS.put("labyrinth_prism_stone", registerBlock("labyrinth_prism_stone", new Block(props("labyrinth_prism_stone").strength(1.5f))));
        BLOCKS.put("corral_wall", registerBlock("corral_wall", new Block(props("corral_wall").strength(1.5f))));
        BLOCKS.put("plort_market", registerBlock("plort_market", new PlortMarketBlock(props("plort_market").strength(2.5f))));
        BLOCKS.put("slime_garden", registerBlock("slime_garden", new Block(props("slime_garden").strength(1.5f))));
        BLOCKS.put("hen_coop", registerBlock("hen_coop", new Block(props("hen_coop").strength(1.5f))));
    }

    private static BlockBehaviour.Properties props(String name) {
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, name)));
    }

    private static Block registerBlock(String name, Block block) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, name);
        Block registered = Registry.register(BuiltInRegistries.BLOCK, id, block);
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(registered,
                new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix()));
        return registered;
    }
}
