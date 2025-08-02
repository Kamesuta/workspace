package com.kamesuta.pvphandi.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HandicapDataTest {
    
    @Test
    void testHandicapDataCreation() {
        HandicapData data = new HandicapData("TestPlayer", 150);
        assertEquals("TestPlayer", data.playerName());
        assertEquals(150, data.value());
    }
    
    @Test
    void testDefaultHandicapValue() {
        assertEquals(100, HandicapData.DEFAULT_VALUE);
    }
    
    @Test
    void testMinMaxValues() {
        assertEquals(0, HandicapData.MIN_VALUE);
        assertEquals(200, HandicapData.MAX_VALUE);
    }
    
    @Test
    void testValidateValue() {
        assertTrue(HandicapData.isValidValue(0));
        assertTrue(HandicapData.isValidValue(100));
        assertTrue(HandicapData.isValidValue(200));
        assertFalse(HandicapData.isValidValue(-1));
        assertFalse(HandicapData.isValidValue(201));
    }
    
    @Test
    void testClampValue() {
        assertEquals(0, HandicapData.clampValue(-10));
        assertEquals(100, HandicapData.clampValue(100));
        assertEquals(200, HandicapData.clampValue(250));
    }
    
    @Test
    void testCreateWithValidation() {
        HandicapData data1 = HandicapData.createWithValidation("Player1", 50);
        assertEquals(50, data1.value());
        
        HandicapData data2 = HandicapData.createWithValidation("Player2", -10);
        assertEquals(0, data2.value());
        
        HandicapData data3 = HandicapData.createWithValidation("Player3", 300);
        assertEquals(200, data3.value());
    }
    
    @Test
    void testCreateDefault() {
        HandicapData data = HandicapData.createDefault("NewPlayer");
        assertEquals("NewPlayer", data.playerName());
        assertEquals(100, data.value());
    }
    
    @Test
    void testPlayerNameValidation() {
        assertThrows(IllegalArgumentException.class, () -> new HandicapData(null, 100));
        assertThrows(IllegalArgumentException.class, () -> new HandicapData("", 100));
        assertThrows(IllegalArgumentException.class, () -> new HandicapData("  ", 100));
    }
    
    @Test
    void testGetMultiplier() {
        HandicapData data1 = new HandicapData("Player1", 100);
        assertEquals(1.0, data1.getMultiplier(), 0.001);
        
        HandicapData data2 = new HandicapData("Player2", 50);
        assertEquals(0.5, data2.getMultiplier(), 0.001);
        
        HandicapData data3 = new HandicapData("Player3", 200);
        assertEquals(2.0, data3.getMultiplier(), 0.001);
    }
}