/*******************************************************************************
 * Copyright 2026, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package toughasnails.mixin.client;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import toughasnails.api.TANAPI;
import toughasnails.client.gui.ThermoregulatorScreen;
import toughasnails.client.gui.WaterPurifierScreen;
import toughasnails.container.ThermoregulatorContainer;
import toughasnails.container.WaterPurifierMenu;

@Mixin(value = MenuScreens.class, remap = false)
public class MixinMenuScreens
{
    @Inject(method = "bootstrap", at=@At("TAIL"))
    private static void onBootstrap(WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> registry, CallbackInfo ci)
    {
        Registry.register(registry, Identifier.fromNamespaceAndPath(TANAPI.MOD_ID, "water_purifier"), (MenuScreens.ScreenConstructor<WaterPurifierMenu, WaterPurifierScreen>)WaterPurifierScreen::new);
        Registry.register(registry, Identifier.fromNamespaceAndPath(TANAPI.MOD_ID, "thermoregulator"), (MenuScreens.ScreenConstructor<ThermoregulatorContainer, ThermoregulatorScreen>)ThermoregulatorScreen::new);
    }
}
