package net.alminoris.aesthetictables;

import net.alminoris.aesthetictables.block.ModBlocks;
import net.alminoris.aesthetictables.util.helper.BlockSetsHelper;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = AestheticTables.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = AestheticTables.MOD_ID, value = Dist.CLIENT)
public class AestheticTablesClient
{
    public AestheticTablesClient(ModContainer container)
    {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
        for (String name : BlockSetsHelper.getWoods())
        {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.COFFEE_TABLES.get(name).get(), RenderType.translucent());
        }
    }
}