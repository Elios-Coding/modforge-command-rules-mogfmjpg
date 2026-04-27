package com.modforge.commandrules;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommandRulesMod implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("command-rules-mogfmjpg");

    @Override
    public void onInitializeClient() {
        try {
            LOGGER.info("DropMultiplier (commandrules) client mod loaded.");
        } catch (Throwable t) {
            LOGGER.error("Failed during client initialization", t);
        }
    }
}
