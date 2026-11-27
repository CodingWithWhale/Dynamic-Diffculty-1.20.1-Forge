package dev.muon.dynamicdifficulty.api;

import net.minecraft.world.entity.player.Player;
import java.util.List;
import java.util.ArrayList;

public interface PlayerLevelProvider {
    List<PlayerLevelProvider> providers = new ArrayList<>();
    boolean isEnabled();
    int calculateBonusLevels(List<Player> players);
    static void registerProvider(PlayerLevelProvider provider) {
        providers.add(provider);
    }
    static List<PlayerLevelProvider> getProviders() {
        return providers;
    }
}