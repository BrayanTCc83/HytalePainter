package btellez948.mods.hytalepainter;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

public class HytalePainter extends JavaPlugin {
    public HytalePainter(JavaPluginInit init) {
        super(init);
    }

    public static final HytaleLogger LOGGER = HytaleLogger.get("HytalePainter");

    @Override
    protected void setup() {
        LOGGER.atInfo().log("HytalePainter setup!");
    }
}
