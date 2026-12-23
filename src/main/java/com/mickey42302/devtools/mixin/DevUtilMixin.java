package com.mickey42302.devtools.mixin;

import net.minecraft.util.DevUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({DevUtil.class})
public abstract class DevUtilMixin {
    @Shadow
    @Mutable
    public static boolean IS_RUNNING_IN_IDE;

    @Inject(method = {"<clinit>"}, at = {@At("TAIL")})
    private static void devtools$clinit(CallbackInfo ci) {
        IS_RUNNING_IN_IDE = true;
    }
}
