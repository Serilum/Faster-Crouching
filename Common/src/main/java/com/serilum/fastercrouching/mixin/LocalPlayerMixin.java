package com.serilum.fastercrouching.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LocalPlayer.class, priority = 1001)
public class LocalPlayerMixin {
	@Inject(method = "isMovingSlowly()Z", at = @At(value = "HEAD"), cancellable = true)
	public void isMovingSlowly(CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}
}
