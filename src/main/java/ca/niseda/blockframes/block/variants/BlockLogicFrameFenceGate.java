package ca.niseda.blockframes.block.variants;

import ca.niseda.blockframes.block.IBlockLogicFrame;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogicFenceGate;
import net.minecraft.core.block.IPaintable;
import net.minecraft.core.block.material.Materials;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.DyeColor;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BlockLogicFrameFenceGate extends BlockLogicFenceGate implements IBlockLogicFrame, IPaintable {
	public BlockLogicFrameFenceGate(@NotNull Block<BlockLogicFrameFenceGate> block) {
		super(block);
		this.material = Materials.IRON;
		IBlockLogicFrame.super.init(block);
	}

	public boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @Nullable Player player, @Nullable Side side, double xHit, double yHit) {
		if (player == null) return super.onInteracted(world,tilePos, null,side,xHit,yHit);
		return IBlockLogicFrame.super.onInteracted(world,tilePos,player,side,xHit,yHit) || super.onInteracted(world,tilePos,player,side,xHit,yHit);
	}

	@Override
	public void setColor(@NotNull World world, @NotNull TilePosc tilePosc, @NotNull DyeColor dyeColor) {
		IBlockLogicFrame.super.setColor(world,tilePosc,dyeColor);
	}
}
