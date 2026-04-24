package com.swacky.totem_accessory.mixin;

import com.swacky.ohmega.api.AccessoryHelper;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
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
                if (candidate.has(DataComponents.DEATH_PROTECTION)) {
                    ItemStack copy = candidate.copy();

                    candidate.shrink(1);
                    stack = copy;
                }
            }

            if (stack != null) {
                if (inst instanceof ServerPlayer svr) {
                    svr.awardStat(Stats.ITEM_USED.get(stack.getItem()));
                    CriteriaTriggers.USED_TOTEM.trigger(svr, stack);
                    stack.causeUseVibration(inst, GameEvent.ITEM_INTERACT_FINISH);
                }

                inst.setHealth(1);
                //noinspection DataFlowIssue
                stack.get(DataComponents.DEATH_PROTECTION).applyEffects(stack, inst);
                inst.level().broadcastEntityEvent(inst, (byte) 35);
                cir.setReturnValue(true);
            }
        }
    }
}
