package foo.starred.athen.mixin.mixins.feature.peekchat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import foo.starred.athen.modules.impl.general.PeekChat;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Gui.class)
public class GuiMixin {
    @WrapOperation(
        method = "extractChat",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/ChatComponent;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;IIILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;Z)V"
        )
    )

    private void athen$peekDisplayMode(
        ChatComponent instance,
        GuiGraphicsExtractor graphics,
        Font font,
        int ticks,
        int mouseX,
        int mouseY,
        ChatComponent.DisplayMode displayMode,
        boolean changeCursorOnInsertions,
        Operation<Void> original
    ) {
        original.call(
            instance,
            graphics,
            font,
            ticks,
            mouseX,
            mouseY,
            PeekChat.INSTANCE.peeking() ? ChatComponent.DisplayMode.FOREGROUND : displayMode,
            changeCursorOnInsertions
        );
    }
}
