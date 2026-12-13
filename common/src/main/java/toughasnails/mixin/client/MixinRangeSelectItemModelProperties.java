/*******************************************************************************
 * Copyright 2024, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package toughasnails.mixin.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toughasnails.client.item.TemperatureProperty;

@Mixin(value = RangeSelectItemModelProperties.class, remap = false)
public class MixinRangeSelectItemModelProperties
{
    @Inject(method = "bootstrap", at=@At("TAIL"))
    private static void onBootstrap(WritableRegistry<MapCodec<? extends RangeSelectItemModelProperty>> registry, CallbackInfo ci)
    {
        Registry.register(registry, Identifier.withDefaultNamespace("temperature"), TemperatureProperty.CODEC);
    }
}
