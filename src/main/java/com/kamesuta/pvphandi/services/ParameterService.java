package com.kamesuta.pvphandi.services;

import java.util.Optional;
import java.util.Map;
import java.util.List;

public interface ParameterService {
    
    void initialize();
    
    boolean addParameter(String name);
    
    boolean removeParameter(String name);
    
    void setParameterValue(String name, int value);
    
    Optional<Integer> getParameterValue(String name);
    
    Map<String, Integer> getAllParameters();
    
    void setParameterCommand(String name, String command);
    
    Optional<String> getParameterCommand(String name);
    
    Map<String, String> getAllParameterCommands();
    
    List<String> getParameterNames();
    
    void reload();
    
    void shutdown();
}