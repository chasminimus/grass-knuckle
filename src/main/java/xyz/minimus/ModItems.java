package xyz.minimus;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class ModItems {
    public static Item register(String name, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        final ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, GrassKnuckle.id(name));
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final Item CLIMBING_SHOES = register("climbing_shoes",
            Item::new,
            new Item.Properties()
                    .equippable(EquipmentSlot.FEET)
                    .dispensed(DispenseBehaviorIds.EQUIPMENT)
    );
    public static final Item HANDHOLD = register("handhold", Item::new, new Item.Properties());

    public static final ResourceKey<CreativeModeTab> CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), GrassKnuckle.id("creative_tab")
    );
    public static final CreativeModeTab CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(CLIMBING_SHOES))
            .title(Component.translatable("creativeTab.grassknuckle"))
            .displayItems(((parameters, output) -> {
                output.accept(CLIMBING_SHOES);
                output.accept(HANDHOLD);
            }))
            .build();

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CREATIVE_TAB_KEY, CREATIVE_TAB);
    }
}
