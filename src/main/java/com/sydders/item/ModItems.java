package com.sydders.item;

import com.sydders.TutorialMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

import static com.sydders.item.ModToolMaterials.ADAMANTITE_TOOL_MATERIAL;

public class ModItems {

    public static Item ADAMANTITE_INGOT = register("adamantite_ingot", Item::new, new Item.Settings());

    public static final Item ADAMANTITE_PICKAXE = register("adamantite_pickaxe", Item::new, new Item.Settings().pickaxe(ADAMANTITE_TOOL_MATERIAL, 1f, -2.4f));
    public static final Item ADAMANTITE_SWORD = register("adamantite_sword", Item::new, new Item.Settings().sword(ADAMANTITE_TOOL_MATERIAL, 3f, -2.4f));
    public static final Item ADAMANTITE_AXE = register("adamantite_axe", Item::new, new Item.Settings().axe(ADAMANTITE_TOOL_MATERIAL, 6f, -3f));
    public static final Item ADAMANTITE_SHOVEL = register("adamantite_shovel", Item::new, new Item.Settings().shovel(ADAMANTITE_TOOL_MATERIAL, 1.5f, -3f));
    public static final Item ADAMANTITE_HOE = register("adamantite_hoe", Item::new, new Item.Settings().hoe(ADAMANTITE_TOOL_MATERIAL, 0f, -3f));

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(TutorialMod.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    public static void initialize() {
        TutorialMod.LOGGER.info("Registering items for " + TutorialMod.MOD_ID);
    }
}
