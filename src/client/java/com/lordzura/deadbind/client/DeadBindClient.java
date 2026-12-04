package com.lordzura.deadbind.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.fabricmc.api.ClientModInitializer;

public class DeadBindClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// getting client instance
		Minecraft hackcraft = Minecraft.getInstance();
		// getting jumpkey
		KeyMapping jumpK = hackcraft.options.keyJump;
		// setting jumpkey to unbound key
		jumpK.setKey(InputConstants.UNKNOWN);
	}
}
