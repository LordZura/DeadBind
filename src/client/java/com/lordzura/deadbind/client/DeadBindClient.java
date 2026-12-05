package com.lordzura.deadbind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.List;
import java.util.Random;

public class DeadBindClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		private KeyMapping key;
		// when world is entered
		ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.register((client, level) -> {
			// list of all the keys we will possibly disable
			List<KeyMapping> allKeys = List.of(
				client.options.keyJump,
				client.options.keyAttack,
				client.options.keyUse,
				client.options.keySprint,
				client.options.keyShift
			);

			Random random = new Random();
			int randomIndex = random.nextInt(allKeys.size());
			key = allKeys.get(randomIndex);
			// setting jumpkey to unbound key
			key.setKey(InputConstants.UNKNOWN);

			// added function to actually apply the mapping correctly
			KeyMapping.resetMapping();

			key.setDown(false);
		});

		// checking every tick
		ClientTickEvents.START_CLIENT_TICK.register(client -> {
			// check if key exists yet
			if (key == null)
				return;

			// if key is anything else than unbound, set it back to unbound.
			if (!key.isUnbound()){
				// same logic as above.
				key.setKey(InputConstants.UNKNOWN);
				KeyMapping.resetMapping();
				key.setDown(false);
			}
		});
	}

}
