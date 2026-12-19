package net.minecraft.src;

import forge.ITextureProvider;

public class TNM_Fuel extends Item implements ITextureProvider {

    public TNM_Fuel(int id, int maxdamage) {
        super(id);
        this.setMaxStackSize(1); // like a bucket
        this.setMaxDamage(maxdamage);
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
