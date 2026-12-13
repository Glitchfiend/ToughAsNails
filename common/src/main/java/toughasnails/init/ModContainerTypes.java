/*******************************************************************************
 * Copyright 2021, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package toughasnails.init;

import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import toughasnails.api.TANAPI;
import toughasnails.api.container.TANContainerTypes;
import toughasnails.container.ThermoregulatorContainer;
import toughasnails.container.WaterPurifierMenu;

import java.util.function.BiConsumer;

public class ModContainerTypes
{
    public static void registerContainers(BiConsumer<Identifier, MenuType<?>> func)
    {
        TANContainerTypes.WATER_PURIFIER = register(func, "water_purifier", WaterPurifierMenu::new);
        TANContainerTypes.THERMOREGULATOR = register(func, "thermoregulator", ThermoregulatorContainer::new);
    }

    public static <T extends AbstractContainerMenu> MenuType<?> register(BiConsumer<Identifier, MenuType<?>> func, String name, MenuType.MenuSupplier<T> factory)
    {
        var menuType = new MenuType<>(factory, FeatureFlags.DEFAULT_FLAGS);
        func.accept(Identifier.fromNamespaceAndPath(TANAPI.MOD_ID, name), menuType);
        return menuType;
    }
}
