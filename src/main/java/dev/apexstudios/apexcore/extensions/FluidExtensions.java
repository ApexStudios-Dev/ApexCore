package dev.apexstudios.apexcore.extensions;

import dev.apexstudios.apexcore.api.FakeItemEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.extensions.IFluidExtension;

public interface FluidExtensions {
    /// @see IFluidExtension#setItemMovement(ItemEntity)
    default void setItemMovement(FakeItemEntity entity) {
        setDefaultItemMovement(self(), entity);
    }

    private Fluid self() {
        return (Fluid) this;
    }

    static void setDefaultItemMovement(Fluid fluid, FakeItemEntity entity) {
        // match neos extension
        if(fluid == Fluids.EMPTY) {
            if(!entity.isNoGravity()) {
                entity.setDeltaMovement(entity.getDeltaMovement().add(0D, -.04D, 0D));
            }
        } else {
            entity.setFluidMovement(fluid.getExtendedProperties().getItemMovementMultiplier());
        }
    }
}
