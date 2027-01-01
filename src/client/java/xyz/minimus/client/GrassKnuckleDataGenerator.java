package xyz.minimus.client;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.core.HolderLookup;
import xyz.minimus.ModItems;
import xyz.minimus.ModRecipes;
import xyz.minimus.ModTags;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class GrassKnuckleDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(DefaultLanguageProvider::new);
        pack.addProvider(ModelProvider::new);
        pack.addProvider(ModRecipes.RecipeProvider::new);
        pack.addProvider(ModTags.ItemTagProvider::new);
        pack.addProvider(ModTags.BlockTagProvider::new);
    }

    static class ModelProvider extends FabricModelProvider {
        public ModelProvider(FabricPackOutput output) {
            super(output);
        }

        @Override
        public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        }

        @Override
        public void generateItemModels(ItemModelGenerators itemModelGenerators) {
            itemModelGenerators.generateTrimmableItem(ModItems.CLIMBING_SHOES, ItemModelGenerators.TRIM_PREFIX_BOOTS, true, Map.of());
        }
    }

    static class DefaultLanguageProvider extends FabricLanguageProvider {
        public DefaultLanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
            super(packOutput, "en_us", registryLookup);
        }

        @Override
        public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
            translationBuilder.add("creativeTab.grassknuckle", "Grass Knuckle");
            translationBuilder.add("item.grass-knuckle.climbing_shoes", "Climbing Shoes");
            translationBuilder.add("item.grass-knuckle.handhold", "Handhold");

            translationBuilder.add(ModTags.CLIMBING_SHOE_INGREDIENTS, "Climbing Shoe ingredients");
            translationBuilder.add(ModTags.GRIPPY, "Grippable with Climbing Shoes");
        }
    }
}
