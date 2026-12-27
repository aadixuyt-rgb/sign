package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Keyboard;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Unique
    private boolean signswapfix$cancelNextChar;

    @Unique
    private int signswapfix$suppressedKey = GLFW.GLFW_KEY_UNKNOWN;

    @Inject(method = "onKey", at = @At("HEAD"))
    private void signswapfix$swapHandsWhileEditingSign(long window, int key, int scanCode,
                                                        int action, int modifiers, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (!(client.currentScreen instanceof AbstractSignEditScreen)) {
            return;
        }

        if (!client.options.swapHandsKey.matchesKey(key, scanCode)) {
            return;
        }

        if (action == GLFW.GLFW_RELEASE) {
            if (signswapfix$suppressedKey == key) {
                signswapfix$cancelNextChar = false;
                signswapfix$suppressedKey = GLFW.GLFW_KEY_UNKNOWN;
            }
            return;
        }

        // Only act on the initial physical press, not key-repeat events.
        if (action != GLFW.GLFW_PRESS) {
            return;
        }

        signswapfix$cancelNextChar = true;
        signswapfix$suppressedKey = key;

        if (client.player != null && client.getNetworkHandler() != null) {
            client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                    PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                    client.player.getBlockPos(),
                    Direction.DOWN
            ));
        }
    }

    @Inject(method = "onChar", at = @At("HEAD"), cancellable = true)
    private void signswapfix$cancelBoundKeyCharacter(long window, int codePoint, int modifiers,
                                                      CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (signswapfix$cancelNextChar
                && client.currentScreen instanceof AbstractSignEditScreen) {
            signswapfix$cancelNextChar = false;
            signswapfix$suppressedKey = GLFW.GLFW_KEY_UNKNOWN;
            ci.cancel();
        }
    }
}
