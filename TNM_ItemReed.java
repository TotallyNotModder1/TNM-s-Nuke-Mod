package net.minecraft.src;

import forge.ITextureProvider;

public class TNM_ItemReed extends ItemReed implements ITextureProvider{

    public TNM_ItemReed(int id, Block block){
        super(id, block);
    }

    @Override
    public String getTextureFile() {
        return "/NukeTex/items.png";
    }
}
