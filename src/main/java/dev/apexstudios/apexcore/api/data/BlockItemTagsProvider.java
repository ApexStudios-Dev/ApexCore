package dev.apexstudios.apexcore.api.data;

import java.util.function.Function;
import net.minecraft.tags.BlockItemTagId;

public abstract class BlockItemTagsProvider extends net.minecraft.data.tags.BlockItemTagsProvider {
    protected BlockItemTagsProvider(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
        super(tagSupplier);
    }

    // here to expose to DataGenUtil
    @Override
    protected abstract void run();
}
