package com.parkinglot.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ZoneType enum.
 */
class ZoneTypeTest {
    
    @Test
    void testZoneTypeValues() {
        // Test that all expected zone types exist
        assertEquals(2, ZoneType.values().length);
        assertNotNull(ZoneType.STANDARD);
        assertNotNull(ZoneType.VIP);
    }
    
    @Test
    void testDisplayNames() {
        // Test display names
        assertEquals("Standard Zone", ZoneType.STANDARD.getDisplayName());
        assertEquals("VIP Zone", ZoneType.VIP.getDisplayName());
    }
    
    @Test
    void testEnumOrdering() {
        // Test that enum values can be compared (useful for priority ordering)
        ZoneType[] values = ZoneType.values();
        assertEquals(ZoneType.STANDARD, values[0]);
        assertEquals(ZoneType.VIP, values[1]);
    }
}