package io.github.gfaraujosousa.as7tech.common.tag;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class AS7Tags {
    public static final class Blocks {
        public static final TagKey<Block> ORES_OSMIUM = commonBlockTag("ores/osmium");
        public static final TagKey<Block> STORAGE_BLOCKS_OSMIUM = commonBlockTag("storage_blocks/osmium");

        private Blocks() {
        }
    }

    public static final class Items {
        public static final TagKey<Item> ORES_OSMIUM = commonItemTag("ores/osmium");
        public static final TagKey<Item> INGOTS_OSMIUM = commonItemTag("ingots/osmium");
        public static final TagKey<Item> NUGGETS_OSMIUM = commonItemTag("nuggets/osmium");
        public static final TagKey<Item> DUSTS_OSMIUM = commonItemTag("dusts/osmium");
        public static final TagKey<Item> PLATES_OSMIUM = commonItemTag("plates/osmium");
        public static final TagKey<Item> RAW_MATERIALS_OSMIUM = commonItemTag("raw_materials/osmium");
        public static final TagKey<Item> STORAGE_BLOCKS_OSMIUM = commonItemTag("storage_blocks/osmium");
        public static final TagKey<Item> RODS_OSMIUM = commonItemTag("rods/osmium");
        public static final TagKey<Item> GEARS_OSMIUM = commonItemTag("gears/osmium");

        private Items() {
        }
    }

    public static TagKey<Item> commonItemTag(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    public static TagKey<Block> commonBlockTag(String path) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private AS7Tags() {
    }
}
