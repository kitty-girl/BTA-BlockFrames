package ca.niseda.blockframes.client.blockcolor;

import ca.niseda.blockframes.block.TileEntityFrame;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.block.color.*;
import net.minecraft.core.item.Item;
import net.minecraft.core.item.ItemPlaceable;
import net.minecraft.core.item.block.ItemBlock;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@Environment(EnvType.CLIENT)
public class BlockColorFrame extends BlockColor {
	public static List<Class<?>> allowedBlockColors = new ArrayList<>();

	static {
		allowedBlockColors.add(BlockColorCustom.class);
		allowedBlockColors.add(BlockColorTallGrass.class);
		allowedBlockColors.add(BlockColorLeavesOak.class);
		allowedBlockColors.add(BlockColorWireRedstone.class);
		// you can mixin into this if you want your mod's colored blocks to have support (careful with colorizers that check blockstates though!)
	}

	public BlockColorFrame() {
	}

	public int getFallbackColor(int meta, int tintIndex) {
		return 0xFFFFFFFF;
	}

	public int getWorldColor(@NotNull WorldSource source, @NotNull TilePosc tilePos, int tintIndex) {
		TileEntityFrame tile = (TileEntityFrame) source.getTileEntity(tilePos);
		if (tile == null)
			return 0xFFFFFFFF;
		if (tile.color != 0xFFFFFFFF)
			return tile.color;
		if (tile.item == null)
			return 0xFFFFFFFF;


		Item item = tile.item.getItem();
		if (item instanceof ItemBlock<?> itemBlock) {
			BlockColor color = BlockColorDispatcher.getInstance().getDispatch(itemBlock.getBlock());
			if (color == null)
				return 0xFFFFFFFF;
			for (Class<?> colorClass : allowedBlockColors) {
				if (colorClass.isInstance(color))
					return color.getWorldColor(source, tilePos, tintIndex);
			}
		}
		else if (item instanceof ItemPlaceable itemPlaceable) {
			BlockColor color = BlockColorDispatcher.getInstance().getDispatch(itemPlaceable.getBlock());
			if (color == null)
				return 0xFFFFFFFF;
			for (Class<?> colorClass : allowedBlockColors) {
				if (colorClass.isInstance(color))
					return color.getWorldColor(source, tilePos, tintIndex);
			}
		}
		return 0xFFFFFFFF;
	}
}
