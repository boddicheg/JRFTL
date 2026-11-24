package at.xander.jrftl;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

final class Config {
    static boolean loadHardMode() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("jrftl.properties");
        Properties properties = new Properties();
        try {
            if (Files.notExists(path)) {
                Files.createDirectories(path.getParent());
                try {
                    Files.writeString(path, """
                        # In Hard Mode, craft four rotten flesh into Prepared Flesh before cooking it.
                        # Restart Minecraft or the dedicated server after changing this setting.
                        enableHardMode=false
                        """, StandardOpenOption.CREATE_NEW);
                } catch (FileAlreadyExistsException ignored) {
                    // Another instance created the config. Read the file below.
                }
            }
            try (var reader = Files.newBufferedReader(path)) {
                properties.load(reader);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read or create " + path, e);
        }

        String value = properties.getProperty("enableHardMode", "false").strip();
        return switch (value) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalStateException("enableHardMode must be true or false in " + path);
        };
    }
}
