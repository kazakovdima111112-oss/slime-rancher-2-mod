package com.slimerancher2.registry;

import com.slimerancher2.SlimeRancher2Mod;
import com.slimerancher2.entity.SlimeFoodCategory;
import com.slimerancher2.entity.SlimeSpecies;
import com.slimerancher2.item.SlimepediaItem;
import com.slimerancher2.item.VacpackItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class ModItems {
    public static final Map<SlimeSpecies, Item> PLORTS = new EnumMap<>(SlimeSpecies.class);
    public static final Map<String, Item> FOODS = new HashMap<>();
    private static final Map<String, SlimeFoodCategory> FOOD_CATEGORIES = new HashMap<>();

    public static Item VACPACK;
    public static Item SLIMEPEDIA;
    public static Item NEWBUCK_COIN;

    public static void register() {
        VACPACK = registerItem("vacpack", new VacpackItem(props("vacpack").stacksTo(1)));
        SLIMEPEDIA = registerItem("slimepedia", new SlimepediaItem(props("slimepedia").stacksTo(1)));
        NEWBUCK_COIN = registerItem("newbuck_coin", new Item(props("newbuck_coin")));

        for (SlimeSpecies species : SlimeSpecies.values()) {
            if (species == SlimeSpecies.TARR) continue;
            String id = species.getId() + "_plort";
            PLORTS.put(species, registerItem(id, new Item(props(id))));
        }

        FOOD_CATEGORIES.put("pogofruit", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("cuberry", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("mint_mango", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("prickle_pear", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("pomegranate", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("polaricherry", SlimeFoodCategory.FRUIT);
        FOOD_CATEGORIES.put("carrot", SlimeFoodCategory.VEGGIE);
        FOOD_CATEGORIES.put("heart_beet", SlimeFoodCategory.VEGGIE);
        FOOD_CATEGORIES.put("water_lettuce", SlimeFoodCategory.VEGGIE);
        FOOD_CATEGORIES.put("odd_onion", SlimeFoodCategory.VEGGIE);
        FOOD_CATEGORIES.put("turbo_tater", SlimeFoodCategory.VEGGIE);
        FOOD_CATEGORIES.put("gilded_ginger", SlimeFoodCategory.GILDED);
        FOOD_CATEGORIES.put("hen_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("stony_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("briar_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("sea_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("painted_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("thundercluck_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("candied_hen", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("roostro", SlimeFoodCategory.MEAT);
        FOOD_CATEGORIES.put("moondew_nectar", SlimeFoodCategory.NECTAR);
        for (String foodId : FOOD_CATEGORIES.keySet()) {
            FOODS.put(foodId, registerItem(foodId, new Item(props(foodId).food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build()))));
        }
    }

    public static boolean isFoodInCategory(String foodId, SlimeFoodCategory cat) {
        return FOOD_CATEGORIES.getOrDefault(foodId, SlimeFoodCategory.NONE) == cat;
    }

    private static Item.Properties props(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, name)));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, name), item);
    }
}
