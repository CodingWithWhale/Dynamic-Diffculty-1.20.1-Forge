package dev.muon.dynamicdifficulty.api;

import dev.muon.dynamicdifficulty.leveling.LevelingSystem;
import dev.muon.dynamicdifficulty.util.LevelingUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.Map;


public class LevelingAPI {
    public static boolean hasLevel(Entity entity) {
        return LevelingSystem.hasLevel(entity);
    }

    public static int getLevel(LivingEntity entity) {
        return LevelingSystem.getLevel(entity);
    }

    public static void setLevel(LivingEntity entity, int level) {
        if (level < 0) {
            throw new IllegalArgumentException("Level cannot be negative");
        }
        LevelingSystem.setLevel(entity, level);
    }

    public static boolean canHaveLevel(Entity entity) {
        return LevelingUtils.canHaveLevel(entity);
    }

    public static boolean shouldShowLevel(Entity entity) {
        return LevelingUtils.shouldShowLevel(entity);
    }
    public static int calculateLevelForEntity(LivingEntity entity) {
        return LevelingSystem.createLevelForEntity(entity);
    }

    public static void applyAllLevelAttributes(LivingEntity entity) {
        LevelingSystem.applyAllLevelAttributes(entity);
    }

    public static Map<Attribute, AttributeModifier> getLevelAttributes(LivingEntity entity) {
        return LevelingSystem.getAttributeBonuses(entity);
    }

    public static int getLevelsFromNearbyPlayers(ServerLevel level, LivingEntity entity) {
        return LevelingSystem.getLevelsFromNearbyPlayers(level, entity);
    }

    public static int getStructureLevelBonus(LivingEntity entity) {
        return LevelingSystem.getStructureLevelBonus(entity);
    }

    public static int getStructureLevelBonus(ResourceLocation structureId) {
        return LevelingUtils.getStructureLevelBonus(structureId);
    }

    public static void registerPlayerLevelProvider(PlayerLevelProvider provider) {
        PlayerLevelProvider.registerProvider(provider);
    }
}