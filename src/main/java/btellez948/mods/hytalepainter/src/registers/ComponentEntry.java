package btellez948.mods.hytalepainter.src.registers;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

public class ComponentEntry<T extends Component<ChunkStore>> extends GenericEntry<T> {
    public ComponentEntry(Class<T> clazz) throws NoSuchFieldException, IllegalAccessException {
        super(clazz);
    }
}
