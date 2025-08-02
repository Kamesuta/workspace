package com.kamesuta.pvphandi;

import com.kamesuta.pvphandi.services.HandicapService;
import com.kamesuta.pvphandi.services.ParameterService;
import com.kamesuta.pvphandi.services.DataPackService;
import com.kamesuta.pvphandi.services.PlayerInfoService;
import org.bukkit.plugin.java.JavaPlugin;

public class PvPHandicapBalancer extends JavaPlugin {
    
    private HandicapService handicapService;
    private ParameterService parameterService;
    private DataPackService dataPackService;
    private PlayerInfoService playerInfoService;

    @Override
    public void onEnable() {
        initializeServices();
        registerCommands();
        registerEventListeners();
        
        getLogger().info("PvP Handicap Balancer has been enabled!");
    }

    @Override
    public void onDisable() {
        shutdownServices();
        getLogger().info("PvP Handicap Balancer has been disabled!");
    }
    
    private void initializeServices() {
        // Services will be initialized in subsequent tasks
    }
    
    private void registerCommands() {
        // Commands will be registered in subsequent tasks
    }
    
    private void registerEventListeners() {
        // Event listeners will be registered in subsequent tasks
    }
    
    private void shutdownServices() {
        if (handicapService != null) {
            handicapService.shutdown();
        }
        if (parameterService != null) {
            parameterService.shutdown();
        }
        if (dataPackService != null) {
            dataPackService.shutdown();
        }
        if (playerInfoService != null) {
            playerInfoService.shutdown();
        }
    }
    
    public HandicapService getHandicapService() {
        return handicapService;
    }
    
    public ParameterService getParameterService() {
        return parameterService;
    }
    
    public DataPackService getDataPackService() {
        return dataPackService;
    }
    
    public PlayerInfoService getPlayerInfoService() {
        return playerInfoService;
    }
}
