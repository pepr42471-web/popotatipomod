package net.popotatipodevs.popotatipomod.block;

import net.popotatipodevs.popotatipomod.procedures.PopratipiumBlockEntityWalksOnTheBlockProcedure;
import net.popotatipodevs.popotatipomod.procedures.NuclearTriggerProcedure;

import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

public class PopratipiumBlockBlock extends Block {
	public PopratipiumBlockBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.IRON).strength(20f, 120f).requiresCorrectToolForDrops());
	}

	@Override
	public boolean isSignalSource(BlockState state) {
		return true;
	}

	@Override
	public int getSignal(BlockState blockstate, BlockGetter blockAccess, BlockPos pos, Direction direction) {
		return 15;
	}

	@Override
	public void neighborChanged(BlockState blockstate, Level world, BlockPos pos, Block neighborBlock, @Nullable Orientation orientation, boolean moving) {
		super.neighborChanged(blockstate, world, pos, neighborBlock, orientation, moving);
		if (world.getBestNeighborSignal(pos) > 0) {
			NuclearTriggerProcedure.execute(world, pos.getX(), pos.getY(), pos.getZ());
		}
	}

	@Override
	public void stepOn(Level world, BlockPos pos, BlockState blockstate, Entity entity) {
		super.stepOn(world, pos, blockstate, entity);
		PopratipiumBlockEntityWalksOnTheBlockProcedure.execute(world, entity);
	}
}