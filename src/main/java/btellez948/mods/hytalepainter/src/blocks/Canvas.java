package btellez948.mods.hytalepainter.src.blocks;

import javax.annotation.Nullable;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import btellez948.mods.hytalepainter.HytalePainter;

public class Canvas implements Component<ChunkStore> {
    public static final BuilderCodec<? extends Component<ChunkStore>> CODEC;
    public static String Id = "Canvas";

    public Canvas() {}

    public static ComponentType getComponentType() {
        return HytalePainter.get().getComponentType(Canvas.class.getSimpleName());
    }

    @Nullable
    @Override
    public Component<ChunkStore> clone() {
        return new Canvas();
    }
    
    public void runBlockAction(int x, int y, int z, World world) {
        world.execute(() -> {
            world.setBlock(x, y, z, Id);
        });
    }

    static {
        CODEC = BuilderCodec.builder(Canvas.class, Canvas::new).build();
    }
}
