package net.minecraft.src;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;

public class TNM_ParticleManager {
    public static final List<TNM_SmokeSystem> particles = new ArrayList<TNM_SmokeSystem>();

    public static void add(TNM_SmokeSystem fx) {
        if (fx != null) {
            particles.add(fx);
        }
    }

    public static void update() {
        Iterator<TNM_SmokeSystem> it = particles.iterator();
        while (it.hasNext()) {
            TNM_SmokeSystem fx = it.next();
            fx.onUpdate();
            if (fx.isDead) {
                it.remove();
            }
        }
    }

    public static void render(Entity viewer, float partialTick, String texturePath) {
        if (particles.isEmpty()) {
            return;
        }

        Minecraft mc = ModLoader.getMinecraftInstance();
        float rotX = MathHelper.cos(viewer.rotationYaw * 3.141593F / 180.0F);
        float rotZ = MathHelper.sin(viewer.rotationYaw * 3.141593F / 180.0F);
        float rotYZ = -rotZ * MathHelper.sin(viewer.rotationPitch * 3.141593F / 180.0F);
        float rotXY = rotX * MathHelper.sin(viewer.rotationPitch * 3.141593F / 180.0F);
        float rotXZ = MathHelper.cos(viewer.rotationPitch * 3.141593F / 180.0F);

        EntityFX.interpPosX = viewer.lastTickPosX + (viewer.posX - viewer.lastTickPosX) * partialTick;
        EntityFX.interpPosY = viewer.lastTickPosY + (viewer.posY - viewer.lastTickPosY) * partialTick;
        EntityFX.interpPosZ = viewer.lastTickPosZ + (viewer.posZ - viewer.lastTickPosZ) * partialTick;

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.renderEngine.getTexture(texturePath));
        Tessellator tess = Tessellator.instance;
        tess.startDrawingQuads();

        for (int i = 0; i < particles.size(); i++) {
            TNM_SmokeSystem fx = particles.get(i);
            if (!fx.isDead) {
                fx.renderParticle(tess, partialTick, rotX, rotXZ, rotZ, rotYZ, rotXY);
            }
        }

        tess.draw();
    }

    public static void clear() {
        particles.clear();
    }
}