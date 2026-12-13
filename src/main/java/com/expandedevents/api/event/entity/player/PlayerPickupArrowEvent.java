package com.expandedevents.api.event.entity.player;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

/**
 * PlayerPickupArrowEvent is fired whenever the player attempts to pick up an arrow on the ground.
 * <p>
 * This event is {@link Cancelable}.<br>
 * This event does not have a {@link Result}.<br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}.
 */
@Cancelable
public class PlayerPickupArrowEvent extends PlayerEvent {
    private final EntityArrow entityArrow;
    private final ItemStack arrowStack;
    private final EntityArrow.PickupStatus originalPickupStatus;

    public PlayerPickupArrowEvent(EntityPlayer player, EntityArrow entityArrow, ItemStack arrowStack) {
        super(player);
        this.entityArrow = entityArrow;
        this.arrowStack = arrowStack;
        this.originalPickupStatus = entityArrow.pickupStatus;
    }

    /**
     * Returns the arrow being picked up.
     */
    public EntityArrow getEntityArrow() {
        return entityArrow;
    }

    /**
     * Returns the arrow contained within the EntityArrow.
     */
    public ItemStack getArrowStack() {
        return arrowStack;
    }

    /**
     * Returns the original pickup status of the arrow.
     */
    public EntityArrow.PickupStatus getOriginalPickupStatus() {
        return this.originalPickupStatus;
    }

    /**
     * Returns the pickup status of the arrow.
     */
    public EntityArrow.PickupStatus getPickupStatus() {
        return this.getEntityArrow().pickupStatus;
    }

    /**
     * Sets the pickup status for the arrow.
     */
    public void setPickupStatus(EntityArrow.PickupStatus pickupStatus) {
        this.getEntityArrow().pickupStatus = pickupStatus;
    }

    @Override
    public void setCanceled(boolean cancel) {
        if(cancel) {
            this.setPickupStatus(EntityArrow.PickupStatus.DISALLOWED);
        }
        super.setCanceled(cancel);
    }
}
