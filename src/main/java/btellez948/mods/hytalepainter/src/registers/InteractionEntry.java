package btellez948.mods.hytalepainter.src.registers;

import com.hypixel.hytale.server.core.modules.interaction.interaction.config.SimpleInstantInteraction;

public class InteractionEntry<T extends SimpleInstantInteraction> extends GenericEntry<T> {
    public InteractionEntry(Class<T> clazz) throws NoSuchFieldException, IllegalAccessException {
        super(clazz);
    }
}
