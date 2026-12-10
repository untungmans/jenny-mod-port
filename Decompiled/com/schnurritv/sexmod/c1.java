/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.world.World
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.living.BabyEntitySpawnEvent
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package com.schnurritv.sexmod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.BabyEntitySpawnEvent;
import net.minecraftforge.fml.common.eventhandler.Event;

public class c1
extends EntityAIBase {
    private final EntityVillager b;
    private EntityVillager d;
    private final World a;
    private int c;

    public c1(EntityVillager entityVillager) {
        this.b = entityVillager;
        this.a = entityVillager.field_70170_p;
        this.func_75248_a(3);
    }

    public boolean func_75250_a() {
        try {
            if (this.c != 0) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw c1.a(runtimeException);
        }
        Entity entity = this.a.func_72857_a(EntityVillager.class, this.b.func_174813_aQ().func_72314_b(8.0, 3.0, 8.0), (Entity)this.b);
        try {
            if (entity == null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw c1.a(runtimeException);
        }
        this.d = (EntityVillager)entity;
        return true;
    }

    public void func_75249_e() {
        this.c = 300;
        this.b.func_70947_e(true);
    }

    public void func_75251_c() {
    }

    public boolean func_75253_b() {
        return true;
    }

    public void func_75246_d() {
        try {
            --this.c;
            this.b.func_70671_ap().func_75651_a((Entity)this.d, 10.0f, 30.0f);
            if (this.b.func_70068_e((Entity)this.d) > 2.25) {
                this.b.func_70661_as().func_75497_a((Entity)this.d, 0.25);
            }
        }
        catch (RuntimeException runtimeException) {
            throw c1.a(runtimeException);
        }
        try {
            if (this.c <= 0) {
                this.a();
                this.b.field_70714_bg.func_85156_a((EntityAIBase)this);
            }
        }
        catch (RuntimeException runtimeException) {
            throw c1.a(runtimeException);
        }
        try {
            if (this.b.func_70681_au().nextInt(35) == 0) {
                this.a.func_72960_a((Entity)this.b, (byte)12);
            }
        }
        catch (RuntimeException runtimeException) {
            throw c1.a(runtimeException);
        }
    }

    private void a() {
        BabyEntitySpawnEvent babyEntitySpawnEvent;
        EntityVillager entityVillager;
        block4: {
            entityVillager = this.b.func_90011_a((EntityAgeable)this.d);
            this.d.func_70873_a(6000);
            this.b.func_70873_a(6000);
            this.d.func_175549_o(false);
            this.b.func_175549_o(false);
            babyEntitySpawnEvent = new BabyEntitySpawnEvent((EntityLiving)this.b, (EntityLiving)this.d, (EntityAgeable)entityVillager);
            try {
                try {
                    if (!MinecraftForge.EVENT_BUS.post((Event)babyEntitySpawnEvent) && babyEntitySpawnEvent.getChild() != null) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw c1.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw c1.a(runtimeException);
            }
        }
        entityVillager = babyEntitySpawnEvent.getChild();
        entityVillager.func_70873_a(-24000);
        entityVillager.func_70012_b(this.b.field_70165_t, this.b.field_70163_u, this.b.field_70161_v, 0.0f, 0.0f);
        this.a.func_72838_d((Entity)entityVillager);
        this.a.func_72960_a((Entity)entityVillager, (byte)12);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

