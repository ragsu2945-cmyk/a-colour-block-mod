package com.colourblock;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ColourBlockMod implements ModInitializer {

    public static final String MOD_ID = "colourblock";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Block COLOUR_BLOCK = new ColourBlock(
        FabricBlockSettings.of().strength(1.5f).requiresTool()
    );

    public static final Item COLOUR_SHARD = new ColourShardItem(
        new FabricItemSettings()
    );

    public static final ItemGroup COLOUR_BLOCK_GROUP = FabricItemGroup.builder()
        .displayName(Text.literal("Colour Block Mod"))
        .icon(() -> new ItemStack(COLOUR_BLOCK))
        .entries((context, entries) -> {
            entries.add(COLOUR_BLOCK);
            entries.add(COLOUR_SHARD);
        })
        .build();

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, new Identifier(MOD_ID, "colour_block"), COLOUR_BLOCK);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "colour_block"),
            new BlockItem(COLOUR_BLOCK, new FabricItemSettings()));
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "colour_shard"), COLOUR_SHARD);
        Registry.register(Registries.ITEM_GROUP, new Identifier(MOD_ID, "colour_block_group"), COLOUR_BLOCK_GROUP);

        LOGGER.info("Colour Block Mod loaded!");
    }
}
