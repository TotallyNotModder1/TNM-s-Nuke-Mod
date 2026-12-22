package net.minecraft.src;

import TNM_AudioManager.TNM_SoundHelper;
import TNM_BakerExplosion.TNM_PieEntity;
import TNM_MiniNuke.TNM_MininukeEntity;
import forge.ITextureProvider;

public class TNM_PieItem extends ItemReed implements ITextureProvider{

    public TNM_PieItem(int id, Block block){
        super(id, block);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (player.isSneaking()) {
            if (!world.multiplayerWorld) {
                TNM_PieEntity piebomb = new TNM_PieEntity(world,
                player.posX, player.posY, player.posZ);

                // Give it forward velocity like a rocket
                float velocity = 2F; // tweak for speed
                piebomb.motionX = -Math.sin(player.rotationYaw / 180.0F * (float)Math.PI)
                            * Math.cos(player.rotationPitch / 180.0F * (float)Math.PI) * velocity;
                piebomb.motionZ =  Math.cos(player.rotationYaw / 180.0F * (float)Math.PI)
                            * Math.cos(player.rotationPitch / 180.0F * (float)Math.PI) * velocity;
                piebomb.motionY = -Math.sin(player.rotationPitch / 180.0F * (float)Math.PI) * velocity;

                world.entityJoinedWorld(piebomb);
                --stack.stackSize;
                return stack;
            }
        }
        return stack;
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
