package com.pupcraft.dresses;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** PupDresses: dresss worn in the chest slot. */
@Mod(PupDresses.MODID)
public class PupDresses {
    public static final String MODID = "pupdresses";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final List<String> NAMES = List.of(
        "dress_blue",
        "dress_gingham",
        "dress_lavender",
        "dress_mint",
        "dress_pink",
        "dress_polka",
        "dress_white",
        "dress_yellow");

    public static final List<DeferredItem<Item>> ALL = new ArrayList<>();

    static {
        for (String name : NAMES) {
            ResourceKey<EquipmentAsset> asset = ResourceKey.create(
                    EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MODID, name));
            ALL.add(ITEMS.registerItem(name, Item::new,
                    new Item.Properties()
                            .stacksTo(1)
                            .component(DataComponents.EQUIPPABLE,
                                    Equippable.builder(EquipmentSlot.CHEST).setAsset(asset).build())));
        }
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("pupdresses",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.pupdresses"))
                    .icon(() -> new ItemStack(ALL.get(4).get()))
                    .displayItems((params, output) -> ALL.forEach(i -> output.accept(i.get())))
                    .build());

    public PupDresses(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        TABS.register(modEventBus);
    }

    public static boolean isClothing(ItemStack stack) {
        for (DeferredItem<Item> i : ALL) if (stack.is(i.get())) return true;
        return false;
    }
}
