package com.kamesuta.pvphandi.services;

import com.kamesuta.pvphandi.TestBase;
import com.kamesuta.pvphandi.models.HandicapData;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.entity.PlayerMock;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class HandicapManagerTest extends TestBase {
    
    private HandicapManager handicapManager;
    private Scoreboard scoreboard;
    
    @BeforeEach
    @Override
    public void setUp() {
        super.setUp();
        handicapManager = new HandicapManager(plugin);
        scoreboard = server.getScoreboardManager().getMainScoreboard();
    }
    
    @Test
    void testInitialize() {
        handicapManager.initialize();
        
        Objective objective = scoreboard.getObjective("handicap");
        assertNotNull(objective);
        assertEquals("handicap", objective.getName());
    }
    
    @Test
    void testSetHandicapForPlayer() {
        handicapManager.initialize();
        PlayerMock player = server.addPlayer("TestPlayer");
        
        handicapManager.setHandicap(player, 150);
        
        Score score = scoreboard.getObjective("handicap").getScore(player.getName());
        assertEquals(150, score.getScore());
    }
    
    @Test
    void testSetHandicapByName() {
        handicapManager.initialize();
        
        handicapManager.setHandicap("TestPlayer", 75);
        
        Score score = scoreboard.getObjective("handicap").getScore("TestPlayer");
        assertEquals(75, score.getScore());
    }
    
    @Test
    void testSetHandicapClampsValues() {
        handicapManager.initialize();
        PlayerMock player = server.addPlayer("TestPlayer");
        
        handicapManager.setHandicap(player, -50);
        assertEquals(0, scoreboard.getObjective("handicap").getScore(player.getName()).getScore());
        
        handicapManager.setHandicap(player, 300);
        assertEquals(200, scoreboard.getObjective("handicap").getScore(player.getName()).getScore());
    }
    
    @Test
    void testGetHandicapForPlayer() {
        handicapManager.initialize();
        PlayerMock player = server.addPlayer("TestPlayer");
        handicapManager.setHandicap(player, 125);
        
        Optional<Integer> handicap = handicapManager.getHandicap(player);
        assertTrue(handicap.isPresent());
        assertEquals(125, handicap.get());
    }
    
    @Test
    void testGetHandicapByName() {
        handicapManager.initialize();
        handicapManager.setHandicap("TestPlayer", 80);
        
        Optional<Integer> handicap = handicapManager.getHandicap("TestPlayer");
        assertTrue(handicap.isPresent());
        assertEquals(80, handicap.get());
    }
    
    @Test
    void testGetHandicapReturnsEmptyForUnsetPlayer() {
        handicapManager.initialize();
        
        Optional<Integer> handicap = handicapManager.getHandicap("UnknownPlayer");
        assertFalse(handicap.isPresent());
    }
    
    @Test
    void testSetDefaultHandicap() {
        handicapManager.initialize();
        PlayerMock player = server.addPlayer("TestPlayer");
        
        handicapManager.setDefaultHandicap(player);
        
        Score score = scoreboard.getObjective("handicap").getScore(player.getName());
        assertEquals(HandicapData.DEFAULT_VALUE, score.getScore());
    }
    
    @Test
    void testGetAllHandicaps() {
        handicapManager.initialize();
        handicapManager.setHandicap("Player1", 50);
        handicapManager.setHandicap("Player2", 150);
        handicapManager.setHandicap("Player3", 100);
        
        Map<String, Integer> allHandicaps = handicapManager.getAllHandicaps();
        
        assertEquals(3, allHandicaps.size());
        assertEquals(50, allHandicaps.get("Player1"));
        assertEquals(150, allHandicaps.get("Player2"));
        assertEquals(100, allHandicaps.get("Player3"));
    }
    
    @Test
    void testReload() {
        handicapManager.initialize();
        handicapManager.setHandicap("TestPlayer", 75);
        
        handicapManager.reload();
        
        // After reload, objective should still exist
        assertNotNull(scoreboard.getObjective("handicap"));
        // And values should be preserved
        assertEquals(75, scoreboard.getObjective("handicap").getScore("TestPlayer").getScore());
    }
    
    @Test
    void testShutdown() {
        handicapManager.initialize();
        handicapManager.shutdown();
        
        // Just verify no exceptions are thrown
        assertTrue(true);
    }
}