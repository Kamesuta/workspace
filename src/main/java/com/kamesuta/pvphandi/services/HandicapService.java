package com.kamesuta.pvphandi.services;

import org.bukkit.entity.Player;
import java.util.Optional;
import java.util.Map;

public interface HandicapService {
    
    void initialize();
    
    void setHandicap(Player player, int value);
    
    void setHandicap(String playerName, int value);
    
    Optional<Integer> getHandicap(Player player);
    
    Optional<Integer> getHandicap(String playerName);
    
    void setDefaultHandicap(Player player);
    
    Map<String, Integer> getAllHandicaps();
    
    void reload();
    
    void shutdown();
}