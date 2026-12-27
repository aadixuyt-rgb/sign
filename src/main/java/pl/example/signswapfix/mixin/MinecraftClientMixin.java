package pl.example.signswapfix.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow
    public net.minecraft.client.gui.screen.Screen currentScreen;

    @Inject(method = "handleInputEvents", at = @At("HEAD"))
    private void signswapfix$handleOffhandKeyOnSign(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;

        if (!(this.currentScreen instanceof AbstractSignEditScreen)) {
            return;
        }

        if (client.player == null || client.getNetworkHandler() == null) {
            return;
        }

        // Consume queued presses only while editing a sign. This is the same
        // KeyBinding queue Minecraft uses for normal keybind handling, but the
        // vanilla handler would otherwise miss the press while the sign screen
        // consumes the F key as text input.
        while (client.options.swapHandsKey.wasPressed()) {
            client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                    PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                    BlockPos.ORIGIN,
                    Direction.DOWN
            ));
        }
    }
}
