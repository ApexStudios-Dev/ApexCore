package dev.apexstudios.apexcore.api.util;

import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class WoodTypeBuilder {
    private final BlockSetTypeBuilder blockSetType = BlockSetTypeBuilder.builder();
    private ResourceKey<BlockSoundSet> blockSoundSet = BlockSoundSets.WOOD;
    private ResourceKey<BlockSoundSet> hangingSignSoundSet = BlockSoundSets.HANGING_SIGN;
    private Supplier<SoundEvent> fenceGateClose = () -> SoundEvents.FENCE_GATE_CLOSE;
    private Supplier<SoundEvent> fenceGateOpen = () -> SoundEvents.FENCE_GATE_OPEN;

    private WoodTypeBuilder() {
    }

    public WoodTypeBuilder blockSoundSet(ResourceKey<BlockSoundSet> blockSoundSet) {
        this.blockSoundSet = blockSoundSet;
        return this;
    }

    public WoodTypeBuilder hangingSignSoundSet(ResourceKey<BlockSoundSet> hangingSignSoundSet) {
        this.hangingSignSoundSet = hangingSignSoundSet;
        return this;
    }

    public WoodTypeBuilder fenceGateClose(Supplier<SoundEvent> fenceGateClose) {
        this.fenceGateClose = fenceGateClose;
        return this;
    }

    public WoodTypeBuilder fenceGateOpen(Supplier<SoundEvent> fenceGateOpen) {
        this.fenceGateOpen = fenceGateOpen;
        return this;
    }

    public WoodTypeBuilder blockSetType(Consumer<BlockSetTypeBuilder> blockSetTypeBuilder) {
        blockSetTypeBuilder.accept(blockSetType);
        return this;
    }

    public WoodTypeBuilder copy(WoodType woodType) {
        return blockSoundSet(woodType.blockSoundSet())
                .hangingSignSoundSet(woodType.hangingSignSoundSet())
                .fenceGateClose(woodType::fenceGateClose)
                .fenceGateOpen(woodType::fenceGateOpen)
                .blockSetType(builder -> builder.copy(woodType.setType()));
    }

    public WoodType build(String woodTypeName) {
        return new WoodType(
                woodTypeName,
                blockSetType.build(),
                blockSoundSet,
                hangingSignSoundSet,
                fenceGateClose.get(),
                fenceGateOpen.get()
        );
    }

    public static WoodTypeBuilder builder() {
        return new WoodTypeBuilder();
    }
}
