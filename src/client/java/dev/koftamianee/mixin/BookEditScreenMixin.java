package dev.koftamianee.mixin;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BookEditScreen.class)
public abstract class BookEditScreenMixin {
	@Inject(method = "keyPressed", at = @At("HEAD"))
	private void escsaves$saveOnEscape(final KeyEvent event, final CallbackInfoReturnable<Boolean> cir) {
		if (event.isEscape() && ((Screen) (Object) this).shouldCloseOnEsc()) {
			((BookEditScreenInvoker) this).escsaves$saveChanges();
		}
	}
}
