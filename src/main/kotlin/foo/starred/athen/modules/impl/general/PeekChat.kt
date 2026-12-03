@file:Suppress("Unused")

package foo.starred.athen.modules.impl.general

import com.mojang.blaze3d.platform.InputConstants
import foo.starred.athen.annotations.impl.LoadableAthenModule
import foo.starred.athen.modules.Module
import foo.starred.kontext.abstraction.gui.MinecraftGui
import foo.starred.kontext.abstraction.input.impl.GenericInputState

@LoadableAthenModule
object PeekChat : Module(
    "Peek chat",
    "Hold a key to peek at the chat without opening the text input!",
    GENERAL
) {
    private val bind by config.keybind("Peek keybind", InputConstants.UNKNOWN.value)
    private val guis by config.switch("Work in GUIs", false)

    // Read by uh mixins every frame
    fun peeking(): Boolean {
        if (!enabled || bind == InputConstants.UNKNOWN) return false
        if (!GenericInputState.pressed(bind)) return false

        return MinecraftGui.screen == null || guis
    }
}
