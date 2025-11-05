package com.housushigen.livestatus;

import com.housushigen.livestatus.commands.LiveCommand;
import com.housushigen.livestatus.manager.LiveStatusManager;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LiveStatusMod implements ModInitializer {
    public static final String MOD_ID = "livestatus";
    public static final LiveStatusManager LIVE_STATUS_MANAGER = new LiveStatusManager();
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Live Status Mod initialized");

        // Register commands
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            LiveCommand.register(dispatcher);
            LOGGER.info("Registered /live command");
        });
    }
}
