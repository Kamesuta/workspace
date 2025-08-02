package com.kamesuta.pvphandi.models;

import java.util.regex.Pattern;

public record ParameterData(String name, int value, String command) {
    
    private static final Pattern VALID_NAME_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]*$");
    
    public ParameterData {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Parameter name cannot be null or blank");
        }
        name = name.trim();
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Invalid parameter name: " + name + ". Must start with a letter and contain only letters, numbers, and underscores.");
        }
    }
    
    public static boolean isValidName(String name) {
        return name != null && VALID_NAME_PATTERN.matcher(name).matches();
    }
    
    public boolean hasCommand() {
        return command != null && !command.isBlank();
    }
}