package dev.muon.dynamicdifficulty.util;

import dev.muon.dynamicdifficulty.DynamicDifficulty;
import dev.muon.dynamicdifficulty.config.Config;
import dev.muon.dynamicdifficulty.settings.LevelingSettings;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;

import java.util.List;

public class LevelingUtils {
    private static final TagKey<EntityType<?>> PASSIVE_WHITELIST = TagKey.create(Registries.ENTITY_TYPE,
            DynamicDifficulty.loc("passive_whitelist"));

    public static boolean canHaveLevel(Entity entity) {
        if (!(entity instanceof LivingEntity)) return false;
        if (entity.getType() == EntityType.PLAYER) return false;

        if (entity instanceof Animal animal && Config.COMMON.cancelLevelsForPassives.get()) {
            if (entity.getType().is(PASSIVE_WHITELIST)) {
                return true;
            }
            if (animal.getAttribute(Attributes.ATTACK_DAMAGE) == null ||
                    animal.getAttribute(Attributes.ATTACK_DAMAGE).getValue() <= 0) {
                return false;
            }
        }

        return isEntityAllowed(entity);
    }

    public static boolean shouldShowLevel(Entity entity) {
        ResourceLocation entityId = EntityType.getKey(entity.getType());
        List<String> blacklist = Config.CLIENT.hiddenLevelEntities.get();
        return !blacklist.contains(entityId.toString()) &&
                !blacklist.contains(entityId.getNamespace() + ":*");
    }

    public static int getStructureLevelBonus(ResourceLocation structureId) {
        // TODO: use datapack system
        // Map<String, Integer> bonuses = Config.COMMON.structureLevelBonuses.get();
        // String key = structureId.toString();
        // return bonuses.getOrDefault(key, 0);
        return 0;
    }

    public static int calculateDistanceFactors(
            LivingEntity entity,
            double distanceToSpawn,
            LevelingSettings settings) {
        double distanceLevel = distanceToSpawn * settings.levelsPerDistance();
        double depthLevel = -entity.getY() * settings.levelsPerDeepness();
        return (int) (distanceLevel + depthLevel);
    }

    private static boolean isEntityAllowed(Entity entity) {
        ResourceLocation entityId = EntityType.getKey(entity.getType());
        String namespace = entityId.getNamespace();

        List<String> blacklist = Config.COMMON.blacklistedMobs.get();
        if (blacklist.contains(namespace + ":*") || blacklist.contains(entityId.toString())) {
            return false;
        }

        List<String> whitelist = Config.COMMON.whitelistedMobs.get();
        if (whitelist.isEmpty()) return true;
        return whitelist.contains(namespace + ":*") || whitelist.contains(entityId.toString());
    }
}