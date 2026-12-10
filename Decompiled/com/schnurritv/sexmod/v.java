/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.f;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public abstract class v
extends EntityAIBase {
    public bi e;
    public EntityPlayer h;
    public PathNavigate b;
    public EntityDataManager a;
    public a f = com.schnurritv.sexmod.v$a.IDLE;
    public static final double g = 0.5;
    public static final double c = 0.7;
    public static final int d = 60;

    public v(bi bi2) {
        this.e = bi2;
        this.b = bi2.func_70661_as();
        this.a = bi2.func_184212_Q();
    }

    protected void c() {
        BlockPos blockPos;
        int n = 0;
        do {
            blockPos = this.h.func_180425_c().func_177982_a(com.schnurritv.sexmod.f.a.nextInt(10), 0, com.schnurritv.sexmod.f.a.nextInt(10));
        } while (++n < 20 && !this.e.func_184595_k(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()));
        try {
            if (n >= 20) {
                this.e.func_70107_b(this.h.field_70165_t, this.h.field_70163_u, this.h.field_70161_v);
            }
        }
        catch (RuntimeException runtimeException) {
            throw v.b(runtimeException);
        }
        this.e.field_70159_w = 0.0;
        this.e.field_70181_x = 0.0;
        this.e.field_70179_y = 0.0;
    }

    protected double a() {
        bi.a a10;
        double d2;
        float f2 = this.e.func_70032_d((Entity)this.h);
        if (this.h.func_70051_ag()) {
            d2 = 0.7;
            a10 = bi.a.RUN;
        } else {
            d2 = 0.5;
            a10 = bi.a.WALK;
        }
        double d3 = Math.floor(f2 / 5.0f) * 0.2;
        d2 += d3;
        if (this.e.func_70090_H()) {
            d2 *= 60.0;
            a10 = bi.a.WALK;
        }
        this.b.func_75489_a(d2);
        this.e.a(a10);
        return d2;
    }

    public void func_75251_c() {
        this.b.func_75499_g();
        this.f = com.schnurritv.sexmod.v$a.IDLE;
        this.e.b(bj_0.NULL);
        this.a.func_187227_b(bi.h, (Object)"");
        this.b = null;
        this.a = null;
        this.h = null;
    }

    public boolean func_75250_a() {
        boolean bl2;
        try {
            bl2 = !((String)this.e.func_184212_Q().func_187225_a(bi.h)).equals("");
        }
        catch (RuntimeException runtimeException) {
            throw v.b(runtimeException);
        }
        return bl2;
    }

    public boolean func_75253_b() {
        boolean bl2;
        block5: {
            block4: {
                String string = (String)this.a.func_187225_a(bi.h);
                try {
                    try {
                        if (string.equals("") || this.e.field_70170_p.func_152378_a(UUID.fromString(string)) == null) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw v.b(runtimeException);
                    }
                    bl2 = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw v.b(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public void func_75249_e() {
        this.b = this.e.func_70661_as();
        this.a = this.e.func_184212_Q();
        this.h = this.e.field_70170_p.func_152378_a(UUID.fromString((String)this.a.func_187225_a(bi.h)));
    }

    public void func_75246_d() {
        block4: {
            boolean bl2;
            block6: {
                block5: {
                    try {
                        try {
                            this.f = this.b();
                            if (this.e.u == null) break block4;
                            a_ a_2 = this.e.u;
                            if (this.f != com.schnurritv.sexmod.v$a.IDLE) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw v.b(runtimeException);
                        }
                        bl2 = true;
                        break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw v.b(runtimeException);
                    }
                }
                bl2 = false;
            }
            a_2.a = bl2;
        }
        this.a(this.f);
    }

    protected abstract a b();

    protected abstract void a(a var1);

    @SubscribeEvent
    public void a(LivingDeathEvent livingDeathEvent) {
        if (livingDeathEvent.getEntityLiving() instanceof bi) {
            bi bi2 = (bi)livingDeathEvent.getEntityLiving();
            try {
                if (!((String)bi2.func_184212_Q().func_187225_a(bi.h)).equals("")) {
                    livingDeathEvent.setCanceled(true);
                }
            }
            catch (RuntimeException runtimeException) {
                throw v.b(runtimeException);
            }
        }
    }

    private static RuntimeException b(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static enum a {
        ATTACK,
        FOLLOW,
        IDLE,
        RIDE,
        DOWNED;

    }
}

