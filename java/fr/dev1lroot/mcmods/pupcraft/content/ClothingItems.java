package fr.dev1lroot.mcmods.pupcraft.content;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.registries.DeferredItem;

/** Onesies and dresses worn in the chest slot. Textures/models/recipes are all generated resources. */
public class ClothingItems {
    public static final List<String> NAMES = List.of(
        "onesie_white", "onesie_pink", "onesie_blue", "onesie_yellow", "onesie_mint", "onesie_lavender",
        "onesie_creeper", "onesie_stars", "onesie_stripes", "onesie_polka", "onesie_cow",
        "dress_white", "dress_pink", "dress_blue", "dress_yellow", "dress_lavender", "dress_mint",
        "dress_gingham", "dress_polka");

    public static final List<DeferredItem<Item>> ALL = new ArrayList<>();

    static {
        for (String name : NAMES) {
            ResourceKey<EquipmentAsset> asset = ResourceKey.create(
                    EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("pupcraft", name));
            ALL.add(LittleContentRegistry.ITEMS.registerItem(name, Item::new,
                    new Item.Properties()
                            .stacksTo(1)
                            .component(DataComponents.EQUIPPABLE,
                                    Equippable.builder(EquipmentSlot.CHEST).setAsset(asset).build())));
        }
    }

    public static boolean isClothing(ItemStack stack) {
        for (DeferredItem<Item> i : ALL) if (stack.is(i.get())) return true;
        return false;
    }

    public static void init() {}
}
