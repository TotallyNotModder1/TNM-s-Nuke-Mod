package net.minecraft.src;

import java.util.List;
import java.util.Random;

import TNM_AudioManager.TNM_SoundHelper;
import forge.ITextureProvider;

public class TNM_NuclearWaste extends Block implements ITextureProvider{
	private boolean Fallout;

	protected TNM_NuclearWaste(int id, int index, boolean fallout) {
		super(id, index, Material.snow);
		this.blockIndexInTexture = index;
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
		this.setTickOnLoad(true);
		this.setStepSound(soundPowderFootstep);
		this.Fallout = fallout;
	}


	public AxisAlignedBB getCollisionBoundingBoxFromPool(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4) & 7;
		return var5 >= 3 ? AxisAlignedBB.getBoundingBoxFromPool((double)var2 + this.minX, (double)var3 + this.minY, (double)var4 + this.minZ, (double)var2 + this.maxX, (double)((float)var3 + 0.5F), (double)var4 + this.maxZ) : null;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public void setBlockBoundsBasedOnState(IBlockAccess var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4) & 7;
		float var6 = (float)(2 * (1 + var5)) / 16.0F;
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, var6, 1.0F);
	}
	
	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3 - 1, var4);
		if (var5 != 0) {
			Block base = Block.blocksList[var5];
	
			// If the block below is opaque or solid on the top
			if (base.isOpaqueCube() || var1.isBlockSolidOnSide(var2, var3 - 1, var4, 1) || var5 == Block.leaves.blockID) {
				return true;
			}
		}
		return false;
	}

	public void onNeighborBlockChange(World var1, int var2, int var3, int var4, int var5) {
		this.func_314_h(var1, var2, var3, var4);
	}

	private boolean func_314_h(World var1, int var2, int var3, int var4) {
		if(!this.canPlaceBlockAt(var1, var2, var3, var4)) {
			this.dropBlockAsItem(var1, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
			var1.setBlockWithNotify(var2, var3, var4, 0);
			return false;
		} else {
			return true;
		}
	}

	@Override
	public void randomDisplayTick(World world, int x, int y, int z, Random rand) {

		if (world.getBlockId(x, y -1, z) == Block.leaves.blockID){
			world.setBlock(x, y - 1, z, 0);
			world.setBlock(x, y, z, 0);
		}
	
		// Radiation effect
		List<Entity> entities = world.getEntitiesWithinAABBExcludingEntity(
			null,
			AxisAlignedBB.getBoundingBox(
				x, y, z,
				x + 1, y + 1.2, z + 1
			)
		);

		if (!Fallout){

			for (Entity e : entities) {
				if (e instanceof EntityPlayer) {
					EntityPlayer player = (EntityPlayer)e;
					ItemStack[] armor = player.inventory.armorInventory;
	
					boolean fullHazmat =
					armor[3] != null && armor[3].getItem() == mod_NukeModMain.HazmatHelmet &&
					armor[2] != null && armor[2].getItem() == mod_NukeModMain.HazmatChest &&
					armor[1] != null && armor[1].getItem() == mod_NukeModMain.HazmatLegs &&
					armor[0] != null && armor[0].getItem() == mod_NukeModMain.HazmatBoots;
		
	
					ItemStack helmet = player.inventory.armorInventory[3]; // helmet slot
	
					if (fullHazmat && helmet != null && helmet.getItem() == mod_NukeModMain.HazmatHelmet) {
						int max = helmet.getMaxDamage();
					
						if (helmet.getItemDamage() < max - 5) {
							helmet.damageItem(5, player);
						} else {
							helmet.setItemDamage(max - 5); // clamp durability at 1
							player.attackEntityFrom(null, 5); // radiation leaks through
						}
					} else {
						// No helmet or not full hazmat → radiation hits directly
						player.attackEntityFrom(null, 5);
					}
					
				} else if (e instanceof EntityCreature){
					e.attackEntityFrom(null, 5);
				}
			}
	
			for (Entity e : entities) {
				if (e instanceof EntityPlayer) {
					EntityPlayer p = (EntityPlayer)e;
	
					// Only play if moving
					if (Math.abs(p.motionX) > 0.01 || Math.abs(p.motionZ) > 0.01) {
						// Use player.ticksExisted as a simple cadence
						if (p.ticksExisted % 4 == 0) { // every 6 ticks ≈ 3 steps per second
							TNM_SoundHelper.playEntitySound(p,
								rand.nextBoolean() ? "mud1.wav" : "mud2.wav",
								0.4F
							);
						}
					}
				}
			}
		} else {
			for (Entity e : entities) {
				if (e instanceof EntityPlayer) {
					EntityPlayer player = (EntityPlayer)e;
					ItemStack[] armor = player.inventory.armorInventory;
					ItemStack[] inventory = player.inventory.mainInventory;
	
					boolean fullHazmat =
					armor[3] != null && armor[3].getItem() == mod_NukeModMain.HazmatHelmet &&
					armor[2] != null && armor[2].getItem() == mod_NukeModMain.HazmatChest &&
					armor[1] != null && armor[1].getItem() == mod_NukeModMain.HazmatLegs &&
					armor[0] != null && armor[0].getItem() == mod_NukeModMain.HazmatBoots;
		
	
					ItemStack helmet = player.inventory.armorInventory[3]; // helmet slot
					int roll = rand.nextInt(10);

					
					boolean hasGeiger = false;
					for (ItemStack stack : inventory) {
						if (stack != null && stack.getItem() == mod_NukeModMain.geigercounter) {
							hasGeiger = true;
							break;
						}
					}
					

					if (fullHazmat && helmet != null && helmet.getItem() == mod_NukeModMain.HazmatHelmet) {
						int max = helmet.getMaxDamage();
					
						if (helmet.getItemDamage() < max - 5) {
							if (roll == 1){
								helmet.damageItem(1, player);

								if (hasGeiger) TNM_SoundHelper.playEntitySound(player, "geiger2.wav", 0.6F);
							}
						} else {
							helmet.setItemDamage(max - 5); // clamp durability at 1
							player.attackEntityFrom(null, 1); // radiation leaks through

							if (hasGeiger) TNM_SoundHelper.playEntitySound(player, "geiger3.wav", 0.6F);
						}
					} else {
						if (roll == 1){
							if (roll == 1){
								player.attackEntityFrom(null, 5);
								
								if (hasGeiger) TNM_SoundHelper.playEntitySound(player, "geiger3.wav", 0.6F);
							}
						}
					}
				}
			}
		}

		// Keep ticking
		world.scheduleBlockUpdate(x, y, z, this.blockID, this.tickRate());
	}

	public int idDropped(int var1, Random var2) {
		return mod_NukeModMain.FlaskNuclearWaste.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 0;
	}

	public boolean shouldSideBeRendered(IBlockAccess var1, int var2, int var3, int var4, int var5) {
		return var5 == 1 ? true : super.shouldSideBeRendered(var1, var2, var3, var4, var5);
	}

	@Override
    public String getTextureFile() {
        return "/NukeTex/terrain.png";
    }
}
