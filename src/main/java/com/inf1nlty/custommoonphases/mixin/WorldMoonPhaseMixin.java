package com.inf1nlty.custommoonphases.mixin;

import com.inf1nlty.custommoonphases.moon.CustomMoonPhaseResolver;
import com.inf1nlty.custommoonphases.moon.MoonPhaseSyncState;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class WorldMoonPhaseMixin {

    @Shadow
    public abstract boolean isOverworld();

    @Shadow
    public abstract long getTotalWorldTime();

    @Inject(method = "isBloodMoon(JZ)Z", at = @At("HEAD"), cancellable = true)
    private static void custommoonphases$isBloodMoon(long unadjustedTick, boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setStaticMoonResult(unadjustedTick, exclusivelyAtNight, CustomMoonPhaseResolver.BLOOD, cir);
    }

    @Inject(method = "isBloodMoon(Z)Z", at = @At("HEAD"), cancellable = true)
    private void custommoonphases$isBloodMoon(boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setWorldMoonResult(exclusivelyAtNight, CustomMoonPhaseResolver.BLOOD, cir);
    }

    @Inject(method = "isBlueMoon(JZ)Z", at = @At("HEAD"), cancellable = true)
    private static void custommoonphases$isBlueMoon(long unadjustedTick, boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setStaticMoonResult(unadjustedTick, exclusivelyAtNight, CustomMoonPhaseResolver.BLUE, cir);
    }

    @Inject(method = "isBlueMoon(Z)Z", at = @At("HEAD"), cancellable = true)
    private void custommoonphases$isBlueMoon(boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setWorldMoonResult(exclusivelyAtNight, CustomMoonPhaseResolver.BLUE, cir);
    }

    @Inject(method = "isHarvestMoon(JZ)Z", at = @At("HEAD"), cancellable = true)
    private static void custommoonphases$isHarvestMoon(long unadjustedTick, boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setStaticMoonResult(unadjustedTick, exclusivelyAtNight, CustomMoonPhaseResolver.HARVEST, cir);
    }

    @Inject(method = "isHarvestMoon(Z)Z", at = @At("HEAD"), cancellable = true)
    private void custommoonphases$isHarvestMoon(boolean exclusivelyAtNight, CallbackInfoReturnable<Boolean> cir) {
        custommoonphases$setWorldMoonResult(exclusivelyAtNight, CustomMoonPhaseResolver.HARVEST, cir);
    }

    @Unique
    private static void custommoonphases$setStaticMoonResult(long unadjustedTick, boolean exclusivelyAtNight, int phase, CallbackInfoReturnable<Boolean> cir) {
        if (MoonPhaseSyncState.isCustomScheduleEnabled()) {
            cir.setReturnValue(CustomMoonPhaseResolver.isActive(unadjustedTick, exclusivelyAtNight, phase));
        }
    }

    @Unique
    private void custommoonphases$setWorldMoonResult(boolean exclusivelyAtNight, int phase, CallbackInfoReturnable<Boolean> cir) {
        if (MoonPhaseSyncState.isCustomScheduleEnabled()) {
            cir.setReturnValue(this.isOverworld() && CustomMoonPhaseResolver.isActive(this.getTotalWorldTime(), exclusivelyAtNight, phase));
        }
    }
}
