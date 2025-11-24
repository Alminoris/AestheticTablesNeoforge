package net.alminoris.aesthetictables.block;

import net.alminoris.aesthetictables.AestheticTables;
import net.alminoris.aesthetictables.block.custom.*;
import net.alminoris.aesthetictables.item.ModItems;
import net.alminoris.aesthetictables.util.helper.BlockSetsHelper;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AestheticTables.MOD_ID);

    public static final Dictionary<String, DeferredBlock<Block>> TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("table_"+name,
                    () -> new Table(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion())));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> COFFEE_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("coffee_table_"+name,
                    () -> new CoffeeTable(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion())));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> GARDEN_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("garden_table_"+name, () -> new GardenTable(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> DESK_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("desk_table_"+name, () -> new GardenTable(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> OCTAGONAL_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("octagonal_table_"+name, () -> new SingleTable(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> DINING_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("dining_table_"+name, () -> new ExtraTable(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    public static final Dictionary<String, DeferredBlock<Block>> KITCHEN_TABLES = new Hashtable<>()
    {{
        for(String name : BlockSetsHelper.getWoods())
        {
            put(name, registerBlock("kitchen_table_"+name, () -> new Table(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS))));
        }
    }};

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block)
    {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}