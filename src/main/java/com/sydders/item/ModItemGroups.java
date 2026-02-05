package com.sydders.item;

import com.sydders.TutorialMod;
import com.sydders.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup TUTORIAL_MOD_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "tutorial_mod_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ADAMANTITE_INGOT))
                    .displayName(Text.translatable("itemgroups.tutorial_mod.tutorial_mod_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.ADAMANTITE_INGOT);
                        entries.add(ModItems.ADAMANTITE_PICKAXE);
                        entries.add(ModItems.ADAMANTITE_SWORD);
                        entries.add(ModItems.ADAMANTITE_SHOVEL);
                        entries.add(ModItems.ADAMANTITE_AXE);
                        entries.add(ModItems.ADAMANTITE_HOE);
                    }).build());

    public static final ItemGroup TUTORIAL_MOD_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TutorialMod.MOD_ID, "tutorial_mod_blocks"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.ADAMANTITE_BLOCK))
                    .displayName(Text.translatable("itemgroups.tutorial_mod.tutorial_mod_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.ADAMANTITE_BLOCK);
                    }).build());

    public static void initialize() {
        TutorialMod.LOGGER.info("Registering item groups for " + TutorialMod.MOD_ID);
    }
}
