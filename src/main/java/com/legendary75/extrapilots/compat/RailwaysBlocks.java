package com.legendary75.extrapilots.compat;

import com.legendary75.extrapilots.FrontierCowcatchers;
import com.legendary75.extrapilots.items.ModItems;
import com.simibubi.create.Create;
import com.simibubi.create.foundation.data.BuilderTransformers;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import systems.alexander.bellsandwhistles.block.custom.PilotBlock;
import java.util.function.Supplier;

public class RailwaysBlocks {

    /// Create a Deferred Register to hold Blocks which will all be registered under the "createmoderntech" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FrontierCowcatchers.MODID);

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    // Copied from Bells and Whistles
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_BLACK_PILOT = registerBlock("frontier_locometal_black_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_BLUE_PILOT = registerBlock("frontier_locometal_blue_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_BROWN_PILOT = registerBlock("frontier_locometal_brown_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_CYAN_PILOT = registerBlock("frontier_locometal_cyan_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_GRAY_PILOT = registerBlock("frontier_locometal_gray_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_GREEN_PILOT = registerBlock("frontier_locometal_green_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_LIGHT_BLUE_PILOT = registerBlock("frontier_locometal_light_blue_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_LIGHT_GRAY_PILOT = registerBlock("frontier_locometal_light_gray_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_LIME_PILOT = registerBlock("frontier_locometal_lime_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_MAGENTA_PILOT = registerBlock("frontier_locometal_magenta_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_ORANGE_PILOT = registerBlock("frontier_locometal_orange_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_PINK_PILOT = registerBlock("frontier_locometal_pink_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_PURPLE_PILOT = registerBlock("frontier_locometal_purple_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_RED_PILOT = registerBlock("frontier_locometal_red_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_WHITE_PILOT = registerBlock("frontier_locometal_white_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_LOCOMETAL_YELLOW_PILOT = registerBlock("frontier_locometal_yellow_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
