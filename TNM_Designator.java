package net.minecraft.src;

import java.util.HashMap;

import TNM_AudioManager.TNM_SoundHelper;
import TNM_MiniNuke.TNM_MininukeEntity;
import forge.ITextureProvider;

public class TNM_Designator extends Item implements ITextureProvider{
    private static final int MOD_SURFACE = 0;
    private static final int MODE_AIR  = 1;

    public TNM_Designator(int id) {
        super(id);
        this.maxStackSize = 1;
        this.setMaxDamage(1);
        this.setHasSubtypes(true);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        int mode = stack.getItemDamage() == MODE_AIR ? MODE_AIR : MOD_SURFACE;
        double fuze;

        if (player.isSneaking()) {
            int nextMode = (mode == MOD_SURFACE) ? MODE_AIR : MOD_SURFACE;
            stack.setItemDamage(nextMode);
            TNM_SoundHelper.playEntitySound(player, "button9.wav", 0.8F);
            player.addChatMessage(nextMode == MOD_SURFACE ? "MODE: Surface Burst" : "MODE: Air Burst");
            return stack;
        }

        if (mode == 0){
            fuze = 1;
        } else {
            fuze = 45;
        }

        // Ray trace from player’s eyes
        float pitch = player.rotationPitch;
        float yaw = player.rotationYaw;
        double px = player.posX;
        double py = player.posY + (double)player.getEyeHeight();
        double pz = player.posZ;
        Vec3D start = Vec3D.createVector(px, py, pz);
        Vec3D look = player.getLookVec();
        Vec3D end = start.addVector(look.xCoord * 200.0D, look.yCoord * 200.0D, look.zCoord * 200.0D);

        MovingObjectPosition mop = world.rayTraceBlocks(start, end);
        if (mop != null && mop.typeOfHit == EnumMovingObjectType.TILE) {
            int x = mop.blockX;
            int y = mop.blockY;
            int z = mop.blockZ;
            int id = world.getBlockId(x, y, z);

            player.addChatMessage("INCOMING");
            TNM_SoundHelper.playGlobalSound("button14.wav", 1.0F, false);

            if (id > 0) {
                if (!world.multiplayerWorld) {
                    TNM_EntityFallingBomb nuke = new TNM_EntityFallingBomb(world,
                        x, 256, z, fuze);
                    world.entityJoinedWorld(nuke);
                }
            }
        } else {
            player.addChatMessage("TARGET TOO FAR AWAY");
            TNM_SoundHelper.playGlobalSound("blip1.wav", 1.0F, false);
        }
        return stack;
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
