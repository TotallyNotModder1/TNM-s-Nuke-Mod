package net.minecraft.src;

import java.util.Random;

import forge.ITextureProvider;

public class TNM_IrradiatedGrass extends Block implements ITextureProvider{
	private int side;
	private int top;
	private int bottom;
	private int top2;

	protected TNM_IrradiatedGrass(int var1, int index1, int index2, int index3, int metaindex) {
		super(var1, Material.grassMaterial);
		this.stepSound = Block.soundGrassFootstep;
		this.side = index1;
		this.top = index2;
		this.bottom = index3;
		this.top2 = metaindex;
	}

	@Override
	public boolean isBlockSolidOnSide(World world, int x, int y, int z, int side) {
		// Only the top face is solid, so torches can sit on it
		return side == 1;
	}
	
	@Override
	public boolean isOpaqueCube() {
		// Return false so mobs don't treat it as a valid spawn surface
		return false;
	}
	

	@Override
	public boolean renderAsNormalBlock() {
		return false;
	}

	@Override
	public int getRenderType() {
		return 0; // normal cube renderer
	}


	public int idDropped(int var1, Random var2) {
		return mod_NukeModMain.NukeDirt.blockID;
	}

    public int getBlockTextureFromSideAndMetadata(int side, int meta) {
		if (meta == 0){
			if (side == 0){
				return this.bottom;
			} else if (side == 1){
				return this.top;
			} else {
				return this.side;
			}
		} else {
			if (side == 0){
				return this.top2;
			} else if (side == 1){
				return this.top2;
			} else {
				return this.top2;
			}
		}
		
	}

    @Override
    public String getTextureFile() {
        return "/NukeTex/terrain.png";
    }
}
