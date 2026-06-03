package com.swacky.totem_accessory.mixin;

import com.swacky.ohmega.api.common.dataattachment.AccessoryData;
import com.swacky.ohmega.api.common.item.AccessoryHelper;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @SuppressWarnings("DataFlowIssue")
    @Inject(
            method = "checkTotemDeathProtection",
            at = @At(
                    value = "RETURN",
                    ordinal = 1),
            cancellable = true)
    public void checkTotemDeathProtection(DamageSource killingDamage, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;

        if (!cir.getReturnValue()) {
            AccessoryData data = AccessoryHelper.getData(entity);
            ItemStack stack = null;

            for (int i = 0; i < data.size(); i++) {
                ItemStack candidate = data.getStackInSlot(i);

                if (candidate.has(DataComponents.DEATH_PROTECTION)) {
                    ItemStack copy = candidate.copy();

                    candidate.shrink(1);
                    data.sendSync(entity, i);
                    stack = copy;
                }
            }

            if (stack != null) {
                if (entity instanceof ServerPlayer svr) {
                    svr.awardStat(Stats.ITEM_USED.get(stack.getItem()));
                    CriteriaTriggers.USED_TOTEM.trigger(svr, stack);
                    stack.causeUseVibration(entity, GameEvent.ITEM_INTERACT_FINISH);
                }

                entity.setHealth(1);
                stack.get(DataComponents.DEATH_PROTECTION).applyEffects(stack, entity);
                entity.level().broadcastEntityEvent(entity, (byte) 35);
                cir.setReturnValue(true);
            }
        }
    }
}
