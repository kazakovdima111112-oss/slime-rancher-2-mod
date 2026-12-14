package com.slimerancher2.registry;

import com.slimerancher2.SlimeRancher2Mod;
import com.slimerancher2.entity.SlimeRancherEntity;
import com.slimerancher2.entity.SlimeSpecies;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import java.util.EnumMap;
import java.util.Map;

public class ModEntities {
    public static final Map<SlimeSpecies, EntityType<SlimeRancherEntity>> SLIME_ENTITIES = new EnumMap<>(SlimeSpecies.class);

    public static void register() {
        for (SlimeSpecies species : SlimeSpecies.values()) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SlimeRancher2Mod.MOD_ID, species.getId() + "_slime");
            ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
            MobCategory category = species == SlimeSpecies.TARR ? MobCategory.MONSTER : MobCategory.CREATURE;
            EntityType<SlimeRancherEntity> type = Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    key,
                    EntityType.Builder.<SlimeRancherEntity>of((t, lvl) -> new SlimeRancherEntity(t, lvl, species), category)
                            .sized(0.85f, 0.75f)
                            .build(key)
            );
            FabricDefaultAttributeRegistry.register(type, SlimeRancherEntity.createAttributes(species));
            SLIME_ENTITIES.put(species, type);
        }
    }
}
