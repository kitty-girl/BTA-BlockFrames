package ca.niseda.blockframes.block;

import ca.niseda.blockframes.registry.BFItems;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemPlaceable;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.item.block.ItemBlock;
import net.minecraft.core.util.helper.DyeColor;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IBlockLogicFrame {
	default void init(Block<?> block) {
		block.withEntity(TileEntityFrame::new);
	}

	default boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @NotNull Player player, @Nullable Side side, double xHit, double yHit) {
		ItemStack item = player.getHeldItem();
		TileEntityFrame tile = (TileEntityFrame) world.getTileEntity(tilePos);
		if (tile != null && item != null) {
			if (
				tile.item == null &&
				(
					item.getItem() instanceof ItemBlock<?> itemBlock &&
					!(itemBlock.getBlock().getLogic() instanceof IBlockLogicFrame)
				) ||
				(
					item.getItem() instanceof ItemPlaceable
				)
			) {
				tile.item = item.copy();
				tile.item.stackSize = 1;
				item.consumeItem(player);
				world.notifyBlockChange(tilePos, world.getBlockType(tilePos));
				return true;
			} else if (tile.item != null) {
				if (item.getItem().equals(BFItems.HAMMER)) {
					if (!world.isClientSide)
						tile.dropItem(world, tilePos);
					return true;
				} else if (item.getItem().equals(BFItems.WRENCH)) {
					tile.textureId += player.isSneaking() ? 1 : -1;
					world.notifyBlockChange(tilePos, world.getBlockType(tilePos));
					return true;
				} else if (item.getItem().equals(Blocks.SPONGE_WET.asItem())) {
					tile.color = 0xFFFFFFFF;
					world.notifyBlockChange(tilePos, world.getBlockType(tilePos));
					return true;
				}
			}
		}
		return false;
	}


	default void setColor(@NotNull World world, @NotNull TilePosc tilePosc, @NotNull DyeColor dyeColor) {
		TileEntityFrame tileEntity = (TileEntityFrame) world.getTileEntity(tilePosc);
		if (tileEntity != null) {
			tileEntity.color = dyeColor.color.value;
			world.notifyBlockChange(tilePosc, world.getBlockType(tilePosc));
		}
	}
}
