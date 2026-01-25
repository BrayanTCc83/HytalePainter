package btellez948.mods.hytalepainter.src.systems;

import com.hypixel.hytale.component.AddReason;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.RemoveReason;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.RefSystem;
import com.hypixel.hytale.math.util.ChunkUtil;
import com.hypixel.hytale.server.core.modules.block.BlockModule;
import com.hypixel.hytale.server.core.universe.world.chunk.WorldChunk;
import com.hypixel.hytale.server.core.universe.world.storage.ChunkStore;

import btellez948.mods.hytalepainter.HytalePainter;
import btellez948.mods.hytalepainter.src.blocks.Canvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithCanvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithoutCanvas;

public class InitializerSystem extends RefSystem {
    @Override
    public void onEntityAdded(Ref ref, AddReason reason, Store store, CommandBuffer commandBuffer) {
        BlockModule.BlockStateInfo info = (BlockModule.BlockStateInfo) commandBuffer.getComponent(ref, BlockModule.BlockStateInfo.getComponentType());
        if (info == null) return;
        Component<ChunkStore> generator = (TripodWithCanvas) commandBuffer.getComponent(ref, HytalePainter.get().getComponentType(TripodWithCanvas.class.getSimpleName()));
        if(generator == null) {
            generator = (TripodWithoutCanvas) commandBuffer.getComponent(ref, HytalePainter.get().getComponentType(TripodWithoutCanvas.class.getSimpleName()));
        }
        if(generator == null) {
            generator = (Canvas) commandBuffer.getComponent(ref, HytalePainter.get().getComponentType(Canvas.class.getSimpleName()));
        }
        if (generator != null) {
            int x = ChunkUtil.xFromBlockInColumn(info.getIndex());
            int y = ChunkUtil.yFromBlockInColumn(info.getIndex());
            int z = ChunkUtil.zFromBlockInColumn(info.getIndex());
            WorldChunk worldChunk = (WorldChunk) commandBuffer.getComponent(info.getChunkRef(), WorldChunk.getComponentType());
            if (worldChunk != null) {
				worldChunk.setTicking(x, y, z, true);
            }
        }
    }

    @Override
    public void onEntityRemove(Ref ref, RemoveReason reason, Store store, CommandBuffer commandBuffer) {
    }

    @Override
    public Query getQuery() {
        return Query.and(BlockModule.BlockStateInfo.getComponentType());
    }
}