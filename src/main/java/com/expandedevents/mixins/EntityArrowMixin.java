package com.expandedevents.mixins;

import com.expandedevents.api.event.entity.player.PlayerPickupArrowEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityArrow.class)
public abstract class EntityArrowMixin extends Entity {
    @Shadow protected boolean inGround;
    @Shadow public int arrowShake;

    @Shadow protected abstract ItemStack getArrowStack();

    public EntityArrowMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "onCollideWithPlayer", at = @At("HEAD"), cancellable = true)
    private void injectArrowPickupEvent(EntityPlayer player, CallbackInfo ci) {
        if(!this.world.isRemote && this.inGround && this.arrowShake <= 0) {
            @SuppressWarnings("DataFlowIssue")
            PlayerPickupArrowEvent event = new PlayerPickupArrowEvent(player, (EntityArrow) (Object) this, this.getArrowStack());
            //Event cancelling is handled by the subsequent MC code.
            MinecraftForge.EVENT_BUS.post(event);
            //Minecraft does not have a check for the arrow entity, so this prevents arrow duping.
            if(!event.getEntityArrow().isEntityAlive()) {
                ci.cancel();
            }
        }
    }
}
