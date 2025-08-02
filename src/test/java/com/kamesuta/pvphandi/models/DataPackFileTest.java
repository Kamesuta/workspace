package com.kamesuta.pvphandi.models;

import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class DataPackFileTest {
    
    @Test
    void testDataPackFileCreation() {
        Path path = Path.of("test/pack.mcmeta");
        DataPackFile file = new DataPackFile(path, "content", DataPackType.SYSTEM);
        
        assertEquals(path, file.path());
        assertEquals("content", file.content());
        assertEquals(DataPackType.SYSTEM, file.type());
    }
    
    @Test
    void testDataPackFileValidation() {
        Path path = Path.of("test.mcfunction");
        assertThrows(NullPointerException.class, () -> new DataPackFile(null, "content", DataPackType.SYSTEM));
        assertThrows(NullPointerException.class, () -> new DataPackFile(path, null, DataPackType.SYSTEM));
        assertThrows(NullPointerException.class, () -> new DataPackFile(path, "content", null));
    }
    
    @Test
    void testDataPackTypes() {
        assertEquals("pvphandi", DataPackType.SYSTEM.getFolderName());
        assertEquals("pvphandi_players", DataPackType.PLAYERS.getFolderName());
    }
    
    @Test
    void testGetRelativePath() {
        DataPackFile file1 = new DataPackFile(Path.of("data/pvphandi/functions/test.mcfunction"), "content", DataPackType.SYSTEM);
        assertEquals(Path.of("data/pvphandi/functions/test.mcfunction"), file1.getRelativePath());
        
        DataPackFile file2 = new DataPackFile(Path.of("/absolute/path/test.mcfunction"), "content", DataPackType.SYSTEM);
        assertEquals(Path.of("/absolute/path/test.mcfunction"), file2.getRelativePath());
    }
}