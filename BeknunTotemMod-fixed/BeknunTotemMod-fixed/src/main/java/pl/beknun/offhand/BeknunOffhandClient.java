package pl.beknun.offhand;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

public final class BeknunOffhandClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("beknunoffhand", "main")
    );

    private static final KeyMapping SWAP_TOTEM_KEY = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                    "key.beknunoffhand.swap_totem",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_C,
                    CATEGORY
            )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (SWAP_TOTEM_KEY.consumeClick()) {
                swapTotem(client);
            }
        });
    }

    private static void swapTotem(Minecraft client) {
        if (client.player == null || client.gameMode == null
                || !(client.screen instanceof InventoryScreen)) {
            return;
        }

        var player = client.player;
        var handler = player.inventoryMenu;

        // Player inventory indices 0-8 are hotbar slots 36-44 in the open inventory;
        // indices 9-35 map directly to menu slots 9-35.
        for (int inventoryIndex = 0; inventoryIndex < 36; inventoryIndex++) {
            if (!player.getInventory().getItem(inventoryIndex).is(Items.TOTEM_OF_UNDYING)) {
                continue;
            }

            int menuSlot = inventoryIndex < 9 ? 36 + inventoryIndex : inventoryIndex;
            client.gameMode.handleInventoryMouseClick(
                    handler.containerId,
                    menuSlot,
                    40, // Vanilla's offhand swap button.
                    ClickType.SWAP,
                    player
            );
            player.displayClientMessage(Component.literal("BeknunOffhand: Totem swapped!"), true);
            return;
        }

        player.displayClientMessage(Component.literal("BeknunOffhand: No totem in inventory."), true);
    }
}
