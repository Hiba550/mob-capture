package com.example.mobcapture.entity;

import com.example.mobcapture.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class MobCaptureOrbEntity extends ThrownItemEntity {
    public MobCaptureOrbEntity(EntityType<? extends MobCaptureOrbEntity> entityType, World world) {
        super(entityType, world);
    }

    public MobCaptureOrbEntity(World world, LivingEntity owner) {
        super(ModEntityTypes.MOB_CAPTURE_ORB, owner, world, new ItemStack(ModItems.MOB_CAPTURE_ORB));
    }

    public MobCaptureOrbEntity(World world, double x, double y, double z) {
        super(ModEntityTypes.MOB_CAPTURE_ORB, x, y, z, world, new ItemStack(ModItems.MOB_CAPTURE_ORB));
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.MOB_CAPTURE_ORB;
    }

    private ParticleEffect getParticleParameters() {
        return new ItemStackParticleEffect(ParticleTypes.ITEM, this.getStack());
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 3) {
            ParticleEffect particleEffect = this.getParticleParameters();
            for (int i = 0; i < 8; ++i) {
                this.getWorld().addParticle(particleEffect, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        if (!this.getWorld().isClient) {
            if (entityHitResult.getEntity() instanceof net.minecraft.entity.LivingEntity) {
                this.getWorld().getServer().getCommandManager().executeWithPrefix(
                    this.getWorld().getServer().getCommandSource(),
                    "execute as " + entityHitResult.getEntity().getUuidAsString() + 
                    " at @s run function mobcapture:capture/store_and_process"
                );
            }
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            this.getWorld().sendEntityStatus(this, (byte)3);
            this.discard();
        }
    }
}
