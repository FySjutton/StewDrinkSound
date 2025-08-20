package avox.stewsound;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.sound.SoundListener;
import net.minecraft.sound.SoundEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StewSound implements ModInitializer {
    public static final String MOD_ID = "stewsound";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ClientLifecycleEvents.CLIENT_STARTED.register((client) -> {
            client.getSoundManager().registerListener((sound, soundSet) -> LOGGER.info(sound.toString()));
        });
    }
}
