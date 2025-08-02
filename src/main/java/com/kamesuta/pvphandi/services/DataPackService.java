package com.kamesuta.pvphandi.services;

import java.nio.file.Path;
import java.util.Map;

public interface DataPackService {
    
    void initialize(Path worldPath);
    
    void generateSystemDataPack();
    
    void generatePlayerDataPack(Map<String, Integer> playerHandicaps);
    
    void updatePlayerHandicap(String playerName, int value);
    
    void updateParameterFunction(String parameterName, String command);
    
    void removeParameterFunction(String parameterName);
    
    boolean validateDataPacks();
    
    void reload();
    
    void shutdown();
}