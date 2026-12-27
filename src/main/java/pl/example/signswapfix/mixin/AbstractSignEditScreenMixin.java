package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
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
            signswapfix$cancelNextTypedCharacter = true;

            // Prevent OS key-repeat from performing multiple swaps while F is held.
            if (!signswapfix$swapKeyHeld) {
                signswapfix$swapKeyHeld = true;
                signswapfix$heldKeyCode = keyCode;

                if (client.player != null && client.interactionManager != null) {
                    // A sign editor does not have its own container. Use the player's
                    // inventory handler and SWAP the selected hotbar slot with offhand.
                    // This is the same inventory operation used by container screens.
                    client.interactionManager.clickSlot(
                            client.player.playerScreenHandler.syncId,
                            PlayerScreenHandler.OFFHAND_ID,
                            client.player.getInventory().selectedSlot,
                            SlotActionType.SWAP,
                            client.player
                    );
                }
            }

            // Consume the key so the sign editor does not insert the character.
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

        // A printable character callback is delivered before the next screen tick.
        signswapfix$cancelNextTypedCharacter = false;
    }
}
