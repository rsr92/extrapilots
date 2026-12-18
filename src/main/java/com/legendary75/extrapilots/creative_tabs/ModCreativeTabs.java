package com.legendary75.extrapilots.creative_tabs;

import com.legendary75.extrapilots.FrontierCowcatchers;
import com.legendary75.extrapilots.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FrontierCowcatchers.MODID);

    public static final ResourceKey<CreativeModeTab> FRONTIER_COWCATCHERS_TAB_KEY =
            ResourceKey.create(
                    Registries.CREATIVE_MODE_TAB,
                    ResourceLocation.fromNamespaceAndPath("extrapilots", "extrapilots_tab")
            );

    public static final Supplier<CreativeModeTab> FRONTIER_COWCATCHERS_TAB = CREATIVE_MODE_TABS.register(FRONTIER_COWCATCHERS_TAB_KEY.location().getPath(),
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.FRONTIER_METAL_PILOT))
                    .title(Component.translatable("creativetab.extrapilots.frontier_cowcatchers"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.FRONTIER_ANDESITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_BRASS_PILOT);
                        output.accept(ModBlocks.FRONTIER_COPPER_PILOT);
                        output.accept(ModBlocks.FRONTIER_METAL_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_ANDESITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_GRANITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_DIORITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_DEEPSLATE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_DRIPSTONE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_TUFF_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_CALCITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_LIMESTONE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_SCORIA_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_SCORCHIA_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_CRIMSITE_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_OCHRUM_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_VERIDIUM_PILOT);
                        output.accept(ModBlocks.FRONTIER_POLISHED_ASURINE_PILOT);
                    }).build());

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
