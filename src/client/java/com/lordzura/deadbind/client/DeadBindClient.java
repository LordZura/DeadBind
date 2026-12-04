package com.lordzura.deadbind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;

import java.util.List;
import java.util.Random;

public class DeadBindClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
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
			KeyMapping key = allKeys.get(randomIndex);
			// setting jumpkey to unbound key
			key.setKey(InputConstants.UNKNOWN);

			// added function to actually apply the mapping correctly
			KeyMapping.resetMapping();

			key.setDown(false);

			System.out.println("key used: " + key.getName());
		});
	}

}
