/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraftforge.client.event.RenderHandEvent
 *  net.minecraftforge.client.event.RenderPlayerEvent$Pre
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.ct;
import java.util.ConcurrentModificationException;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class a0 {
    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void b(RenderWorldLastEvent renderWorldLastEvent) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            if (minecraft.field_71474_y.field_74320_O != 0) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw a0.a(concurrentModificationException);
        }
        UUID uUID = minecraft.field_71439_g.getPersistentID();
        ct ct2 = null;
        try {
            for (bi object2 : bi.J()) {
                try {
                    if (object2 == null) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                try {
                    if (!object2.field_70170_p.field_72995_K) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                try {
                    if (!(object2 instanceof ct)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                ct f2 = (ct)object2;
                if (!uUID.equals(f2.a())) continue;
                ct2 = f2;
                break;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        try {
            if (ct2 == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw a0.a(concurrentModificationException);
        }
        Render render = minecraft.func_175598_ae().func_78713_a(ct2);
        try {
            if (render == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw a0.a(concurrentModificationException);
        }
        try {
            if (!(render instanceof bg_0)) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw a0.a(concurrentModificationException);
        }
        bg_0 bg_02 = (bg_0)render;
        float f2 = minecraft.field_71439_g.field_70177_z;
        bg_02.I = (float)((double)minecraft.field_71439_g.field_71158_b.field_78902_a * bg_0.D.field_72450_a);
        bg_02.I += -(f2 - bg_02.O) * 3.0f;
        bg_02.I = b1.a(bg_02.N, bg_02.I, 0.1f);
        float f3 = -minecraft.field_71439_g.field_70125_A;
        bg_02.S = (float)((double)minecraft.field_71439_g.field_71158_b.field_192832_b * bg_0.D.field_72449_c + (double)((float)minecraft.field_71439_g.field_70181_x) * bg_0.D.field_72448_b);
        bg_02.S += -(f3 - bg_02.E) * 3.0f;
        bg_02.S = b1.a(bg_02.F, bg_02.S, 0.1f);
        bg_02.b(ct2, renderWorldLastEvent.getPartialTicks());
        bg_02.O = f2;
        bg_02.N = bg_02.I;
        bg_02.E = f3;
        bg_02.F = bg_02.S;
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GlStateManager.func_179141_d();
    }

    /*
     * Loose catch block
     */
    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(RenderWorldLastEvent renderWorldLastEvent) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            if (minecraft.field_71439_g == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw a0.a(concurrentModificationException);
        }
        UUID uUID = minecraft.field_71439_g.getPersistentID();
        try {
            for (bi bi2 : bi.J()) {
                float f2;
                double d2;
                double d3;
                double d4;
                ct ct2;
                RenderManager renderManager;
                block17: {
                    block16: {
                        try {
                            if (!bi2.field_70170_p.field_72995_K) {
                                continue;
                            }
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw a0.a(concurrentModificationException);
                        }
                        try {
                            if (!(bi2 instanceof ct)) {
                                continue;
                            }
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw a0.a(concurrentModificationException);
                        }
                        ct ct3 = (ct)bi2;
                        if (bi2.D() != bj_0.START_THROWING) continue;
                        try {
                            block18: {
                                ct3.aB = true;
                                renderManager = minecraft.func_175598_ae();
                                ct2 = ct3;
                                d4 = 0.0;
                                d3 = 0.0;
                                d2 = 0.0;
                                if (!uUID.equals(ct3.a())) break block16;
                                break block18;
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw a0.a(concurrentModificationException);
                                }
                            }
                            f2 = -420.69f;
                            break block17;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw a0.a(concurrentModificationException);
                        }
                    }
                    f2 = 0.0f;
                }
                renderManager.func_188391_a((Entity)ct2, d4, d3, d2, f2, minecraft.func_184121_ak(), false);
                ct3.aB = false;
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GlStateManager.func_179141_d();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(RenderHandEvent renderHandEvent) {
        Minecraft minecraft = Minecraft.func_71410_x();
        UUID uUID = minecraft.field_71439_g.getPersistentID();
        try {
            for (bi bi2 : bi.J()) {
                try {
                    if (!(bi2 instanceof ct)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                ct ct2 = (ct)bi2;
                try {
                    if (bi2.D() != bj_0.PICK_UP) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                try {
                    if (!uUID.equals(ct2.a())) continue;
                    renderHandEvent.setCanceled(true);
                    return;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                    return;
                }
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(RenderPlayerEvent.Pre pre) {
        UUID uUID = pre.getEntityPlayer().getPersistentID();
        try {
            for (bi bi2 : bi.J()) {
                try {
                    if (!(bi2 instanceof ct)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                ct ct2 = (ct)bi2;
                try {
                    if (bi2.D() != bj_0.PICK_UP) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                }
                try {
                    if (!uUID.equals(ct2.a())) continue;
                    pre.setCanceled(true);
                    return;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw a0.a(concurrentModificationException);
                    return;
                }
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }
}

