package com.lordzura.deadbind;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeadBind implements ModInitializer {
	public static final String MOD_ID = "deadbind";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("DeadBind initialized");
	}
}
