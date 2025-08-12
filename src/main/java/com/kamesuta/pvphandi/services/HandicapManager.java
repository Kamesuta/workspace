package com.kamesuta.pvphandi.services;

import com.kamesuta.pvphandi.PvPHandicapBalancer;
import com.kamesuta.pvphandi.models.HandicapData;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class HandicapManager implements HandicapService {
    
    private final PvPHandicapBalancer plugin;
    private Scoreboard scoreboard;
    private Objective handicapObjective;
    private final Map<String, Integer> handicapCache = new HashMap<>();
    
    public HandicapManager(PvPHandicapBalancer plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void initialize() {
        scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        
        // Check if objective already exists
        handicapObjective = scoreboard.getObjective("handicap");
        if (handicapObjective == null) {
            handicapObjective = scoreboard.registerNewObjective("handicap", "dummy", "Handicap");
        }
        
        plugin.getLogger().info("Handicap scoreboard objective initialized");
    }
    
    @Override
    public void setHandicap(Player player, int value) {
        setHandicap(player.getName(), value);
    }
    
    @Override
    public void setHandicap(String playerName, int value) {
        if (handicapObjective == null) {
            plugin.getLogger().warning("Handicap objective not initialized!");
            return;
        }
        
        int clampedValue = HandicapData.clampValue(value);
        Score score = handicapObjective.getScore(playerName);
        score.setScore(clampedValue);
        
        plugin.getLogger().fine("Set handicap for " + playerName + " to " + clampedValue);
    }
    
    @Override
    public Optional<Integer> getHandicap(Player player) {
        return getHandicap(player.getName());
    }
    
    @Override
    public Optional<Integer> getHandicap(String playerName) {
        if (handicapObjective == null) {
            return Optional.empty();
        }
        
        Score score = handicapObjective.getScore(playerName);
        if (!score.isScoreSet()) {
            return Optional.empty();
        }
        
        return Optional.of(score.getScore());
    }
    
    @Override
    public void setDefaultHandicap(Player player) {
        setHandicap(player, HandicapData.DEFAULT_VALUE);
    }
    
    @Override
    public Map<String, Integer> getAllHandicaps() {
        Map<String, Integer> handicaps = new HashMap<>();
        
        if (handicapObjective == null) {
            return handicaps;
        }
        
        // Get all entries that have a score set for this objective
        for (String entry : scoreboard.getEntries()) {
            Score score = handicapObjective.getScore(entry);
            if (score.isScoreSet()) {
                handicaps.put(entry, score.getScore());
            }
        }
        
        return handicaps;
    }
    
    @Override
    public void reload() {
        // Re-initialize to ensure objective exists
        initialize();
    }
    
    @Override
    public void shutdown() {
        // Nothing specific to clean up for scoreboard
        plugin.getLogger().info("Handicap manager shut down");
    }
}