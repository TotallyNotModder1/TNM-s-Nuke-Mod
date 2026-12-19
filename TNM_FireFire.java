package net.minecraft.src;
import java.util.List;
import java.util.Random;

public class TNM_FireFire {

    public TNM_FireFire(World world, int x, int y, int z){
        this.createCrater(world, x, y, z);
        this.ShockwaveDamage(world, x, y, z);
    }

    public void createCrater(World world, int x, int y, int z) {
        int radius = 10;
        double fuzziness = 0.5;
    
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int distSq = dx*dx + dy*dy + dz*dz;
                    double dist2 = Math.sqrt(distSq);
                    double edgeFactor = dist2 / radius; // 0 at center, 1 at edge
                    if (edgeFactor < 0.8 || world.rand.nextDouble() > fuzziness) {
                        if (distSq <= radius*radius) {
                            int id = world.getBlockId(x + dx, y + dy, z + dz);
                            int idabove = world.getBlockId(x + dx, y + dy + 1, z + dz);
                            Block block = Block.blocksList[id];

                            if (idabove == 0 && id > 0){
                                int roll = world.rand.nextInt(10);
                                if (roll == 1) {
                                    world.setBlockWithNotify(x + dx, y + dy + 1, z + dz, Block.fire.blockID);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void ShockwaveDamage(World world, int x, int y, int z) {
        int damageRadius = 6;
    
        List<Entity> entities = world.getEntitiesWithinAABBExcludingEntity(
            null,
            AxisAlignedBB.getBoundingBox(
                x - damageRadius, y - damageRadius, z - damageRadius,
                x + damageRadius, y + damageRadius, z + damageRadius
            )
        );
    
        for (Entity e : entities) {
            if (e instanceof EntityLiving) {
                double dx = e.posX - x;
                double dy = e.posY - y;
                double dz = e.posZ - z;
    
                double dist = Math.sqrt(dx*dx + dy*dy + dz*dz);
                if (dist <= damageRadius && dist > 0.01) {
                    // Damage
                    ((EntityLiving)e).fire = 700;
                }
            }
        }
    }
}

