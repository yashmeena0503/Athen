package foo.starred.athen.mixin.mixins.feature.peekchat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import foo.starred.athen.modules.impl.general.PeekChat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChatComponent.class)
public class ChatComponentMixin {
    @WrapOperation(
        method = "getHeight()I",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/ChatComponent;getHeight(D)I"
        )
    )

    private int athen$peekHeight(double pct, Operation<Integer> original) {
        return original.call(
            PeekChat.INSTANCE.peeking()
                ? Minecraft.getInstance().options.chatHeightFocused().get()
                : pct
        );
    }
}
