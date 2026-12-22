
package pl.beknun.offhand;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

public class BeknunOffhandClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(
                    ResourceLocation.fromNamespaceAndPath(
                            "beknunoffhand", "main"
                    )
            );

    private static final KeyMapping SWAP_KEY =
            KeyBindingHelper.registerKeyBinding(
                    new KeyMapping(
                            "key.beknunoffhand.swap",
                            InputConstants.Type.KEYSYM,
                            GLFW.GLFW_KEY_C,
                            CATEGORY
                    )
            );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (SWAP_KEY.consumeClick()) {
                swapTotem(client);
            }
        });
    }

    private void swapTotem(Minecraft client) {
        if (client.player == null ||
                client.gameMode == null ||
                !(client.screen instanceof InventoryScreen)) {
            return;
        }

        var player = client.player;

        for (int i = 0; i < 36; i++) {
            if (!player.getInventory().getItem(i)
                    .is(Items.TOTEM_OF_UNDYING)) {
                continue;
            }

            int slot = i < 9 ? 36 + i : i;

            client.gameMode.handleInventoryMouseClick(
                    player.inventoryMenu.containerId,
                    slot,
                    40,
                    ClickType.SWAP,
                    player
            );

            player.displayClientMessage(
                    Component.literal("§6BeknunOffhand §a» Totem equipped!"),
                    true
            );
            return;
        }

        player.displayClientMessage(
                Component.literal("§6BeknunOffhand §c» No totem found!"),
                true
        );
    }
}
