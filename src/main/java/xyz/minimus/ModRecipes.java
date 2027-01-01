package xyz.minimus;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class ModRecipes {
    public static class RecipeProvider extends FabricRecipeProvider {
        public RecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        @Override
        protected net.minecraft.data.recipes.RecipeProvider createRecipeProvider(
                HolderLookup.Provider registries,
                BootstrapContext<Recipe<?>> recipes,
                BootstrapContext<Advancement> advancements
        ) {
            return new net.minecraft.data.recipes.RecipeProvider(recipes, advancements) {
                @Override
                public void buildRecipes() {
                    HolderLookup.RegistryLookup<Item> itemRegistryLookup = registries.lookupOrThrow(Registries.ITEM);

                    shaped(RecipeCategory.MISC, ModItems.CLIMBING_SHOES)
                            .define('I', Items.IRON_INGOT)
                            .define('L', Items.LEATHER)
                            .define('$', ModTags.CLIMBING_SHOE_INGREDIENTS)
                            .pattern("L$L")
                            .pattern("I I")
                            .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                            .save(output);
                    dyedItem(ModItems.CLIMBING_SHOES, "climbing_shoes");

                    shaped(RecipeCategory.MISC, ModItems.HANDHOLD, 8)
                            .define('C', Items.COPPER_INGOT)
                            .define('-', Items.STICK)
                            .pattern("-C-")
                            .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                            .save(output);
                }
            };
        }
    }
}
