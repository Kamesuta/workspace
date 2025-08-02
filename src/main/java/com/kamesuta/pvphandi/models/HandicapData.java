package com.kamesuta.pvphandi.models;

public record HandicapData(String playerName, int value) {
    
    public static final int DEFAULT_VALUE = 100;
    public static final int MIN_VALUE = 0;
    public static final int MAX_VALUE = 200;
    
    public HandicapData {
        if (playerName == null || playerName.isBlank()) {
            throw new IllegalArgumentException("Player name cannot be null or blank");
        }
        playerName = playerName.trim();
    }
    
    public static boolean isValidValue(int value) {
        return value >= MIN_VALUE && value <= MAX_VALUE;
    }
    
    public static int clampValue(int value) {
        return Math.max(MIN_VALUE, Math.min(MAX_VALUE, value));
    }
    
    public static HandicapData createWithValidation(String playerName, int value) {
        return new HandicapData(playerName, clampValue(value));
    }
    
    public static HandicapData createDefault(String playerName) {
        return new HandicapData(playerName, DEFAULT_VALUE);
    }
    
    public double getMultiplier() {
        return value / 100.0;
    }
}