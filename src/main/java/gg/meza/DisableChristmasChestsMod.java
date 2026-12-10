package gg.meza;

import de.maxhenkel.configbuilder.ConfigBuilder;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class DisableChristmasChestsMod {
    public static final Path PATH = Paths.get("config/disable_christmas_chests.properties");
    public static ModConfig config = loadConfig();

    private DisableChristmasChestsMod() {
    }

    public static void toggleChristmas() {
        config = loadConfig();
        config.christmasEnabled.set(!config.christmasEnabled.get());
        config.christmasEnabled.saveSync();
    }

    private static ModConfig loadConfig() {
        return ConfigBuilder.builder(ModConfig::new).path(PATH).build();
    }
}
