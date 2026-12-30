package com.velocity;

import net.minecraftforge.common.config.Configuration;
import java.io.File;

public final class VelocityConfig {
    private static Configuration config;
    private VelocityConfig() {}

    public static void load(File file) {
        config = new Configuration(file);
        sync();
    }

    public static void sync() {
        if (config == null) return;
        config.load();
        Main.SETTINGS.enabled = config.getBoolean("enabled", "general", true, "Enable the Velocity module");
        Main.SETTINGS.horizontalEnabled = config.getBoolean("horizontalEnabled", "horizontal", true, "Process horizontal impulses");
        Main.SETTINGS.horizontal = (float) config.get("horizontal", "horizontal", 0.80D, "Horizontal multiplier", 0.0D, 1.0D).getDouble();
        Main.SETTINGS.verticalEnabled = config.getBoolean("verticalEnabled", "vertical", true, "Process vertical impulses");
        Main.SETTINGS.vertical = (float) config.get("vertical", "vertical", 0.80D, "Vertical multiplier", 0.0D, 1.0D).getDouble();
        String mode = config.getString("mode", "general", "SCALE", "Impulse processing mode");
        try { Main.SETTINGS.mode = VelocityMode.valueOf(mode); }
        catch (IllegalArgumentException ignored) { Main.SETTINGS.mode = VelocityMode.SCALE; }
        if (config.hasChanged()) config.save();
    }

    public static void save() {
        if (config == null) return;
        config.get("general", "enabled", true).set(Main.SETTINGS.enabled);
        config.get("general", "mode", "SCALE").set(Main.SETTINGS.mode.name());
        config.get("horizontal", "horizontalEnabled", true).set(Main.SETTINGS.horizontalEnabled);
        config.get("horizontal", "horizontal", 0.80D).set((double) Main.SETTINGS.horizontal);
        config.get("vertical", "verticalEnabled", true).set(Main.SETTINGS.verticalEnabled);
        config.get("vertical", "vertical", 0.80D).set((double) Main.SETTINGS.vertical);
        config.save();
    }
}
