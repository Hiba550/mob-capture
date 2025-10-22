package com.example.mobcapture.entity;

import com.example.mobcapture.item.ModItems;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

import java.util.Optional;

public class MobReleaseOrbEntity extends ThrowableItemProjectile {
    private ItemStack originalItem = ItemStack.EMPTY;
    
    public MobReleaseOrbEntity(EntityType<? extends MobReleaseOrbEntity> entityType, Level level) {
        super(entityType, level);
    }

    public MobReleaseOrbEntity(Level level, LivingEntity owner) {
        super(ModEntityTypes.MOB_RELEASE_ORB.get(), owner, level);
    }

    public MobReleaseOrbEntity(Level level, double x, double y, double z) {
        super(ModEntityTypes.MOB_RELEASE_ORB.get(), x, y, z, level);
    }
    
    public void setOriginalItem(ItemStack stack) {
        this.originalItem = stack.copy();
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.MOB_RELEASE_ORB.get();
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
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            // Get the item data if available
            ItemStack itemToUse = !originalItem.isEmpty() ? originalItem : this.getItem();
            CompoundTag tag = itemToUse.getTag();
            
            if (tag != null && tag.contains("CapturedMob")) {
                CompoundTag mobData = tag.getCompound("CapturedMob");
                String mobTypeString = tag.getString("MobType");
                
                try {
                    // Get the entity type from registry
                    ResourceLocation mobTypeId = new ResourceLocation(mobTypeString);
                    Optional<EntityType<?>> entityTypeOpt = BuiltInRegistries.ENTITY_TYPE.getOptional(mobTypeId);
                    
                    if (entityTypeOpt.isPresent()) {
                        EntityType<?> entityType = entityTypeOpt.get();
                        
                        // Create the entity
                        Entity entity = entityType.create(this.level());
                        if (entity != null) {
                            // Load the saved data
                            entity.load(mobData);
                            
                            // Set position to where the orb landed
                            entity.setPos(this.getX(), this.getY(), this.getZ());
                            
                            // Spawn the entity
                            this.level().addFreshEntity(entity);
                            
                            // Success sound
                            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), 
                                SoundEvents.ENDER_PEARL_THROW, SoundSource.NEUTRAL, 1.0F, 1.0F);
                            
                            // Message to thrower
                            if (this.getOwner() instanceof Player player) {
                                String mobName = entity.hasCustomName() ? 
                                    entity.getCustomName().getString() : 
                                    entity.getType().getDescription().getString();
                                player.sendSystemMessage(Component.literal("§aReleased " + mobName + "!"));
                            }
                        }
                    } else {
                        // Failed to find entity type
                        if (this.getOwner() instanceof Player player) {
                            player.sendSystemMessage(Component.literal("§cFailed to release mob: Unknown type " + mobTypeString));
                        }
                    }
                } catch (Exception e) {
                    // Error releasing mob
                    if (this.getOwner() instanceof Player player) {
                        player.sendSystemMessage(Component.literal("§cFailed to release mob!"));
                    }
                }
            } else {
                // No mob data, just show message
                if (this.getOwner() instanceof Player player) {
                    player.sendSystemMessage(Component.literal("§cNo mob captured in this orb!"));
                }
            }
            
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }
}
