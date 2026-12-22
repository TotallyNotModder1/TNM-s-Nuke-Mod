package TNM_BakerExplosion;

import TNM_MiniNuke.TNM_MiniNukeMushroomCloud;
import TNM_RegularNukeExplosion.TNM_BaseCloudHandler;
import TNM_RegularNukeExplosion.TNM_BurnWaveHandler;
import TNM_RegularNukeExplosion.TNM_EntityCustomFX;
import TNM_RegularNukeExplosion.TNM_HeatWaveHandler;
import TNM_RegularNukeExplosion.TNM_MHeadHandler;
import TNM_RegularNukeExplosion.TNM_MHeadHandlerOShell;
import TNM_RegularNukeExplosion.TNM_ShockwaveHandler;
import TNM_RegularNukeExplosion.TNM_StemHandler;
import TNM_RegularNukeExplosion.TNM_WilsonCloudHandler;
import TNM_RegularNukeExplosion.TNM_WilsonCloudLarge;
import net.minecraft.src.Entity;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.TNM_NuclearExplosionDamage;
import net.minecraft.src.World;
import net.minecraft.src.mod_NukeModMain;

public class TNM_BakerExplosion extends Entity{
    private int radius;

    public TNM_BakerExplosion(World world, double x, double y, double z, int size) {
        super(world);
        this.setPosition(x, y, z);
        this.radius = size;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        double py = worldObj.getHeightValue((int)this.posX, (int)this.posZ);
        TNM_ShockwaveHandler Shockwave = new TNM_ShockwaveHandler(worldObj, this.posX, this.posY, this.posZ, radius, false);
        TNM_BurnWaveHandler Burnwave = new TNM_BurnWaveHandler(worldObj, this.posX, this.posY, this.posZ, radius / 2);
        TNM_BaseCloudHandler basecloud = new TNM_BaseCloudHandler (worldObj, this.posX, this.posY, this.posZ, false, radius / 2, 800);
        TNM_BaseCloudHandler basecloud2 = new TNM_BaseCloudHandler (worldObj, this.posX, this.posY, this.posZ, true, radius / 2, 800);
        TNM_HeatWaveHandler Heatwave = new TNM_HeatWaveHandler(worldObj, this.posX, this.posY, this.posZ, radius);
        TNM_BakerCloud Mushroomcloud = new TNM_BakerCloud(worldObj, this.posX, this.posY, this.posZ, 1);
        TNM_EntityCustomFX effect = new TNM_EntityCustomFX(worldObj, posX, posY, posZ,
            0, 0.2D, 0, 30, 0, 100, 25, 500);
        if (ticksExisted == 1){
            worldObj.entityJoinedWorld(effect);
            worldObj.entityJoinedWorld(Heatwave);
            mod_NukeModMain.triggerNukeBlastStep2(worldObj, (int)this.posX, (int)this.posY, (int)this.posZ, 25, 0.5);
            TNM_NuclearExplosionDamage.NuclearDamage(worldObj, (int)this.posX, (int)this.posY, (int)this.posZ, 50, 35, radius);
        }  

        if (ticksExisted == 3){
            mod_NukeModMain.triggerNukeBlastStep2(worldObj, (int)Math.floor(this.posX), (int)Math.floor(this.posY) + 4, (int)Math.floor(this.posZ), 60, 0.5);
        }

        if (ticksExisted == 5){
            worldObj.playSoundEffect(posX, posY, posZ, "ambient.weather.thunder", 2000.0F, 0.05F + rand.nextFloat() * 0.2F);
            worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 2000.0F, 0.05F + rand.nextFloat() * 0.2F);
            worldObj.entityJoinedWorld(Burnwave);
        }
    
        if (ticksExisted == 10){
            mod_NukeModMain.triggerNukeCrater(worldObj, (int)this.posX, (int)this.posY, (int)this.posZ, 20, 25, 0.3);
            worldObj.entityJoinedWorld(basecloud);
            worldObj.entityJoinedWorld(basecloud2);
            worldObj.entityJoinedWorld(Shockwave);
        }
        if (ticksExisted == 15){
            TNM_NuclearExplosionDamage.NuclearDamage(worldObj, (int)this.posX, (int)this.posY, (int)this.posZ, 0, 35, 0);
            for (int i = 0; i < 35; i++) {
                double px = this.posX + (rand.nextDouble() * 0.6 - 0.3);
                double pz = this.posZ + (rand.nextDouble() * 0.6 - 0.3);
    
                double vel = rand.nextDouble() * 0.2D;
                float scale = (float)(30F + rand.nextInt(40));
            
                mod_NukeModMain.spawnStemparticle(
                    worldObj, "Smoke", px, py, pz, 
                    0.0D, vel, 0.0D,      // 0.2D velocity
                    scale, 1500 + rand.nextInt(7), 500,       // Scale, Lifespan, Freeze Tick
                    false,                 // dragOn = false
                    0.3F, 0.3F, 0.3F
                );
            }
            for (int i = 0; i < 25; i++) {
                double px = this.posX + (rand.nextDouble() * 0.6 - 0.3);
                double pz = this.posZ + (rand.nextDouble() * 0.6 - 0.3);
    
                double vel = rand.nextDouble() * 0.2D;
                float scale = (float)(20F + rand.nextInt(30));
            
                mod_NukeModMain.spawnStemparticle(
                    worldObj, "Smoke", px, py, pz, 
                    0.0D, vel, 0.0D,      // 0.2D velocity
                    scale, 1500 + rand.nextInt(7), 500,       // Scale, Lifespan, Freeze Tick
                    false,                 // dragOn = false
                    0.3F, 0.3F, 0.3F
                );
            }
            worldObj.entityJoinedWorld(Mushroomcloud);
        }
        if (ticksExisted > 1 && ticksExisted < 20){
            worldObj.playSoundEffect(posX, posY, posZ, "ambient.weather.thunder", 50.0F, 0.05F + rand.nextFloat() * 0.2F);
        }
        if (ticksExisted >= 40){
            this.setEntityDead();
        }
    }

    
    @Override
    protected void entityInit() {}
    @Override
    protected void writeEntityToNBT(NBTTagCompound nbttagcompound) {

    }
    @Override
    protected void readEntityFromNBT(NBTTagCompound nbttagcompound) {

    }
}
