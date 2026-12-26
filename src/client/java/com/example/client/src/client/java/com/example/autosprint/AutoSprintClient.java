package com.example.autosprint;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;

public class AutoSprintClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    private void onTick(Minecraft client) {
        LocalPlayer player = client.player;
        if (player == null || client.level == null || client.screen != null) {
            client.options.keySprint.setDown(false);
            return;
        }

        boolean canSprint = client.options.keyUp.isDown()
                && !player.isShiftKeyDown()
                && !player.isUsingItem()
                && !player.horizontalCollision
                && !player.hasEffect(MobEffects.BLINDNESS)
                && (player.getFoodData().getFoodLevel() > 6 || player.getAbilities().mayfly);

        client.options.keySprint.setDown(canSprint);

        if (canSprint && !player.isSprinting()) {
            player.setSprinting(true);
        }
    }
}
