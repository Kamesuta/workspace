package com.kamesuta.pvphandi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PvPHandicapBalancerTest extends TestBase {
    
    @Test
    void testPluginEnablesSuccessfully() {
        assertTrue(plugin.isEnabled());
        assertEquals("PvPHandicapBalancer", plugin.getName());
    }
    
    @Test
    void testPluginDisablesSuccessfully() {
        assertTrue(plugin.isEnabled());
        server.getPluginManager().disablePlugin(plugin);
        assertFalse(plugin.isEnabled());
    }
}