package btellez948.mods.hytalepainter;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import btellez948.mods.hytalepainter.src.blocks.Canvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithCanvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithoutCanvas;
import btellez948.mods.hytalepainter.src.interactions.AddCanvasToTripodInteraction;
import btellez948.mods.hytalepainter.src.registers.ComponentEntry;
import btellez948.mods.hytalepainter.src.registers.InteractionEntry;

public class HytalePainter extends JavaPlugin {
    protected static HytalePainter instance;
    private final HashMap<String, ComponentType> componentTypes = new HashMap<>();
    public static HytaleLogger LOGGER;

    public HytalePainter(@Nonnull JavaPluginInit init) {
        super(init);
        instance = this;
        LOGGER = HytaleLogger.get(this.getName());
        LOGGER.atInfo().log(this.getName() + " version " + this.getManifest().getVersion().toString());
    }

    private <T extends Component<ChunkStore>> void registerEntry(ComponentEntry<T> entry) {
        ComponentType componentType = this.getChunkStoreRegistry().registerComponent(
            entry.clazz,
            entry.id,
            entry.codec
        );
        componentTypes.put(entry.name, componentType);
    }

    private void registerEntry(InteractionEntry entry) {
        this.getCodecRegistry(Interaction.CODEC).register(
            entry.id,
            entry.clazz,
            entry.codec
        );
    }

    @Override
    @Nullable
    public CompletableFuture<Void> preLoad() {
        return super.preLoad();
    }

    @Override
    @Nullable
    protected void setup() {
        LOGGER.atInfo().log("Setting up");
        try {
            LOGGER.atInfo().log("Setting up blocks");
            List<ComponentEntry<? extends Component<ChunkStore>>> BLOCKS = List.of(
                new ComponentEntry<>(TripodWithCanvas.class),
                new ComponentEntry<>(TripodWithoutCanvas.class),
                new ComponentEntry<>(Canvas.class)
            );
            for(ComponentEntry<? extends Component<ChunkStore>> entry: BLOCKS) {
                LOGGER.atInfo().log("Register block: " + entry.name + " as " + entry.id);
                this.registerEntry(entry);
            }
            LOGGER.atInfo().log("All blocks were set");
        } catch(Exception e) {
            LOGGER.atSevere().log("The blocks couldn't be registered.");
            e.printStackTrace();
        }
        try {
            LOGGER.atInfo().log("Setting up Interactions");
            List<InteractionEntry<? extends SimpleInstantInteraction>> INTERACTIONS = List.of(
                new InteractionEntry<>(AddCanvasToTripodInteraction.class)
            );
            for(InteractionEntry<? extends SimpleInstantInteraction> entry: INTERACTIONS) {
                LOGGER.atInfo().log("Register interaction: " + entry.name + " as " + entry.id);
                this.registerEntry(entry);
            }
        } catch(Exception e) {
            LOGGER.atSevere().log("The Interactions couldn't be registered.");
            e.printStackTrace();
        }
        LOGGER.atInfo().log("Set up");
    }

	@Override
    @Nullable
	protected void start() {
        LOGGER.atInfo().log("Starting");
        LOGGER.atInfo().log("Start!");
	}

    @Override
    @Nullable
    protected void shutdown() {
        LOGGER.atInfo().log("Shutting Down");
        LOGGER.atInfo().log("Shut Down");
    }

    public static HytalePainter get() {
        return instance;
    }

    public ComponentType getComponentType(String className) {
        return this.componentTypes.get(className);
    }
}
