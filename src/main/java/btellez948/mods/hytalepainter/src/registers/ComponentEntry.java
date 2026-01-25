package btellez948.mods.hytalepainter.src.registers;

import java.lang.reflect.Field;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

public class ComponentEntry<T extends Component<ChunkStore>> {
    public final Class<T> clazz;
    public final String name;
    public final String id;
    public final BuilderCodec<T> codec;

    public ComponentEntry(Class<T> clazz) throws NoSuchFieldException, IllegalAccessException {
        this.clazz = clazz;
        this.name = clazz.getSimpleName();
        Field codecField = clazz.getDeclaredField("CODEC");
        codecField.setAccessible(true);
        codec = (BuilderCodec<T>) codecField.get(null);
        Field idField = clazz.getDeclaredField("Id");
        idField.setAccessible(true);
        id = (String) idField.get(null);
    }
}
