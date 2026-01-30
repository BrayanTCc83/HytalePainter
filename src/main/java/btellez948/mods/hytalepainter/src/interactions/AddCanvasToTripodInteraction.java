package btellez948.mods.hytalepainter.src.interactions;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.protocol.BlockPosition;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.protocol.InteractionState;
import com.hypixel.hytale.protocol.InteractionType;
import com.hypixel.hytale.server.core.entity.InteractionContext;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.modules.interaction.interaction.CooldownHandler;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import btellez948.mods.hytalepainter.HytalePainter;
import btellez948.mods.hytalepainter.src.blocks.Canvas;
import btellez948.mods.hytalepainter.src.blocks.TripodWithoutCanvas;

public class AddCanvasToTripodInteraction extends SimpleInstantInteraction {
    public static final BuilderCodec<AddCanvasToTripodInteraction> CODEC = BuilderCodec.builder(
        AddCanvasToTripodInteraction.class, AddCanvasToTripodInteraction::new, SimpleInstantInteraction.CODEC
    ).build();
    public static String Id = "Add_Canvas_To_Tripod";
    public static final HytaleLogger LOGGER = HytaleLogger.get(HytalePainter.class.getName());

    @Override
    protected void firstRun(InteractionType interactionType, InteractionContext interactionContext, CooldownHandler cooldownHandler) {
        CommandBuffer<EntityStore> commandBuffer = interactionContext.getCommandBuffer();
        if (commandBuffer == null) {
            LOGGER.atInfo().log("CommandBuffer is null");
            interactionContext.getState().state = InteractionState.Failed;
            return;
        }

        World world = commandBuffer.getExternalData().getWorld();
        Ref<EntityStore> ref = interactionContext.getEntity();
        Player player = commandBuffer.getComponent(ref, Player.getComponentType());
        if (player == null) {
            interactionContext.getState().state = InteractionState.Failed;
            LOGGER.atInfo().log("Player is null");
            return;
        }

        LOGGER.atInfo().log("Executing interaction " + AddCanvasToTripodInteraction.Id);
        ItemStack itemStack = interactionContext.getHeldItem();
        if(itemStack == null || itemStack.isEmpty()) {
            LOGGER.atInfo().log("Player has no item at hand");
            interactionContext.getState().state = InteractionState.Skip;
            return;
        }

        String itemId = itemStack.getItemId();
        LOGGER.atInfo().log("Tryes to use item " + itemId);
        if(!itemId.equals(Canvas.Id)) {
            LOGGER.atInfo().log("The item that use player is not " + Canvas.Id);
            interactionContext.getState().state = InteractionState.Skip;
            return;
        }

        if(player.getGameMode() != GameMode.Creative) {
            int quantity = itemStack.getQuantity();
            byte slot = interactionContext.getHeldItemSlot();
            ItemStack newItemStack = itemStack.withQuantity(quantity - 1);
            interactionContext.getHeldItemContainer().setItemStackForSlot(slot, newItemStack);
            LOGGER.atInfo().log("Remove 1 item from Stack of " + Canvas.Id + " from " + quantity + " to " + (quantity - 1));
        }

        BlockPosition blockPosition = interactionContext.getTargetBlock();
        TripodWithoutCanvas.replaceTripodWihoutCanvasWithTripodWithCanvas(blockPosition, world, player);
    }
}
