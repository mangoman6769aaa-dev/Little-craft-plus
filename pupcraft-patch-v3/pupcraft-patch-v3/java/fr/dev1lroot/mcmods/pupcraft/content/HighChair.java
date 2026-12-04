package fr.dev1lroot.mcmods.pupcraft.content;

import fr.dev1lroot.mcmods.pupcraft.content.block.HighChairBlock;
import fr.dev1lroot.mcmods.pupcraft.content.entity.HighChairSeatEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

/** Registers the high chair. Mirrors the structure of Potty.java. */
public class HighChair {

    public static final DeferredBlock<HighChairBlock> BLOCK = LittleContentRegistry.BLOCKS.registerBlock(
            "high_chair",
            HighChairBlock::new,
            props -> props.mapColor(MapColor.COLOR_PINK).strength(1.0F).sound(SoundType.WOOD).noOcclusion());

    public static final DeferredItem<BlockItem> ITEM = LittleContentRegistry.ITEMS.registerItem(
            "high_chair",
            props -> new BlockItem(BLOCK.get(), props.useBlockDescriptionPrefix()));

    public static final DeferredHolder<EntityType<?>, EntityType<HighChairSeatEntity>> SEAT =
            LittleContentRegistry.ENTITY_TYPES.register("high_chair_seat", id ->
                    EntityType.Builder.<HighChairSeatEntity>of(HighChairSeatEntity::new, MobCategory.MISC)
                            .noSummon()
                            .sized(0.01F, 0.01F)
                            .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    /** Call from LittleContentRegistry.register(...) so this class loads before registries fire. */
    public static void init() {}
}
