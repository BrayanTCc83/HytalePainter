package btellez948.mods.hytalepainter.src.blocks;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

import javax.annotation.Nullable;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.math.vector.Vector3i;
import com.hypixel.hytale.protocol.BlockPosition;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.BlockType;
import com.hypixel.hytale.server.core.asset.type.blocktype.config.Rotation;
import com.hypixel.hytale.server.core.asset.type.buildertool.config.BlockTypeListAsset;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.accessor.LocalCachedChunkAccessor;
import com.hypixel.hytale.server.core.universe.world.chunk.WorldChunk;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import btellez948.mods.hytalepainter.HytalePainter;

public class TripodWithoutCanvas implements Component<ChunkStore> {
    public static final BuilderCodec<? extends Component<ChunkStore>> CODEC;
    public static String Id = "Tripod_Without_Canvas";
    public static final HytaleLogger LOGGER = HytaleLogger.get(HytalePainter.class.getName());

    public TripodWithoutCanvas() {}

    public static ComponentType getComponentType() {
        return HytalePainter.get().getComponentType(TripodWithoutCanvas.class.getSimpleName());
    }

    @Nullable
    @Override
    public Component<ChunkStore> clone() {
        return new TripodWithoutCanvas();
    }
    
    public static void replaceTripodWihoutCanvasWithTripodWithCanvas(BlockPosition blockPosition, World world, Player player) {
        BlockType blockType = world.getBlockType(blockPosition.x, blockPosition.y, blockPosition.z);
        if(!blockType.getId().equals(Id)) {
            return;
        }
        int rotationIndex = world.getBlockRotationIndex(blockPosition.x, blockPosition.y, blockPosition.z);
        world.setBlock(blockPosition.x, blockPosition.y, blockPosition.z, TripodWithCanvas.Id);
        CompletableFuture<WorldChunk> completableWorldChunk = world.getChunkAsync(blockPosition.x, blockPosition.z);
        
        completableWorldChunk.thenAccept((WorldChunk worldChunk) -> {
            LOGGER.atInfo().log("Set " + TripodWithCanvas.Id + " at position: X = " + blockPosition.x + ", Y = "  + blockPosition.y + ", Z = " + blockPosition.z);
            int blockId = worldChunk.getBlock(blockPosition.x, blockPosition.y, blockPosition.z);
            BlockType newBlockType = worldChunk.getBlockType(blockPosition.x, blockPosition.y, blockPosition.z);
            int filler = worldChunk.getFiller(blockPosition.x, blockPosition.y, blockPosition.z);
            worldChunk.setBlock(blockPosition.x, blockPosition.y, blockPosition.z, blockId, newBlockType, rotationIndex, filler, 0);
        });
    }

    static {
        CODEC = BuilderCodec.builder(TripodWithoutCanvas.class, TripodWithoutCanvas::new).build();
    }
}
