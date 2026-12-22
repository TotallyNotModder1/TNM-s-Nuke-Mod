package TNM_BakerExplosion;

import java.util.Random;

import net.minecraft.src.Entity;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.World;
import net.minecraft.src.mod_NukeModMain;

public class TNM_BakerCloud extends Entity{
    private float sizemultiplier;

    public TNM_BakerCloud(World world, double x, double y, double z, float SizeMultiplier) {
        super(world);
        this.setPosition(x, y, z);
        this.sizemultiplier = SizeMultiplier;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.motionY = 0.2D;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        ++ticksExisted;
        
        float color1 = 0.9F;
        float color2 = 0.5F;
        float color3 = 0.0F;
        float latescale = 16 + worldObj.rand.nextInt(10) * sizemultiplier;
        boolean hot = true;
        
        double spin = this.ticksExisted * 1 * sizemultiplier; // rotation speed
        double spinB = this.ticksExisted * 1 * sizemultiplier; // rotation speed

        if (ticksExisted >= 680 * sizemultiplier){
            color1 = 0.35F;
            color2 = 0.35F;
            color3 = 0.35F;
            latescale = 30 + worldObj.rand.nextInt(10) * sizemultiplier;
            hot = false;
        }

        //--------------Inner--------------//
        int samples = (int) (4 * Math.sqrt(sizemultiplier)); // number of particles per tick
        double R = 5.0 * sizemultiplier;   // major radius
        double r = 2.5 * sizemultiplier;   // minor radius
    
        
    
        for (int i = 0; i < samples; i++) {
            double theta = (2.0 * Math.PI * i) / samples + spin;
            double phi = (this.rand.nextDouble() * 2.0 * Math.PI);
        
            double px = this.posX + (R + r * Math.cos(phi)) * Math.cos(theta);
            double py = this.posY + r * Math.sin(phi);
            double pz = this.posZ + (R + r * Math.cos(phi)) * Math.sin(theta);
        
            // Tangent direction around the tube (derivative wrt phi)
            double vx = +Math.sin(phi) * Math.cos(theta);
            double vy = -Math.cos(phi);   // <-- flipped sign
            double vz = +Math.sin(phi) * Math.sin(theta);
        
            // Normalize and scale velocity
            double mag = Math.sqrt(vx*vx + vy*vy + vz*vz);
            vx /= mag;
            vy /= mag;
            vz /= mag;
        
            double speed = 0.1D; // tweak for smoothness
            vx *= speed;
            vy *= speed;
            vz *= speed;

            float scale = latescale;
        
            mod_NukeModMain.spawnTNMParticle(worldObj, "Flash",
                px, py, pz,
                vx, vy, vz, 0.0F,
                1F,
                0.9F,
                0.9F,
                1,
                scale,
                true,
                60,
                false,
                false,
                0.3F,
                0.3F,
                0.3F,
                50F,
                true
            );
        }
        //--------------Outer--------------//
        int samplesB = (int) (7 * Math.sqrt(sizemultiplier)); // number of particles per tick
        double RB = 12.5 * sizemultiplier;   // major radius
        double rB = 5.0 * sizemultiplier;   // minor radius
    
        
    
        for (int i = 0; i < samplesB; i++) {
            double theta = (2.0 * Math.PI * i) / samplesB + spinB;
            double phi = (this.rand.nextDouble() * 2.0 * Math.PI);
        
            double px = this.posX + (RB + rB * Math.cos(phi)) * Math.cos(theta);
            double py = this.posY + rB * Math.sin(phi);
            double pz = this.posZ + (RB + rB * Math.cos(phi)) * Math.sin(theta);
        
            // Tangent direction around the tube (derivative wrt phi)
            double vx = +Math.sin(phi) * Math.cos(theta);
            double vy = -Math.cos(phi);   // <-- flipped sign
            double vz = +Math.sin(phi) * Math.sin(theta);
        
            // Normalize and scale velocity
            double mag = Math.sqrt(vx*vx + vy*vy + vz*vz);
            vx /= mag;
            vy /= mag;
            vz /= mag;
        
            double speed = 0.1D; // tweak for smoothness
            vx *= speed;
            vy *= speed;
            vz *= speed;
        
            mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                px, py, pz,
                vx, vy, vz, 0.0F,
                color1,
                color2,
                color3,
                1,
                (float) (35 + worldObj.rand.nextInt(10) * Math.sqrt(sizemultiplier)),
                hot,
                60,
                false,
                false,
                0.3F,
                0.3F,
                0.3F,
                10F,
                true
            );
        }
        //--------------Shell--------------//
        if (ticksExisted < 680 * sizemultiplier){
            int samplesC = (int) (4 * Math.sqrt(sizemultiplier)); // number of particles per tick
            double RC = 13.0 * Math.sqrt(sizemultiplier);   // major radius
            double rC = 6.0 * Math.sqrt(sizemultiplier);   // minor radius
        
            double spinC = this.ticksExisted * 2 * sizemultiplier; // rotation speed
        
            for (int i = 0; i < samplesC; i++) {
                double theta = (2.0 * Math.PI * i) / samplesC + spinC;
                double phi = (this.rand.nextDouble() * 2.0 * Math.PI);
            
                double px = this.posX + (RC + rC * Math.cos(phi)) * Math.cos(theta);
                double py = this.posY + rC * Math.sin(phi);
                double pz = this.posZ + (RC + rC * Math.cos(phi)) * Math.sin(theta);
            
                // Tangent direction around the tube (derivative wrt phi)
                double vx = +Math.sin(phi) * Math.cos(theta);
                double vy = -Math.cos(phi);   // <-- flipped sign
                double vz = +Math.sin(phi) * Math.sin(theta);
            
                // Normalize and scale velocity
                double mag = Math.sqrt(vx*vx + vy*vy + vz*vz);
                vx /= mag;
                vy /= mag;
                vz /= mag;
            
                double speed = 0.2D; // tweak for smoothness
                vx *= speed;
                vy *= speed;
                vz *= speed;
                
                
                mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                    px, py, pz,
                    vx, vy, vz, 0.0F,
                    1F,
                    0.8F,
                    0.0F,
                    1,
                    (float) (25+ worldObj.rand.nextInt(4) * Math.sqrt(sizemultiplier)),
                    hot,
                    60,
                    false,
                    false,
                    0.3F,
                    0.3F,
                    0.3F,
                    10F,
                    true
                );
            }
        }


        /* 
        if (ticksExisted >= 30 * Math.sqrt(sizemultiplier)){
            int samplesD = (int) (2 * Math.sqrt(sizemultiplier)); // number of particles per tick
            double RD = 8.0 * Math.sqrt(sizemultiplier);   // major radius
            double rD = 4.0 * Math.sqrt(sizemultiplier);   // minor radius
        
            double spinD = this.ticksExisted * 0.8 * Math.sqrt(sizemultiplier); // rotation speed
        
            for (int i = 0; i < samplesD; i++) {
                double theta = (2.0 * Math.PI * i) / samplesD + spinD;
                double phi = (this.rand.nextDouble() * 2.0 * Math.PI);
            
                double px = this.posX + (RD + rD * Math.cos(phi)) * Math.cos(theta);
                double py = this.posY + rD * Math.sin(phi);
                double pz = this.posZ + (RD + rD * Math.cos(phi)) * Math.sin(theta);
            
                // Tangent direction around the tube (derivative wrt phi)
                double vx = +Math.sin(phi) * Math.cos(theta);
                double vy = -Math.cos(phi);   // <-- flipped sign
                double vz = +Math.sin(phi) * Math.sin(theta);
            
                // Normalize and scale velocity
                double mag = Math.sqrt(vx*vx + vy*vy + vz*vz);
                vx /= mag;
                vy /= mag;
                vz /= mag;
            
                double speed = 0.1D; // tweak for smoothness
                vx *= speed;
                vy *= speed;
                vz *= speed;
            
                mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                    px, py - 30, pz,
                    vx, vy, vz, 0.0F,
                    0.45F,
                    0.35F,
                    0.35F,
                    1,
                    (float) (60+ worldObj.rand.nextInt(10) * Math.sqrt(sizemultiplier)),
                    true,
                    30,
                    false,
                    false,
                    0.3F,
                    0.3F,
                    0.3F,
                    10F,
                    true
                );
            }
        }
        */

        int radius = 16; // base radius
        Random rand = worldObj.rand;
        int samples2 = 100; // number of particles per tick

        if (ticksExisted >= 1000 * Math.sqrt(sizemultiplier)){
            for (int i = 0; i < samples2; i++) {
                double theta = rand.nextDouble() * 2.0 * Math.PI; // azimuth
                double phi   = rand.nextDouble() * Math.PI;       // polar angle
        
                double dx = radius * Math.sin(phi) * Math.cos(theta);
                double dy = radius * Math.cos(phi) * 0.5; // vertical compressed
                double dz = radius * Math.sin(phi) * Math.sin(theta);
        
                double px = posX + dx;
                double py = posY + dy;
                double pz = posZ + dz;
        
                mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                    px, py, pz,
                    0.0D, 0.0D, 0.0D, 0.0F,
                    0.35F,  0.35F,  0.35F,
                    1F,
                    70F,
                    false,
                    1000 + worldObj.rand.nextInt(5),
                    false,
                    false,
                    0F, 0F, 0F,
                    0F,
                    false
                );
            }

            this.setEntityDead();
        }
    }

    /* 
    @Override
    public void onUpdate() {
        super.onUpdate();
        this.motionY = 0.2D;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        float Color = 1F;
        float Color2 = 0F;
        int samplesB = 12;



        if (ticksExisted > 100){
            this.motionY = 0;
            Color = 0.3F;
            Color2 = 0.3F;
            samplesB = 6;
        }

        int radius = 16; // base radius
        Random rand = worldObj.rand;
        int samples = 22; // number of particles per tick
        // Flatten factor: starts at 1.0 (perfect sphere), decreases over time
        // Example: after 200 ticks, vertical scale is ~0.2
        double flattenFactor = Math.max(0.2, 1.0 - (ticksExisted / 200.0));
    
        for (int i = 0; i < samples; i++) {
            double theta = rand.nextDouble() * 2.0 * Math.PI; // azimuth
            double phi   = rand.nextDouble() * Math.PI;       // polar angle
    
            double dx = radius * Math.sin(phi) * Math.cos(theta);
            double dy = radius * Math.cos(phi) * flattenFactor; // vertical compressed
            double dz = radius * Math.sin(phi) * Math.sin(theta);
    
            double px = posX + dx;
            double py = posY + dy;
            double pz = posZ + dz;
    
            mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                px, py, pz,
                0.0D, 0.0D, 0.0D, 0.0F,
                Color, Color, Color2,
                1F,
                70F,
                true,
                10,
                false,
                false,
                0F, 0F, 0F,
                0F,
                false
            );
        }

        for (int i = 0; i < 1; i++) {
            double px = this.posX + (worldObj.rand.nextDouble() * 3.0 - 1.0); // random offset -1..+1
            double py = this.posY; // spawn at entity height
            double pz = this.posZ + (worldObj.rand.nextDouble() * 3.0 - 1.0); // random offset -1..+1
            double apx = this.posX + (worldObj.rand.nextDouble() * 6.0 - 2.0); // random offset -1..+1
            double apz = this.posZ + (worldObj.rand.nextDouble() * 6.0 - 2.0);
    
            float scale = 35F + worldObj.rand.nextInt(2); // 45F ± 5
    
            mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                px, py, pz,
                0.0D, 0.0D, 0.0D, 0.0F,   // gravity
                0.3F, 0.3F, 0.3F, // RGB
                1,                  // brightness
                scale,              // initial scale
                false,              // fullbright
                150,                 // lifespan
                false,              // scale aging
                false,              // color aging
                0.3F, 0.3F, 0.3F,   // target RGB
                5F,
                false               // target scale (same as initial)
            );
        }

        if (ticksExisted > 300) {
            for (int i = 0; i < samples; i++) {
                double theta = rand.nextDouble() * 2.0 * Math.PI; // azimuth
                double phi   = rand.nextDouble() * Math.PI;       // polar angle
        
                double dx = radius * Math.sin(phi) * Math.cos(theta);
                double dy = radius * Math.cos(phi) * flattenFactor; // vertical compressed
                double dz = radius * Math.sin(phi) * Math.sin(theta);
        
                double px = posX + dx;
                double py = posY + dy;
                double pz = posZ + dz;
        
                mod_NukeModMain.spawnTNMParticle(worldObj, "Smoke",
                    px, py, pz,
                    0.0D, 0.0D, 0.0D, 0.0F,
                    Color, Color, Color2,
                    1F,
                    70F,
                    true,
                    1200 + worldObj.rand.nextInt(5),
                    false,
                    false,
                    0F, 0F, 0F,
                    0F,
                    false
                );
            }
            setEntityDead();
            return;
        }
    }
    */


    @Override
    protected void entityInit() {}
    @Override
    protected void readEntityFromNBT(NBTTagCompound nbttagcompound) {}
    @Override
    protected void writeEntityToNBT(NBTTagCompound nbttagcompound) {}
}
