package com.kamesuta.pvphandi.services;

import org.bukkit.entity.Player;

public interface PlayerInfoService {
    
    void initialize();
    
    void updatePlayerTabList(Player player, int handicap);
    
    void showHandicapInfo(Player requestingPlayer, Player targetPlayer);
    
    void showHandicapInfo(Player requestingPlayer);
    
    void showDamageMultiplier(Player player, double multiplier, boolean isDealing);
    
    void updateAllPlayerTabLists();
    
    void clearPlayerTabList(Player player);
    
    void reload();
    
    void shutdown();
}