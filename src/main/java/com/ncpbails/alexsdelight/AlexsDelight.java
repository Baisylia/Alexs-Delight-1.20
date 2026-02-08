package com.ncpbails.alexsdelight;

import com.mojang.logging.LogUtils;
import com.ncpbails.alexsdelight.registry.ADItems;
import com.ncpbails.alexsdelight.registry.ADTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(AlexsDelight.MOD_ID)
public class AlexsDelight
{
    public static final String MOD_ID = "alexsdelight";
    private static final Logger LOGGER = LogUtils.getLogger();

    public AlexsDelight(IEventBus bus)
    {
        ADItems.ITEMS.register(bus);
        ADTabs.CREATIVE_TABS.register(bus);
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("Alex's Delight is starting...");
    }


}
