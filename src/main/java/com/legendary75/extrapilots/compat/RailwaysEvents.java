package com.legendary75.extrapilots.compat;

import com.legendary75.extrapilots.creative_tabs.ModCreativeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import com.legendary75.extrapilots.compat.RailwaysBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class RailwaysEvents {

    @SubscribeEvent
    public static void addCreativeTabItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == ModCreativeTabs.FRONTIER_COWCATCHERS_TAB_KEY) {
            if (ModList.get().isLoaded("railways")) {
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_BLACK_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_BLUE_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_BROWN_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_CYAN_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_GRAY_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_GREEN_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_LIGHT_BLUE_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_LIGHT_GRAY_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_LIME_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_MAGENTA_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_ORANGE_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_PINK_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_PURPLE_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_RED_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_WHITE_PILOT.get());
                event.accept(RailwaysBlocks.FRONTIER_LOCOMETAL_YELLOW_PILOT.get());
            }
        }
    }

}
