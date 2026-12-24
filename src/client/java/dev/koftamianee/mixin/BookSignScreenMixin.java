package dev.koftamianee.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.BookSignScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BookSignScreen.class)
public abstract class BookSignScreenMixin {
	@Shadow
	@Final
	private BookEditScreen bookEditScreen;

	/**
	 * Esc on the signing screen returns to the editor instead of closing the book
	 * and discarding the edits. Pressing Esc again in the editor saves and closes.
	 */
	@Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
	private void escsaves$returnToEditorOnEscape(final KeyEvent event, final CallbackInfoReturnable<Boolean> cir) {
		BookSignScreen self = (BookSignScreen) (Object) this;

		if (event.isEscape() && self.shouldCloseOnEsc()) {
			Minecraft.getInstance().gui.setScreen(this.bookEditScreen);
			cir.setReturnValue(true);
		}
	}
}
