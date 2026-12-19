package net.minecraft.src;

import forge.IArmorTextureProvider;
import forge.ITextureProvider;

public class TNM_Armor extends ItemArmor implements ITextureProvider {

    public TNM_Armor(int id, int level, int renderIndex, int slot) {
        super(id, 0, renderIndex, slot);
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
