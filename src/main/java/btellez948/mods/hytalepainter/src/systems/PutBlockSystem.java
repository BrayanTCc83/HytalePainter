package btellez948.mods.hytalepainter.src.systems;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.system.tick.EntityTickingSystem;
import com.hypixel.hytale.server.core.universe.world.chunk.WorldChunk;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;
import com.hypixel.hytale.server.core.asset.type.blocktick.BlockTickStrategy;
import com.hypixel.hytale.server.core.universe.world.chunk.BlockComponentChunk;
import com.hypixel.hytale.server.core.universe.world.chunk.section.BlockSection;
import com.hypixel.hytale.server.core.universe.world.chunk.section.ChunkSection;

import btellez948.mods.hytalepainter.src.blocks.Canvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithCanvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithoutCanvas;

public class PutBlockSystem extends EntityTickingSystem {
    private static final Query QUERY = Query.and(BlockSection.getComponentType(), ChunkSection.getComponentType());

    public void tick(float dt, int index, @Nonnull ArchetypeChunk archetypeChunk, @Nonnull Store store, @Nonnull CommandBuffer commandBuffer) {
        BlockSection blocks = (BlockSection) archetypeChunk.getComponent(index, BlockSection.getComponentType());

        assert blocks != null;

        if (blocks.getTickingBlocksCountCopy() != 0) {
            ChunkSection section = (ChunkSection) archetypeChunk.getComponent(index, ChunkSection.getComponentType());

            assert section != null;

            BlockComponentChunk blockComponentChunk = (BlockComponentChunk) commandBuffer.getComponent(section.getChunkColumnReference(), BlockComponentChunk.getComponentType());

            assert blockComponentChunk != null;

            blocks.forEachTicking(blockComponentChunk, commandBuffer, section.getY(), (blockComponentChunk1, commandBuffer1, localX, localY, localZ, blockId) ->
            {
                Ref<ChunkStore> blockRef = blockComponentChunk1.getEntityReference(ChunkUtil.indexBlockInColumn(localX, localY, localZ));
                if (blockRef == null) {
                    return BlockTickStrategy.IGNORED;
                } else {
                    TripodWithCanvas tripodWithCanvasInstance = (TripodWithCanvas) commandBuffer1.getComponent(blockRef, TripodWithCanvas.getComponentType());
                    if (tripodWithCanvasInstance != null) {
                        WorldChunk worldChunk = (WorldChunk) commandBuffer.getComponent(section.getChunkColumnReference(), WorldChunk.getComponentType());

                        int globalX = localX + (worldChunk.getX() * 32);
                        int globalZ = localZ + (worldChunk.getZ() * 32);

                        tripodWithCanvasInstance.runBlockAction(globalX, localY, globalZ, worldChunk.getWorld());
                        return BlockTickStrategy.CONTINUE;
                    }
                    TripodWithoutCanvas tripodWithoutCanvasInstance = (TripodWithoutCanvas) commandBuffer1.getComponent(blockRef, TripodWithoutCanvas.getComponentType());
                    if (tripodWithoutCanvasInstance != null) {
                        WorldChunk worldChunk = (WorldChunk) commandBuffer.getComponent(section.getChunkColumnReference(), WorldChunk.getComponentType());

                        int globalX = localX + (worldChunk.getX() * 32);
                        int globalZ = localZ + (worldChunk.getZ() * 32);

                        tripodWithoutCanvasInstance.runBlockAction(globalX, localY, globalZ, worldChunk.getWorld());
                        return BlockTickStrategy.CONTINUE;
                    }
                    Canvas canvasInstance = (Canvas) commandBuffer1.getComponent(blockRef, Canvas.getComponentType());
                    if (canvasInstance != null) {
                        WorldChunk worldChunk = (WorldChunk) commandBuffer.getComponent(section.getChunkColumnReference(), WorldChunk.getComponentType());

                        int globalX = localX + (worldChunk.getX() * 32);
                        int globalZ = localZ + (worldChunk.getZ() * 32);

                        tripodWithCanvasInstance.runBlockAction(globalX, localY, globalZ, worldChunk.getWorld());
                        return BlockTickStrategy.CONTINUE;
                    }
                    return BlockTickStrategy.IGNORED;
                }
            });
        }
    }

    @Nullable
    public Query getQuery() {
        return QUERY;
    }
}