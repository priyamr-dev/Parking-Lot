package com.parkinglot.model;

/**
 * Enum representing different zone types in the parking facility.
 */
public enum ZoneType {
    STANDARD("Standard Zone"),
    VIP("VIP Zone");
    
    private final String displayName;
    
    /**
     * Creates a new ZoneType with display name.
     * 
     * @param displayName the human-readable name
     */
    ZoneType(String displayName) {
        this.displayName = displayName;
    }
    
    /**
     * Gets the display name of the zone type.
     * 
     * @return the display name
     */
    public String getDisplayName() {
        return displayName;
    }
}