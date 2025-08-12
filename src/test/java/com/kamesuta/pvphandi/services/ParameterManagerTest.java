package com.kamesuta.pvphandi.services;

import com.kamesuta.pvphandi.TestBase;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ParameterManagerTest extends TestBase {
    
    private ParameterManager parameterManager;
    private Scoreboard scoreboard;
    
    @BeforeEach
    @Override
    public void setUp() {
        super.setUp();
        parameterManager = new ParameterManager(plugin);
        scoreboard = server.getScoreboardManager().getMainScoreboard();
    }
    
    @Test
    void testInitialize() {
        parameterManager.initialize();
        
        Objective objective = scoreboard.getObjective("handi_params");
        assertNotNull(objective);
        assertEquals("handi_params", objective.getName());
    }
    
    @Test
    void testAddParameter() {
        parameterManager.initialize();
        
        assertTrue(parameterManager.addParameter("damage_boost"));
        assertFalse(parameterManager.addParameter("damage_boost")); // Should not add duplicate
    }
    
    @Test
    void testAddParameterWithInvalidName() {
        parameterManager.initialize();
        
        assertFalse(parameterManager.addParameter("invalid-name"));
        assertFalse(parameterManager.addParameter("123invalid"));
        assertFalse(parameterManager.addParameter(""));
        assertFalse(parameterManager.addParameter(null));
    }
    
    @Test
    void testRemoveParameter() {
        parameterManager.initialize();
        parameterManager.addParameter("test_param");
        
        assertTrue(parameterManager.removeParameter("test_param"));
        assertFalse(parameterManager.removeParameter("test_param")); // Should not remove non-existent
        assertFalse(parameterManager.removeParameter("non_existent"));
    }
    
    @Test
    void testSetParameterValue() {
        parameterManager.initialize();
        parameterManager.addParameter("speed_boost");
        
        parameterManager.setParameterValue("speed_boost", 150);
        
        Optional<Integer> value = parameterManager.getParameterValue("speed_boost");
        assertTrue(value.isPresent());
        assertEquals(150, value.get());
    }
    
    @Test
    void testGetParameterValueForNonExistent() {
        parameterManager.initialize();
        
        Optional<Integer> value = parameterManager.getParameterValue("non_existent");
        assertFalse(value.isPresent());
    }
    
    @Test
    void testGetAllParameters() {
        parameterManager.initialize();
        parameterManager.addParameter("param1");
        parameterManager.addParameter("param2");
        parameterManager.setParameterValue("param1", 100);
        parameterManager.setParameterValue("param2", 200);
        
        Map<String, Integer> params = parameterManager.getAllParameters();
        assertEquals(2, params.size());
        assertEquals(100, params.get("param1"));
        assertEquals(200, params.get("param2"));
    }
    
    @Test
    void testSetParameterCommand() {
        parameterManager.initialize();
        parameterManager.addParameter("test_param");
        
        parameterManager.setParameterCommand("test_param", "execute as @a run say test");
        
        Optional<String> command = parameterManager.getParameterCommand("test_param");
        assertTrue(command.isPresent());
        assertEquals("execute as @a run say test", command.get());
    }
    
    @Test
    void testGetParameterCommandForNonExistent() {
        parameterManager.initialize();
        
        Optional<String> command = parameterManager.getParameterCommand("non_existent");
        assertFalse(command.isPresent());
    }
    
    @Test
    void testGetAllParameterCommands() {
        parameterManager.initialize();
        parameterManager.addParameter("param1");
        parameterManager.addParameter("param2");
        parameterManager.setParameterCommand("param1", "command1");
        parameterManager.setParameterCommand("param2", "command2");
        
        Map<String, String> commands = parameterManager.getAllParameterCommands();
        assertEquals(2, commands.size());
        assertEquals("command1", commands.get("param1"));
        assertEquals("command2", commands.get("param2"));
    }
    
    @Test
    void testGetParameterNames() {
        parameterManager.initialize();
        parameterManager.addParameter("alpha");
        parameterManager.addParameter("beta");
        parameterManager.addParameter("gamma");
        
        List<String> names = parameterManager.getParameterNames();
        assertEquals(3, names.size());
        assertTrue(names.contains("alpha"));
        assertTrue(names.contains("beta"));
        assertTrue(names.contains("gamma"));
    }
    
    @Test
    void testReload() {
        parameterManager.initialize();
        parameterManager.addParameter("test_param");
        
        parameterManager.reload();
        
        // After reload, objective should still exist
        assertNotNull(scoreboard.getObjective("handi_params"));
        // And parameters should be preserved
        assertTrue(parameterManager.getParameterNames().contains("test_param"));
    }
    
    @Test
    void testShutdown() {
        parameterManager.initialize();
        parameterManager.shutdown();
        
        // Just verify no exceptions are thrown
        assertTrue(true);
    }
}