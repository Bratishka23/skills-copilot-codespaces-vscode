package com.example.doublejumpmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class DoubleJumpModClient implements ClientModInitializer {
    private static KeyBinding doubleJumpKey;
    private static boolean canDoubleJump = false;
    private static boolean wasJumping = false;

    @Override
    public void onInitializeClient() {
        // Регистрируем клавишу G для активации двойного прыжка
        doubleJumpKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.doublejumpmod.doublejump",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.doublejumpmod"
        ));

        // Обработка событий тика клиента
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean isJumping = client.options.jumpKey.isPressed();
            boolean isDoubleJumpKeyPressed = doubleJumpKey.wasPressed();

            // Проверяем, находится ли игрок в воздухе
            boolean isInAir = !client.player.isOnGround();

            if (isInAir && isDoubleJumpKeyPressed && canDoubleJump) {
                // Выполняем двойной прыжок
                client.player.jump();
                canDoubleJump = false;
            }

            // Сбрасываем возможность двойного прыжка, когда игрок на земле
            if (!isInAir) {
                canDoubleJump = true;
            }

            wasJumping = isJumping;
        });
    }
}
