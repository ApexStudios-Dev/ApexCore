package dev.apexstudios.apexcore.extensions;

import dev.apexstudios.apexcore.api.FakeItemEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.extensions.IItemExtension;

public interface ItemExtensions {
    /// @see IItemExtension#onEntityItemUpdate(ItemStack, ItemEntity)
    default boolean onEntityItemUpdate(ItemStack stack, FakeItemEntity entity) {
        return false;
    }

    /// @see IItemExtension#onDestroyed(ItemEntity, DamageSource)
    default void onDestroyed(FakeItemEntity entity, DamageSource damageSource) {
        // self().onDestroyed(entity);
    }

    private Item self() {
        return (Item) this;
    }
}
