/************************************************************************even*******
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package toughasnails.neoforge.datagen;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import toughasnails.core.ToughAsNails;
import toughasnails.init.ModEnchantments;
import toughasnails.neoforge.datagen.loot.TANLootTableProvider;
import toughasnails.neoforge.datagen.model.TANEquipmentAssetProvider;
import toughasnails.neoforge.datagen.model.TANModelProvider;
import toughasnails.neoforge.datagen.provider.*;

@EventBusSubscriber(modid = ToughAsNails.MOD_ID)
public class DataGenerationHandler
{
    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event)
    {
        event.add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap)
            .add(Registries.ENCHANTMENT, ModEnchantments::bootstrap)
            .add(Registries.LOOT_TABLE, TANLootTableProvider.create())
            .add(TANRecipeProvider.create());
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event)
    {
        // Tags
        event.addProvider(TANBlockTagsProvider::new);
        event.addProvider(TANItemTagsProvider::new);
        event.addProvider(TANBiomeTagsProvider::new);
        event.addProvider(TANDamageTypeTagsProvider::new);
        event.addProvider(TANTrimMaterialTagsProvider::new);
        event.addProvider(TANPoiTypesTagsProvider::new);
        event.addProvider(TANEnchantmentTagsProvider::new);
        event.addProvider(TANEntityTypeTagsProvider::new);

        // Client
        event.addProvider(TANEquipmentAssetProvider::new);
        event.addProvider(TANModelProvider::new);
    }
}
