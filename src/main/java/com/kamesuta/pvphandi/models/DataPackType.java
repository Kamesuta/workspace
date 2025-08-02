package com.kamesuta.pvphandi.models;

public enum DataPackType {
    SYSTEM("pvphandi"),
    PLAYERS("pvphandi_players");
    
    private final String folderName;
    
    DataPackType(String folderName) {
        this.folderName = folderName;
    }
    
    public String getFolderName() {
        return folderName;
    }
}