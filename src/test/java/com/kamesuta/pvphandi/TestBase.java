package com.kamesuta.pvphandi;

import org.bukkit.Server;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;

public abstract class TestBase {
    protected ServerMock server;
    protected PvPHandicapBalancer plugin;
    
    @BeforeEach
    public void setUp() {
        server = MockBukkit.mock();
        plugin = MockBukkit.load(PvPHandicapBalancer.class);
    }
    
    @AfterEach
    public void tearDown() {
        MockBukkit.unmock();
    }
}