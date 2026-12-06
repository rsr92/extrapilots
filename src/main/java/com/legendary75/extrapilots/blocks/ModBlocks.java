package com.legendary75.extrapilots.blocks;

import com.legendary75.extrapilots.FrontierCowcatchers;
import com.legendary75.extrapilots.items.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import systems.alexander.bellsandwhistles.block.custom.PilotBlock;

import java.util.function.Supplier;

public class ModBlocks {

    /// Create a Deferred Register to hold Blocks which will all be registered under the "createmoderntech" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FrontierCowcatchers.MODID);

    // Copied from Bells and Whistles
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static final DeferredBlock<Block> FRONTIER_METAL_PILOT = registerBlock("frontier_metal_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
