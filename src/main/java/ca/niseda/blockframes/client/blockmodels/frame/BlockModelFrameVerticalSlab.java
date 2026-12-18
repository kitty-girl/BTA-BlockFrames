package ca.niseda.blockframes.client.blockmodels.frame;

import ca.niseda.blockframes.block.types.BlockLogicVerticalSlab;
import ca.niseda.blockframes.client.blockmodels.IBlockModelFrame;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.block.model.generic.BlockModelGenericRotatable;
import net.minecraft.client.render.tessellator.TessellatorGeneral;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogicRotatable;
import net.minecraft.core.util.helper.Direction;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.useless.dragonfly.data.block.BlockModelData;
import org.useless.dragonfly.models.block.StaticBlockModel;

@Environment(EnvType.CLIENT)
public class BlockModelFrameVerticalSlab<T extends BlockLogicVerticalSlab> extends BlockModelGenericRotatable<T> implements IBlockModelFrame {
	public final @NotNull StaticBlockModel fullBlockModel;

	public BlockModelFrameVerticalSlab(@NotNull Block<T> block, @NotNull BlockModelData staticModel, @NotNull BlockModelData fullBlockModel) {
		super(block, staticModel);
		this.fullBlockModel = fullBlockModel.asModel();
	}
	public @NotNull StaticBlockModel getModelFromData(int data) {
		return (data & 0b1000) == 0b1000 ? fullBlockModel : this.staticModel;
	}
	@Override
	public boolean render(@NotNull TessellatorGeneral tessellator, @NotNull WorldSource worldSource, @NotNull TilePosc tilePos) {
		return super.renderWithOverrideTexture(tessellator, worldSource, tilePos, getBlockTexture(worldSource, tilePos));
	}

	public boolean renderAttached(@NotNull TessellatorGeneral tessellator, @NotNull WorldSource worldSource, @NotNull TilePosc tilePos, boolean cullFaces, @Nullable IconCoordinate overrideTexture) {
		Direction direction = BlockLogicRotatable.getDirectionFromMeta(worldSource.getBlockData(tilePos));
		return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, switch(direction) {
			case NORTH -> 2;
			case WEST -> 3;
			case EAST -> 1;
			default -> 0;
		}, 0, 0.0F, 0.0F, 0.0F, true, cullFaces, overrideTexture);
//		switch (direction) {
//			case NORTH -> {
//				return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, 2, 0, 0.0F, 0.0F, 0.0F, true, cullFaces, overrideTexture);
//			}
//			case WEST -> {
//				return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, 3, 0, 0.0F, 0.0F, 0.0F, true, cullFaces, overrideTexture);
//			}
//			case EAST -> {
//				return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, 1, 0, 0.0F, 0.0F, 0.0F, true, cullFaces, overrideTexture);
//			}
//			default -> {
//				return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, 0, 0, 0.0F, 0.0F, 0.0F, true, cullFaces, overrideTexture);
//			}
//		}
	}
}
