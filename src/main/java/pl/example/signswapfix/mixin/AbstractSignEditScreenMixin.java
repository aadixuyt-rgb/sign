package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractSignEditScreen.class)
public abstract class AbstractSignEditScreenMixin {
    @Unique
    private boolean signswapfix$cancelNextTypedCharacter;

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void signswapfix$handleOffhandKey(int keyCode, int scanCode, int modifiers,
                                               CallbackInfoReturnable<Boolean> cir) {
        // Clear a stale flag if the previous key did not produce a character event.
        signswapfix$cancelNextTypedCharacter = false;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.swapHandsKey.matchesKey(keyCode, scanCode)) {
            signswapfix$cancelNextTypedCharacter = true;

            // wasPressed() consumes the queued key press, avoiding repeated swaps
            // when the operating system sends key-repeat events.
            if (client.options.swapHandsKey.wasPressed()
                    && client.getNetworkHandler() != null && client.player != null) {
                client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                        PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                        BlockPos.ORIGIN,
                        Direction.DOWN
                ));
            }

            // Consume the keypress so the sign screen does not process it as text/input.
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
}
