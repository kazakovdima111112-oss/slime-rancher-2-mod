package com.slimerancher2.entity;

import java.util.Set;

public enum SlimeSpecies {
    PINK("pink", "Pink Slime", SlimeFoodCategory.ANY, "none", 7, Set.of("basic")),
    COTTON("cotton", "Cotton Slime", SlimeFoodCategory.VEGGIE, "water_lettuce", 15, Set.of("bunny_ears", "cotton_tail")),
    TABBY("tabby", "Tabby Slime", SlimeFoodCategory.MEAT, "stony_hen", 15, Set.of("cat_ears", "stripes", "cat_tail")),
    PHOSPHOR("phosphor", "Phosphor Slime", SlimeFoodCategory.FRUIT, "cuberry", 15, Set.of("antenna", "phosphor_wings", "emissive")),
    ANGLER("angler", "Angler Slime", SlimeFoodCategory.MEAT, "sea_hen", 30, Set.of("angler_lure", "side_fins", "fangs", "emissive")),
    ROCK("rock", "Rock Slime", SlimeFoodCategory.VEGGIE, "heart_beet", 15, Set.of("rock_spikes")),
    BATTY("batty", "Batty Slime", SlimeFoodCategory.FRUIT, "pomegranate", 30, Set.of("bat_ears", "bat_wings", "fangs")),
    FLUTTER("flutter", "Flutter Slime", SlimeFoodCategory.NECTAR, "moondew_nectar", 55, Set.of("butterfly_antennae", "butterfly_wings", "emissive")),
    RINGTAIL("ringtail", "Ringtail Slime", SlimeFoodCategory.ANY, "none", 30, Set.of("raccoon_ears", "ring_tail", "stone_in_sun")),
    BOOM("boom", "Boom Slime", SlimeFoodCategory.MEAT, "briar_hen", 45, Set.of("boom_cracks", "emissive")),
    HONEY("honey", "Honey Slime", SlimeFoodCategory.FRUIT, "mint_mango", 45, Set.of("honeycomb_crest")),
    CRYSTAL("crystal", "Crystal Slime", SlimeFoodCategory.VEGGIE, "odd_onion", 60, Set.of("crystal_spikes")),
    HUNTER("hunter", "Hunter Slime", SlimeFoodCategory.MEAT, "roostro", 60, Set.of("cat_ears", "stripes", "cat_tail", "stealth")),
    SABER("saber", "Saber Slime", SlimeFoodCategory.MEAT, "thundercluck_hen", 75, Set.of("saber_fangs", "primal_tuft")),
    TANGLE("tangle", "Tangle Slime", SlimeFoodCategory.MEAT, "painted_hen", 75, Set.of("tangle_flower", "vines")),
    DERVISH("dervish", "Dervish Slime", SlimeFoodCategory.FRUIT, "prickle_pear", 75, Set.of("dervish_ring")),
    TWIN("twin", "Twin Slime", SlimeFoodCategory.FRUIT, "polaricherry", 90, Set.of("twin_orbs")),
    SLOOMBER("sloomber", "Sloomber Slime", SlimeFoodCategory.MEAT, "candied_hen", 90, Set.of("sloomber_halo", "cloud_tufts")),
    HYPER("hyper", "Hyper Slime", SlimeFoodCategory.VEGGIE, "turbo_tater", 90, Set.of("hyper_crest", "emissive")),
    PUDDLE("puddle", "Puddle Slime", SlimeFoodCategory.WATER, "none", 30, Set.of("puddle_flat")),
    FIRE("fire", "Fire Slime", SlimeFoodCategory.ASH, "none", 45, Set.of("fire_crown", "emissive")),
    YOLKY("yolky", "Yolky Slime", SlimeFoodCategory.NONE, "none", 65, Set.of("yolky_rim")),
    GOLD("gold", "Gold Slime", SlimeFoodCategory.GILDED, "gilded_ginger", 300, Set.of("metallic_gold", "emissive")),
    LUCKY("lucky", "Lucky Slime", SlimeFoodCategory.MEAT, "none", 150, Set.of("cat_ears", "lucky_coin", "cat_tail")),
    SHADOW("shadow", "Shadow Slime", SlimeFoodCategory.NONE, "none", 120, Set.of("shadow_wisps", "emissive")),
    TARR("tarr", "The Tarr", SlimeFoodCategory.SLIMES, "none", 0, Set.of("tarr_spikes", "emissive"));

    private final String id;
    private final String displayName;
    private final SlimeFoodCategory diet;
    private final String favoriteFood;
    private final int basePlortValue;
    private final Set<String> features;

    SlimeSpecies(String id, String displayName, SlimeFoodCategory diet, String favoriteFood, int basePlortValue, Set<String> features) {
        this.id = id;
        this.displayName = displayName;
        this.diet = diet;
        this.favoriteFood = favoriteFood;
        this.basePlortValue = basePlortValue;
        this.features = features;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public SlimeFoodCategory getDiet() { return diet; }
    public String getFavoriteFood() { return favoriteFood; }
    public int getBasePlortValue() { return basePlortValue; }
    public boolean hasFeature(String feature) { return features.contains(feature); }

    public static SlimeSpecies byId(String id) {
        for (SlimeSpecies s : values()) {
            if (s.id.equals(id)) return s;
        }
        return PINK;
    }
}
