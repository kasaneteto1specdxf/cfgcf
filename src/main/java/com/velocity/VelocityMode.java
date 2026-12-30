package com.velocity;

public enum VelocityMode {
    SCALE("Scale"),
    REDUCE("Reduce"),
    LIMIT("Limit");

    private final String displayName;
    VelocityMode(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }

    public VelocityMode next() {
        VelocityMode[] values = values();
        return values()[(ordinal() + 1) % values.length];
    }
}
