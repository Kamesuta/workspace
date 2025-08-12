package com.kamesuta.pvphandi.services;

import com.kamesuta.pvphandi.PvPHandicapBalancer;
import com.kamesuta.pvphandi.models.ParameterData;
import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;

import java.util.*;

public class ParameterManager implements ParameterService {
    
    private final PvPHandicapBalancer plugin;
    private Scoreboard scoreboard;
    private Objective parameterObjective;
    private final Map<String, Integer> parameterCache = new HashMap<>();
    private final Map<String, String> commandCache = new HashMap<>();
    
    public ParameterManager(PvPHandicapBalancer plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void initialize() {
        scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        
        // Check if objective already exists
        parameterObjective = scoreboard.getObjective("handi_params");
        if (parameterObjective == null) {
            parameterObjective = scoreboard.registerNewObjective("handi_params", "dummy", "Parameters");
        }
        
        plugin.getLogger().info("Parameter scoreboard objective initialized");
    }
    
    @Override
    public boolean addParameter(String name) {
        if (!ParameterData.isValidName(name)) {
            return false;
        }
        
        if (parameterCache.containsKey(name)) {
            return false; // Already exists
        }
        
        parameterCache.put(name, 0); // Default value
        
        if (parameterObjective != null) {
            Score score = parameterObjective.getScore(name);
            score.setScore(0);
        }
        
        plugin.getLogger().fine("Added parameter: " + name);
        return true;
    }
    
    @Override
    public boolean removeParameter(String name) {
        if (!parameterCache.containsKey(name)) {
            return false; // Doesn't exist
        }
        
        parameterCache.remove(name);
        commandCache.remove(name);
        
        if (parameterObjective != null) {
            scoreboard.resetScores(name);
        }
        
        plugin.getLogger().fine("Removed parameter: " + name);
        return true;
    }
    
    @Override
    public void setParameterValue(String name, int value) {
        if (!parameterCache.containsKey(name)) {
            plugin.getLogger().warning("Parameter " + name + " does not exist!");
            return;
        }
        
        parameterCache.put(name, value);
        
        if (parameterObjective != null) {
            Score score = parameterObjective.getScore(name);
            score.setScore(value);
        }
        
        plugin.getLogger().fine("Set parameter " + name + " to " + value);
    }
    
    @Override
    public Optional<Integer> getParameterValue(String name) {
        return Optional.ofNullable(parameterCache.get(name));
    }
    
    @Override
    public Map<String, Integer> getAllParameters() {
        return new HashMap<>(parameterCache);
    }
    
    @Override
    public void setParameterCommand(String name, String command) {
        if (!parameterCache.containsKey(name)) {
            plugin.getLogger().warning("Parameter " + name + " does not exist!");
            return;
        }
        
        if (command == null || command.isBlank()) {
            commandCache.remove(name);
        } else {
            commandCache.put(name, command.trim());
        }
        
        plugin.getLogger().fine("Set command for parameter " + name + ": " + command);
    }
    
    @Override
    public Optional<String> getParameterCommand(String name) {
        return Optional.ofNullable(commandCache.get(name));
    }
    
    @Override
    public Map<String, String> getAllParameterCommands() {
        return new HashMap<>(commandCache);
    }
    
    @Override
    public List<String> getParameterNames() {
        return new ArrayList<>(parameterCache.keySet());
    }
    
    @Override
    public void reload() {
        // Re-initialize to ensure objective exists
        initialize();
    }
    
    @Override
    public void shutdown() {
        plugin.getLogger().info("Parameter manager shut down");
    }
}