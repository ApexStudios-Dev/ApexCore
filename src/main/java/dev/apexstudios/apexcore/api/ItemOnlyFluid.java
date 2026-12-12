package dev.apexstudios.apexcore.api;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ItemOnlyFluid extends Fluid {
    public ItemOnlyFluid(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean canBeReplacedWith(FluidState fluidState, BlockGetter level, BlockPos pos, FluidState fluid, Direction direction) {
        return false;
    }

    @Override
    protected Vec3 getFlow(BlockGetter blockReader, BlockPos pos, FluidState fluidState) {
        return Vec3.ZERO;
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return 0;
    }

    @Override
    protected float getExplosionResistance() {
        return 1F;
    }

    @Override
    public float getHeight(FluidState fluidState, BlockGetter level, BlockPos pos) {
        return level.getFluidState(pos.above()).is(this) ? 1F : fluidState.getOwnHeight();
    }

    @Override
    public float getOwnHeight(FluidState fluidState) {
        // return (float) fluidState.getAmount() / (BlockStateProperties.MAX_LEVEL_8 + 1);
        // return 8 / 9;
        return .8888888889F;
    }

    @Override
    protected BlockState createLegacyBlock(FluidState fluidState) {
        return Blocks.AIR.defaultBlockState();
    }

    @Override
    public boolean isSource(FluidState fluidState) {
        return true;
    }

    @Override
    public boolean isFalling(FluidState fluidState) {
        return false;
    }

    @Override
    public int getAmount(FluidState fluidState) {
        return BlockStateProperties.MAX_LEVEL_8;
    }

    @Override
    public VoxelShape getShape(FluidState fluidState, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }

    public static Supplier<Fluid> simpleFactory(UnaryOperator<Properties> propertiesModifier) {
        return () -> new ItemOnlyFluid(propertiesModifier.apply(Properties.of()));
    }
}
