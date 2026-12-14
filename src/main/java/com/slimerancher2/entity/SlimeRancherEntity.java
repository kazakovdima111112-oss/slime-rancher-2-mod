package com.slimerancher2.entity;

import com.slimerancher2.registry.ModEntities;
import com.slimerancher2.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class SlimeRancherEntity extends PathfinderMob {
    private static final EntityDataAccessor<String> DATA_LARGO_SPECIES =
            SynchedEntityData.defineId(SlimeRancherEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Boolean> DATA_PETRIFIED =
            SynchedEntityData.defineId(SlimeRancherEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_STEALTH =
            SynchedEntityData.defineId(SlimeRancherEntity.class, EntityDataSerializers.BOOLEAN);

    private final SlimeSpecies species;
    private int hopCooldown = 20;
    private int specialCooldown = 100;
    private float squishAmount = 0.0f;
    private float prevSquish = 0.0f;
    private boolean wasOnGround = true;

    public SlimeRancherEntity(EntityType<? extends PathfinderMob> type, Level level, SlimeSpecies species) {
        super(type, level);
        this.species = species;
    }

    public static AttributeSupplier.Builder createAttributes(SlimeSpecies species) {
        double speed = species == SlimeSpecies.HYPER || species == SlimeSpecies.GOLD ? 0.42 : 0.26;
        double hp = species == SlimeSpecies.TARR ? 35.0 : 16.0;
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, hp)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, species == SlimeSpecies.TARR ? 5.0 : 2.0)
                .add(Attributes.FOLLOW_RANGE, 16.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_LARGO_SPECIES, "");
        builder.define(DATA_PETRIFIED, false);
        builder.define(DATA_STEALTH, false);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        if (this.species == SlimeSpecies.TARR) {
            this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.25, false));
            this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, SlimeRancherEntity.class, true,
                    (target, targetLevel) -> target instanceof SlimeRancherEntity s && s.getSpecies() != SlimeSpecies.TARR));
        } else if (this.species == SlimeSpecies.GOLD) {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        }
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    public SlimeSpecies getSpecies() { return species; }
    public boolean isLargo() { return !this.entityData.get(DATA_LARGO_SPECIES).isEmpty(); }
    public String getLargoSpeciesId() { return this.entityData.get(DATA_LARGO_SPECIES); }
    public boolean isPetrified() { return this.entityData.get(DATA_PETRIFIED); }
    public boolean isStealth() { return this.entityData.get(DATA_STEALTH); }
    public float getSquish(float partialTick) { return prevSquish + (squishAmount - prevSquish) * partialTick; }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        float scale = isLargo() ? 1.45f : 1.0f;
        return super.getDefaultDimensions(pose).scale(scale);
    }

    @Override
    public void tick() {
        super.tick();
        prevSquish = squishAmount;
        if (this.onGround() && !wasOnGround) {
            squishAmount = -0.45f;
            this.playSound(SoundEvents.SLIME_SQUISH, 0.35f, 1.1f + (random.nextFloat() - 0.5f) * 0.2f);
        }
        wasOnGround = this.onGround();
        squishAmount *= 0.78f;

        if (!this.level().isClientSide()) {
            handleHopping();
            handleSpecialTraits();
            handleFeedingAndLargo();
        }
    }

    private void handleHopping() {
        if (isPetrified()) return;
        if (this.onGround() && --hopCooldown <= 0) {
            double jumpBoost = species == SlimeSpecies.HYPER ? 0.55 : 0.42;
            this.setDeltaMovement(this.getDeltaMovement().add(
                    (random.nextDouble() - 0.5) * 0.18,
                    jumpBoost,
                    (random.nextDouble() - 0.5) * 0.18
            ));
            squishAmount = 0.35f;
            hopCooldown = species == SlimeSpecies.HYPER ? 12 : 25 + random.nextInt(30);
        }
    }

    private void handleSpecialTraits() {
        if (species == SlimeSpecies.RINGTAIL) {
            boolean inSun = this.level().isBrightOutside() && this.level().canSeeSky(this.blockPosition());
            this.entityData.set(DATA_PETRIFIED, inSun);
        }
        if (species == SlimeSpecies.HUNTER && --specialCooldown <= 0) {
            boolean nextStealth = !isStealth();
            this.entityData.set(DATA_STEALTH, nextStealth);
            this.setInvisible(nextStealth);
            specialCooldown = nextStealth ? 80 : 140;
        }
        if (species == SlimeSpecies.BOOM && --specialCooldown <= 0) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 1.8f, Level.ExplosionInteraction.NONE);
            specialCooldown = 160 + random.nextInt(80);
        }
        if (species == SlimeSpecies.TARR && this.isInWaterOrRain() && this.tickCount % 15 == 0) {
            this.hurt(this.damageSources().drown(), 6.0f);
        }
    }

    private void handleFeedingAndLargo() {
        if (species == SlimeSpecies.TARR || isPetrified() || this.tickCount % 10 != 0) return;
        List<ItemEntity> nearby = this.level().getEntitiesOfClass(ItemEntity.class, this.getBoundingBox().inflate(1.4));
        for (ItemEntity itemEntity : nearby) {
            ItemStack stack = itemEntity.getItem();
            Identifier itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (!itemId.getNamespace().equals("slimerancher2")) continue;
            String path = itemId.getPath();

            if (path.endsWith("_plort")) {
                String plortSpeciesId = path.replace("_plort", "");
                if (!plortSpeciesId.equals(species.getId())) {
                    if (!isLargo()) {
                        this.entityData.set(DATA_LARGO_SPECIES, plortSpeciesId);
                        this.refreshDimensions();
                        stack.shrink(1);
                        this.playSound(SoundEvents.SLIME_JUMP, 1.0f, 0.8f);
                        break;
                    } else if (!plortSpeciesId.equals(getLargoSpeciesId())) {
                        // Transform into The Tarr!
                        stack.shrink(1);
                        if (this.level() instanceof ServerLevel serverLevel) {
                            SlimeRancherEntity tarr = ModEntities.SLIME_ENTITIES.get(SlimeSpecies.TARR).create(serverLevel, EntitySpawnReason.CONVERSION);
                            if (tarr != null) {
                                tarr.snapTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
                                serverLevel.addFreshEntity(tarr);
                            }
                            serverLevel.sendParticles(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.5, this.getZ(), 15, 0.3, 0.3, 0.3, 0.05);
                        }
                        this.discard();
                        return;
                    }
                }
            } else if (canEatFood(path)) {
                boolean isFav = path.equals(species.getFavoriteFood());
                stack.shrink(1);
                dropPlorts(isFav ? 2 : 1);
                this.playSound(SoundEvents.GENERIC_EAT.value(), 0.8f, 1.2f);
                break;
            }
        }
    }

    private boolean canEatFood(String foodId) {
        if (species.getDiet() == SlimeFoodCategory.ANY) return true;
        if (species.getDiet() == SlimeFoodCategory.GILDED) return foodId.equals("gilded_ginger");
        if (species.getDiet() == SlimeFoodCategory.NECTAR) return foodId.equals("moondew_nectar");
        if (foodId.equals(species.getFavoriteFood())) return true;
        return ModItems.isFoodInCategory(foodId, species.getDiet());
    }

    private void dropPlorts(int count) {
        Item plort = ModItems.PLORTS.get(species);
        if (plort != null) {
            this.spawnAtLocation((ServerLevel) this.level(), new ItemStack(plort, count));
        }
        if (isLargo()) {
            SlimeSpecies second = SlimeSpecies.byId(getLargoSpeciesId());
            Item secondPlort = ModItems.PLORTS.get(second);
            if (secondPlort != null) {
                this.spawnAtLocation((ServerLevel) this.level(), new ItemStack(secondPlort, count));
            }
        }
    }

    @Override
    public boolean isInvulnerableTo(ServerLevel level, DamageSource source) {
        if (species == SlimeSpecies.FIRE && source.is(net.minecraft.tags.DamageTypeTags.IS_FIRE)) return true;
        if (species == SlimeSpecies.BOOM && source.is(net.minecraft.tags.DamageTypeTags.IS_EXPLOSION)) return true;
        return super.isInvulnerableTo(level, source);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putString("LargoSpecies", getLargoSpeciesId());
    }

    @Override
    public void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        String largo = input.getStringOr("LargoSpecies", "");
        if (!largo.isEmpty()) {
            this.entityData.set(DATA_LARGO_SPECIES, largo);
            this.refreshDimensions();
        }
    }
}
