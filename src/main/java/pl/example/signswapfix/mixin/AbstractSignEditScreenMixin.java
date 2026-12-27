package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin {
    @Unique
    private boolean signswapfix$swapKeyHeld;

    @Unique
    private int signswapfix$heldKeyCode = -1;

    @Unique
    private boolean signswapfix$cancelNextTypedCharacter;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void signswapfix$handleOffhandKey(int keyCode, int scanCode, int modifiers,
                                               CallbackInfoReturnable<Boolean> cir) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.options.swapHandsKey.matchesKey(keyCode, scanCode)) {
            // The sign editor has no inventory slots to click. Send Minecraft's
            // native swap-hands player-action packet directly to the server.
            signswapfix$cancelNextTypedCharacter = true;

            // keyPressed can receive repeat events while the key is held.
            if (!signswapfix$swapKeyHeld) {
                signswapfix$swapKeyHeld = true;
                signswapfix$heldKeyCode = keyCode;

                if (client.player != null && client.getNetworkHandler() != null) {
                    client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                            PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                            client.player.getBlockPos(),
                            Direction.DOWN
                    ));
                }
            }

            // Consume the keypress so F is not inserted into the sign text.
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "charTyped", at = @At("HEAD"), cancellable = true)
    private void signswapfix$cancelSwapKeyCharacter(char chr, int modifiers,
                                                     CallbackInfoReturnable<Boolean> cir) {
        if (signswapfix$cancelNextTypedCharacter) {
            signswapfix$cancelNextTypedCharacter = false;
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void signswapfix$resetKeyStateWhenReleased(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (signswapfix$swapKeyHeld
                && signswapfix$heldKeyCode >= 0
                && !InputUtil.isKeyPressed(client.getWindow().getHandle(), signswapfix$heldKeyCode)) {
            signswapfix$swapKeyHeld = false;
            signswapfix$heldKeyCode = -1;
        }

        // If no character callback arrived since the previous tick, discard
        // the pending suppression flag so it cannot eat the next unrelated key.
        signswapfix$cancelNextTypedCharacter = false;
    }
}
