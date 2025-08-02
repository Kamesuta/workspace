package com.kamesuta.pvphandi.models;

import java.nio.file.Path;
import java.util.Objects;

public record DataPackFile(Path path, String content, DataPackType type) {
    
    public DataPackFile {
        Objects.requireNonNull(path, "Path cannot be null");
        Objects.requireNonNull(content, "Content cannot be null");
        Objects.requireNonNull(type, "Type cannot be null");
    }
    
    public Path getRelativePath() {
        return path;
    }
}