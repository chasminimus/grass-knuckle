package xyz.minimus;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class ModTags {
    public static final TagKey<Item> CLIMBING_SHOE_INGREDIENTS = TagKey.create(Registries.ITEM, GrassKnuckle.id("climbing_shoe_ingredients"));
    public static final TagKey<Block> GRIPPY = TagKey.create(Registries.BLOCK, GrassKnuckle.id("grippable"));

    public static class ItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
        public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
            super(output, registryLookupFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries) {
            builder(CLIMBING_SHOE_INGREDIENTS)
                    .add(ItemIds.RESIN_BRICK)
                    .add(BlockItemIds.RESIN_CLUMP)
                    .add(BlockItemIds.CACTUS_FLOWER)
                    .add(BlockItemIds.SPORE_BLOSSOM)
                    .add(BlockItemIds.SHELF_MUSHROOM)
                    .add(BlockItemIds.CHORUS_FLOWER)
                    .add(BlockItemIds.HONEYCOMB_BLOCK)
                    .add(ItemIds.HONEYCOMB)
                    .add(BlockItemIds.SHROOMLIGHT)
            ;
        }
    }

    public static class BlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
        public BlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
            super(output, registryLookupFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider registries) {
            builder(GRIPPY)
                    .addOptionalTag(BlockTags.SUBSTRATE_OVERWORLD)
                    .addOptionalTag(BlockTags.WOOL)
                    .addOptionalTag(BlockTags.WOOL_CARPETS)
                    .addOptionalTag(BlockTags.WOOL_SLABS)
                    .addOptionalTag(BlockTags.WOOL_STAIRS)
                    .addOptionalTag(BlockTags.WART_BLOCKS)
                    .addOptionalTag(BlockTags.CLIMBABLE)
                    .setReplace(true)
            ;
        }
    }
}
