/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.DamageSource
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class q {
    @SubscribeEvent
    public void b(LivingAttackEvent livingAttackEvent) {
        block11: {
            boolean bl2;
            LivingAttackEvent livingAttackEvent2;
            bi bi2;
            block10: {
                try {
                    if (livingAttackEvent.getSource() == DamageSource.field_76380_i) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw q.a(runtimeException);
                }
                try {
                    if (!(livingAttackEvent.getEntity() instanceof bi)) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw q.a(runtimeException);
                }
                bi2 = (bi)livingAttackEvent.getEntity();
                try {
                    if (!(bi2 instanceof bg)) break block10;
                    livingAttackEvent.setCanceled(true);
                    break block11;
                }
                catch (RuntimeException runtimeException) {
                    throw q.a(runtimeException);
                }
            }
            try {
                livingAttackEvent2 = livingAttackEvent;
                bl2 = bi2.r() != null;
            }
            catch (RuntimeException runtimeException) {
                throw q.a(runtimeException);
            }
            livingAttackEvent2.setCanceled(bl2);
        }
    }

    @SubscribeEvent
    public void a(LivingAttackEvent livingAttackEvent) {
        try {
            if (livingAttackEvent.getSource() == DamageSource.field_76380_i) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw q.a(runtimeException);
        }
        try {
            if (!(livingAttackEvent.getEntity() instanceof EntityPlayer)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw q.a(runtimeException);
        }
        EntityPlayer entityPlayer = (EntityPlayer)livingAttackEvent.getEntity();
        bi bi2 = bi.b(entityPlayer.getPersistentID());
        try {
            if (bi2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw q.a(runtimeException);
        }
        try {
            if (bi2.func_70032_d((Entity)entityPlayer) < 1.0f) {
                livingAttackEvent.setCanceled(true);
            }
        }
        catch (RuntimeException runtimeException) {
            throw q.a(runtimeException);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

