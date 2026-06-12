package com.suzuran.chain;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SuzuranChainMod implements ModInitializer {
    public static final String MOD_ID = "suzuran-chain-root";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("Suzuran Chain Root initializing...");
        
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            SuzuranCommand.register(dispatcher);
        });
        
        LOGGER.info("Suzuran Chain Root initialized successfully!");
    }
}
