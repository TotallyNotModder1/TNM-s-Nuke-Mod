package net.minecraft.src;

import forge.ITextureProvider;

public class TNM_Item extends Item implements ITextureProvider{

    public TNM_Item (int id){
        super(id);
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
