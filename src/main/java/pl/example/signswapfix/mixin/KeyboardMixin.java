package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.Keyboard;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    private void signswapfix$swapHandsWhileEditingSign(long window, int key, int scanCode,
                                                        int action, int modifiers, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (action != GLFW.GLFW_PRESS) {
            return;
        }

        if (!(client.currentScreen instanceof AbstractSignEditScreen)) {
            return;
        }

        if (!client.options.swapHandsKey.matchesKey(key, scanCode)) {
            return;
        }

        if (client.player == null || client.getNetworkHandler() == null) {
            return;
        }

        // Send the same native player-action packet as the vanilla offhand keybind.
        // This runs from the global keyboard callback, independently of sign text input.
        client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                BlockPos.ORIGIN,
                Direction.DOWN
        ));
    }
}
