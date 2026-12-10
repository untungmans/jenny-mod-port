/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIWatchClosest2
 */
package com.schnurritv.sexmod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest2;

public class a_
extends EntityAIWatchClosest2 {
    public boolean a = true;

    public a_(EntityLiving entityLiving, Class<? extends Entity> clazz, float f2, float f3) {
        super(entityLiving, clazz, f2, f3);
    }

    public void func_75246_d() {
        try {
            if (this.a) {
                super.func_75246_d();
            }
        }
        catch (RuntimeException runtimeException) {
            throw a_.a(runtimeException);
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

