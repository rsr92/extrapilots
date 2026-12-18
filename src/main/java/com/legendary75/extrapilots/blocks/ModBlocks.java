package com.legendary75.extrapilots.blocks;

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

import static com.simibubi.create.foundation.data.ModelGen.customItemModel;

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

    public static final DeferredBlock<Block> FRONTIER_ANDESITE_PILOT = registerBlock("frontier_andesite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_BRASS_PILOT = registerBlock("frontier_brass_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> FRONTIER_COPPER_PILOT = registerBlock("frontier_copper_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    // Polished Pilots
    public static final DeferredBlock<Block> FRONTIER_POLISHED_ANDESITE_PILOT = registerBlock("frontier_polished_andesite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_GRANITE_PILOT = registerBlock("frontier_polished_granite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_DIORITE_PILOT = registerBlock("frontier_polished_diorite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_DEEPSLATE_PILOT = registerBlock("frontier_polished_deepslate_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_DRIPSTONE_PILOT = registerBlock("frontier_polished_dripstone_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_TUFF_PILOT = registerBlock("frontier_polished_tuff_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_CALCITE_PILOT = registerBlock("frontier_polished_calcite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_LIMESTONE_PILOT = registerBlock("frontier_polished_limestone_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_SCORIA_PILOT = registerBlock("frontier_polished_scoria_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_SCORCHIA_PILOT = registerBlock("frontier_polished_scorchia_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_CRIMSITE_PILOT = registerBlock("frontier_polished_crimsite_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_OCHRUM_PILOT = registerBlock("frontier_polished_ochrum_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_VERIDIUM_PILOT = registerBlock("frontier_polished_veridium_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> FRONTIER_POLISHED_ASURINE_PILOT = registerBlock("frontier_polished_asurine_pilot",
            () -> new PilotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).noOcclusion()));

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
