package com.expandedevents.api.event.entity.living;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

import java.util.ArrayList;
import java.util.List;

/**
 * TotemOfUndyingActivationEvent is fired in the {@link EntityLivingBase#checkTotemDeathProtection(DamageSource)} after
 * a Totem of Undying item is found in the mainhand, offhand, or via the {@link TotemOfUndyingLocateEvent} event.
 * <p>
 * This event is not {@link Cancelable}.<br>
 * This Event does not have a {@link Result}.<br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}.
 */
public class TotemOfUndyingActivationEvent extends LivingEvent {
    private final ItemStack totem;
    private float activationHealth;
    private boolean clearActivePotions;
    private final List<PotionEffect> activationEffects;

    public TotemOfUndyingActivationEvent(EntityLivingBase entity, ItemStack totem) {
        super(entity);
        this.totem = totem;
        this.activationHealth = 1.0f;
        this.clearActivePotions = true;
        this.activationEffects = new ArrayList<>();
        this.activationEffects.add(new PotionEffect(MobEffects.REGENERATION, 900, 1));
        this.activationEffects.add(new PotionEffect(MobEffects.ABSORPTION, 100, 1));
    }

    /**
     * Returns the Totem of Undying item being consumed by this event.
     */
    public ItemStack getTotem() {
        return totem;
    }

    /**
     * Returns the amount of health the entity will have following the totem activation.
     */
    public float getPostActivationHealth() {
        return activationHealth;
    }

    /**
     * Sets the amount of health the entity will have following the totem activation.
     */
    public void setPostActivationHealth(float activationHealth) {
        this.activationHealth = activationHealth;
    }

    /**
     * Returns whether all active potion effects will be removed following the totem activation.
     */
    public boolean shouldClearActivePotions() {
        return clearActivePotions;
    }

    /**
     * Sets whether all active potion effects will be removed following the totem activation.
     */
    public void setClearActivePotions(boolean clearActivePotions) {
        this.clearActivePotions = clearActivePotions;
    }

    /**
     * Returns all potion effects that will be applied following the totem activation.
     */
    public List<PotionEffect> getActivationEffects() {
        return activationEffects;
    }

    /**
     * Adds a new potion effect that will be applied following the totem activation.
     */
    public void addActivationEffect(PotionEffect effect) {
        this.activationEffects.add(effect);
    }

    /**
     * Removes all potion effects that will be applied following the totem effect.
     */
    public void clearActivationEffects() {
        this.activationEffects.clear();
    }
}
