package com.swacky.totem_accessory.mixin;

import com.swacky.ohmega.api.AccessoryHelper;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Attackable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin extends Entity implements Attackable {
    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @SuppressWarnings("NameDoesntMatchTargetClass")
    @Inject(
            method = "checkTotemDeathProtection",
            at = @At(
                    value = "RETURN",
                    ordinal = 1),
            cancellable = true)
    public void checkTotemDeathProtection(DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity inst = (LivingEntity) (Object) this;

        if (!cir.getReturnValue() && inst instanceof Player player) {
            ItemStack stack = null;

            for (ItemStack candidate : AccessoryHelper.getStacks(player)) {
                if (candidate.is(Items.TOTEM_OF_UNDYING)) {
                    ItemStack copy = candidate.copy();

                    candidate.shrink(1);
                    stack = copy;
                }
            }

            if (stack != null) {
                if (inst instanceof ServerPlayer svr) {
                    svr.awardStat(Stats.ITEM_USED.get(stack.getItem()));
                    CriteriaTriggers.USED_TOTEM.trigger(svr, stack);
                    gameEvent(GameEvent.ITEM_INTERACT_FINISH);
                }

                inst.setHealth(1.0F);
                inst.removeAllEffects();
                inst.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
                inst.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
                inst.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 800, 0));
                level().broadcastEntityEvent(this, (byte) 35);
                cir.setReturnValue(true);
            }
        }
    }
}
