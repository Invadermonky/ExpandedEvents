package com.expandedevents.api.event.entity.living;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

/**
 * FindTotemOfUndyingEvent is fired in the {@link EntityLivingBase#checkTotemDeathProtection(DamageSource)} following
 * fatal damage while the entity is not holding a Totem of Undying in their main or offhand.
 * <p>
 * This event is primarily intended for defining Totem of Undying items that are located in an inventory separate from
 * the entity's mainhand or offhand.
 * <p>
 * This event is not {@link Cancelable}.<br>
 * This Event does not have a {@link Result}.<br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}.
 */
public class TotemOfUndyingLocateEvent extends LivingEvent {
    private ItemStack totem;

    public TotemOfUndyingLocateEvent(EntityLivingBase entity, ItemStack totem) {
        super(entity);
        this.totem = totem;
    }

    /**
     * Returns the Totem of Undying item being consumed by this event.
     */
    public ItemStack getTotem() {
        return totem;
    }

    /**
     * Sets the Totem of Undying item being consumed by this event.
     * <p>
     * Subscribers are responsible for any ItemStack consuming caused by this event, whether it be shrinking or
     * damaging the item. As a result, you should ensure the <code>getTotem()</code> return value is empty
     * prior to any internal handling.
     */
    public void setTotem(ItemStack totem) {
        this.totem = totem.copy();
    }
}
