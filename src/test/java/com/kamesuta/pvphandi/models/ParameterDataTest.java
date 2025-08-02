package com.kamesuta.pvphandi.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParameterDataTest {
    
    @Test
    void testParameterDataCreation() {
        ParameterData data = new ParameterData("damage_multiplier", 150, "execute as @a run say test");
        assertEquals("damage_multiplier", data.name());
        assertEquals(150, data.value());
        assertEquals("execute as @a run say test", data.command());
    }
    
    @Test
    void testParameterDataWithoutCommand() {
        ParameterData data = new ParameterData("test_param", 100, null);
        assertEquals("test_param", data.name());
        assertEquals(100, data.value());
        assertNull(data.command());
    }
    
    @Test
    void testParameterNameValidation() {
        assertThrows(IllegalArgumentException.class, () -> new ParameterData(null, 100, null));
        assertThrows(IllegalArgumentException.class, () -> new ParameterData("", 100, null));
        assertThrows(IllegalArgumentException.class, () -> new ParameterData("  ", 100, null));
    }
    
    @Test
    void testValidParameterName() {
        assertTrue(ParameterData.isValidName("test_param"));
        assertTrue(ParameterData.isValidName("damage123"));
        assertFalse(ParameterData.isValidName("test param"));
        assertFalse(ParameterData.isValidName("test-param"));
        assertFalse(ParameterData.isValidName("123test"));
    }
    
    @Test
    void testHasCommand() {
        ParameterData data1 = new ParameterData("param1", 100, "execute command");
        assertTrue(data1.hasCommand());
        
        ParameterData data2 = new ParameterData("param2", 100, null);
        assertFalse(data2.hasCommand());
        
        ParameterData data3 = new ParameterData("param3", 100, "");
        assertFalse(data3.hasCommand());
    }
}