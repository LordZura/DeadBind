package com.lordzura.deadbind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;

public class DeadBindClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// when world is entered
		ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.register((client, level) -> {
			// getting client instance
			Minecraft hackcraft = Minecraft.getInstance();
			// getting jumpkey
			KeyMapping jumpK = hackcraft.options.keyJump;
			// setting jumpkey to unbound key
			jumpK.setKey(InputConstants.UNKNOWN);

			// added function to actually apply the mapping correctly

			KeyMapping.resetMapping();

			jumpK.setDown(false);
		});
	}

}
