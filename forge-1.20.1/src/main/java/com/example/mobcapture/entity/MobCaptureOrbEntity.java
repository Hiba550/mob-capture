package com.example.mobcapture.entity;

import com.example.mobcapture.item.ModItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class MobCaptureOrbEntity extends ThrowableItemProjectile {
    public MobCaptureOrbEntity(EntityType<? extends MobCaptureOrbEntity> entityType, Level level) {
        super(entityType, level);
    }

    public MobCaptureOrbEntity(Level level, LivingEntity owner) {
        super(ModEntityTypes.MOB_CAPTURE_ORB.get(), owner, level);
    }

    public MobCaptureOrbEntity(Level level, double x, double y, double z) {
        super(ModEntityTypes.MOB_CAPTURE_ORB.get(), x, y, z, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.MOB_CAPTURE_ORB.get();
    }

    private ParticleOptions getParticle() {
        ItemStack itemstack = this.getItemRaw();
        return new ItemParticleOption(ParticleTypes.ITEM, itemstack);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            ParticleOptions particleOptions = this.getParticle();
            for (int i = 0; i < 8; ++i) {
                this.level().addParticle(particleOptions, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide && result.getEntity() instanceof LivingEntity capturedMob) {
            // Check if the mob can be captured (not a player, not a boss, etc.)
            if (capturedMob instanceof Player) {
                this.level().broadcastEntityEvent(this, (byte)3);
                this.discard();
                return;
            }

            // Get the thrower (player)
            LivingEntity thrower = (LivingEntity) this.getOwner();
            
            // Save all mob data to NBT
            CompoundTag mobData = new CompoundTag();
            capturedMob.saveWithoutId(mobData);
            
            // Create a release orb with the mob data
            ItemStack releaseOrb = new ItemStack(ModItems.MOB_RELEASE_ORB.get());
            CompoundTag itemTag = releaseOrb.getOrCreateTag();
            itemTag.put("CapturedMob", mobData);
            itemTag.putString("MobType", EntityType.getKey(capturedMob.getType()).toString());
            
            // Set custom name to show what was captured
            String mobName = capturedMob.hasCustomName() ? 
                capturedMob.getCustomName().getString() : 
                capturedMob.getType().getDescription().getString();
            releaseOrb.setHoverName(Component.literal("Captured " + mobName));
            
            // Remove the captured mob
            capturedMob.discard();
            
            // Give the release orb to the player or drop it
            if (thrower instanceof Player player) {
                // Success sound
                this.level().playSound(null, player.getX(), player.getY(), player.getZ(), 
                    SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.5F, 1.0F);
                
                // Give item or drop it
                if (!player.getInventory().add(releaseOrb)) {
                    player.drop(releaseOrb, false);
                }
                
                // Success message
                player.sendSystemMessage(Component.literal("§aCaptured " + mobName + "!"));
            } else {
                // No player, drop at mob location
                this.level().addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(
                    this.level(), capturedMob.getX(), capturedMob.getY(), capturedMob.getZ(), releaseOrb));
            }
            
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }
}
