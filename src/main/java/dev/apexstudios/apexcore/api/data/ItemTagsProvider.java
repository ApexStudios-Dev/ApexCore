package dev.apexstudios.apexcore.api.data;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.Nullable;

public abstract class ItemTagsProvider extends TagsProvider<Item> {
    protected ItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, Registries.ITEM, lookupProvider, modId);
    }

    @Override
    public TagBuilder getOrCreateRawBuilder(@Nullable TagKey<Item> tag) {
        if(tag == null) {
            return TagBuilder.create();
        }

        return super.getOrCreateRawBuilder(tag);
    }

    @Override
    public TagAppender<Item> tag(@Nullable TagKey<Item> tag) {
        return super.tag(tag);
    }

    @Override
    public TagAppender<Item> tag(@Nullable TagKey<Item> tag, boolean replace) {
        return super.tag(tag, replace);
    }
}
