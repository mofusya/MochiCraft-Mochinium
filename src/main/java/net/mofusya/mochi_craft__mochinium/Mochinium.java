package net.mofusya.mochi_craft__mochinium;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mofusya.mochi_craft__mochinium.gas.ModGases;
import org.slf4j.Logger;

@Mod(Mochinium.MOD_ID)
public class Mochinium
{
    public static final String MOD_ID = "mochi_craft__mochinium";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Mochinium()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModGases.GASES.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        /*
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(EXAMPLE_BLOCK_ITEM);
         */
    }
}
