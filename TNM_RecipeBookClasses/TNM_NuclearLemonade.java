package TNM_RecipeBookClasses;

import TNM_AudioManager.TNM_SoundHelper;
import TNM_Weather.TNM_FalloutWeather;
import TNM_Weather.TNM_RadiationManager;
import forge.ITextureProvider;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;
import net.minecraft.src.World;
import net.minecraft.src.mod_NukeModMain;

public class TNM_NuclearLemonade extends Item implements ITextureProvider{ 
    private final TNM_RadiationManager manager;

    public TNM_NuclearLemonade(int id, TNM_RadiationManager manager){
        super(id);
        this.setMaxStackSize(1);
        this.manager = manager;
    }



    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {

        // give and clear radiation
        Double dosage = this.manager.getRadiationLevel(player);
        if (player.isSneaking()) {
            this.manager.clear(player);
        }
        else {
            this.manager.setRadiationLevel(player, dosage + 30);
            TNM_SoundHelper.playEntitySound(player, "geiger3.wav", 1.0F);
        }

        return stack;
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
