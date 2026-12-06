package com.lordzura.deadbind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import net.minecraft.client.player.LocalPlayer;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import java.util.List;
import java.util.Random;

public class DeadBindClient implements ClientModInitializer {
	// making and storing the key
	private KeyMapping key;
	private InputConstants.Key originalKey;
	private LocalPlayer previousPlayer;

	@Override
	public void onInitializeClient() {

		// when world is entered
		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
			previousPlayer = client.player;
			assignKey(client);
		});

		// checking every tick
		ClientTickEvents.START_CLIENT_TICK.register(client -> {

			if (client.player == null || previousPlayer == null) return;
			if (client.player != previousPlayer){
				boolean died = previousPlayer.isDeadOrDying();

				previousPlayer = client.player;
				if (died){
					restoreKey();
					assignKey(client);
				}
			}
			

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

	private void restoreKey(){
		// check if theres key to restore
		if (key == null || originalKey == null)
			return;

		key.setKey(originalKey);

		KeyMapping.resetMapping();

		key.setDown(false);

		key = null;

		originalKey = null;
	}


	private void assignKey(Minecraft client){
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
		// save the assigned state of the key
		originalKey = KeyMappingHelper.getBoundKeyOf(key);
		// setting jumpkey to unbound key
		key.setKey(InputConstants.UNKNOWN);

		// added function to actually apply the mapping correctly
		KeyMapping.resetMapping();

		key.setDown(false);
	}
}
