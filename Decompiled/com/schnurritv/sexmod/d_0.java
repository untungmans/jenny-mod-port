/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Vector2f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBow
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.client.event.EntityViewRenderEvent$CameraSetup
 *  net.minecraftforge.client.event.RenderPlayerEvent$Pre
 *  net.minecraftforge.client.event.RenderWorldLastEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$RenderTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bm_0;
import javax.vecmath.Vector2f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/*
 * Renamed from com.schnurritv.sexmod.d
 */
@Mod.EventBusSubscriber
public class d_0 {
    public static final float a = 1.2345679f;
    Vec3d e = null;
    Vec3d d = null;
    bg c = null;
    boolean b = false;

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(RenderPlayerEvent.Pre pre) {
        try {
            if (pre.getPartialRenderTick() == 1.2345679f) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        bg.h();
        bg bg2 = bg.e(pre.getEntityPlayer().getPersistentID());
        try {
            if (bg2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        pre.setCanceled(true);
        d_0.a(bg2, pre.getEntityPlayer(), pre.getX(), pre.getY(), pre.getZ(), pre.getPartialRenderTick());
    }

    @SideOnly(value=Side.CLIENT)
    public static void a(bg bg2, EntityPlayer entityPlayer, double d2, double d3, double d4, float f2) {
        float f3;
        RenderManager renderManager;
        block24: {
            float f4;
            block29: {
                block28: {
                    block27: {
                        block26: {
                            boolean bl2;
                            Minecraft minecraft = Minecraft.func_71410_x();
                            try {
                                if (entityPlayer.func_98034_c((EntityPlayer)minecraft.field_71439_g)) {
                                    return;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw d_0.a(runtimeException);
                            }
                            renderManager = minecraft.func_175598_ae();
                            try {
                                bg2.field_70177_z = entityPlayer.field_70177_z;
                                bg2.field_70758_at = entityPlayer.field_70758_at;
                                bg2.field_70759_as = entityPlayer.field_70759_as;
                                bg2.field_70127_C = entityPlayer.field_70127_C;
                                bg2.field_70125_A = entityPlayer.field_70125_A;
                                bg2.field_70126_B = entityPlayer.field_70126_B;
                                bg2.field_70169_q = entityPlayer.field_70169_q;
                                bg2.field_70167_r = entityPlayer.field_70167_r;
                                bg2.field_70166_s = entityPlayer.field_70166_s;
                                bg2.field_70761_aq = entityPlayer.field_70761_aq;
                                bg2.field_70760_ar = entityPlayer.field_70760_ar;
                                bg2.ab = entityPlayer.func_70093_af();
                                bg2.Z = entityPlayer.func_70051_ag();
                                bg2.V = entityPlayer.func_184218_aH();
                                bg2.ac = entityPlayer.field_70122_E;
                                bg bg3 = bg2;
                                bl2 = entityPlayer.func_184605_cv() != 0;
                            }
                            catch (RuntimeException runtimeException) {
                                throw d_0.a(runtimeException);
                            }
                            bg3.ah = bl2;
                            double d5 = entityPlayer.field_70142_S - entityPlayer.field_70165_t;
                            double d6 = entityPlayer.field_70161_v - entityPlayer.field_70136_U;
                            double d7 = Math.PI / 180 * (double)entityPlayer.field_70177_z;
                            bg2.U = new Vector2f((float)(d5 * Math.cos(d7) + d6 * Math.sin(d7)), (float)(d5 * Math.sin(d7) + d6 * Math.cos(d7)));
                            f3 = 0.0f;
                            try {
                                try {
                                    block25: {
                                        try {
                                            try {
                                                if (((Boolean)bg2.func_184212_Q().func_187225_a(bi.z)).booleanValue()) break block24;
                                                if (entityPlayer.func_184614_ca().func_77973_b() instanceof ItemBow) break block25;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw d_0.a(runtimeException);
                                            }
                                            if (!(entityPlayer.func_184592_cb().func_77973_b() instanceof ItemBow)) break block26;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw d_0.a(runtimeException);
                                        }
                                    }
                                    if (!bg2.ah) break block26;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw d_0.a(runtimeException);
                                }
                                bg2.b(bj_0.BOW);
                            }
                            catch (RuntimeException runtimeException) {
                                throw d_0.a(runtimeException);
                            }
                        }
                        try {
                            try {
                                if (bg2.D() != bj_0.BOW || bg2.ah) break block27;
                            }
                            catch (RuntimeException runtimeException) {
                                throw d_0.a(runtimeException);
                            }
                            bg2.b(bj_0.NULL);
                        }
                        catch (RuntimeException runtimeException) {
                            throw d_0.a(runtimeException);
                        }
                    }
                    try {
                        if (bg2.D() == bj_0.BOW) {
                            bg2.field_70177_z = bg2.field_70759_as;
                            bg2.field_70761_aq = bg2.field_70759_as;
                            bg2.field_70760_ar = bg2.field_70758_at;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw d_0.a(runtimeException);
                    }
                    try {
                        try {
                            if (!bg2.V) break block24;
                            if (!(entityPlayer.func_184187_bx() instanceof EntityBoat)) break block28;
                        }
                        catch (RuntimeException runtimeException) {
                            throw d_0.a(runtimeException);
                        }
                        f4 = 0.4f;
                        break block29;
                    }
                    catch (RuntimeException runtimeException) {
                        throw d_0.a(runtimeException);
                    }
                }
                f4 = 0.2f;
            }
            f3 = f4;
        }
        bm_0.x = true;
        renderManager.func_188391_a((Entity)bg2, d2, d3 + (double)f3, d4, 90.0f, f2, false);
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(TickEvent.RenderTickEvent renderTickEvent) {
        Minecraft minecraft;
        block29: {
            block30: {
                minecraft = Minecraft.func_71410_x();
                try {
                    if (minecraft.field_71439_g == null) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw d_0.a(runtimeException);
                }
                try {
                    try {
                        if (renderTickEvent.phase != TickEvent.Phase.END) break block29;
                        if (this.e == null) break block30;
                    }
                    catch (RuntimeException runtimeException) {
                        throw d_0.a(runtimeException);
                    }
                    minecraft.field_71439_g.func_70107_b(this.e.field_72450_a, this.e.field_72448_b, this.e.field_72449_c);
                    minecraft.field_71439_g.field_70142_S = this.d.field_72450_a;
                    minecraft.field_71439_g.field_70137_T = this.d.field_72448_b;
                    minecraft.field_71439_g.field_70136_U = this.d.field_72449_c;
                    this.e = null;
                    this.d = null;
                }
                catch (RuntimeException runtimeException) {
                    throw d_0.a(runtimeException);
                }
            }
            return;
        }
        try {
            if (minecraft.field_71474_y.field_74320_O != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        bg bg2 = bg.e(minecraft.field_71439_g.getPersistentID());
        try {
            if (bg2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (!bg2.j()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        this.e = minecraft.field_71439_g.func_174791_d();
        this.d = new Vec3d(minecraft.field_71439_g.field_70142_S, minecraft.field_71439_g.field_70137_T, minecraft.field_71439_g.field_70136_U);
        Vec3d vec3d = bg2.d("girlCam");
        vec3d = vec3d.func_178787_e(b1.a(this.d, this.e, (double)renderTickEvent.renderTickTime));
        minecraft.field_71439_g.field_70165_t = vec3d.field_72450_a;
        minecraft.field_71439_g.field_70163_u = vec3d.field_72448_b - (double)minecraft.field_71439_g.func_70047_e();
        minecraft.field_71439_g.field_70161_v = vec3d.field_72449_c;
        minecraft.field_71439_g.field_70142_S = vec3d.field_72450_a;
        minecraft.field_71439_g.field_70137_T = vec3d.field_72448_b - (double)minecraft.field_71439_g.func_70047_e();
        minecraft.field_71439_g.field_70136_U = vec3d.field_72449_c;
        bj_0 bj_02 = bg2.D();
        float f2 = bg2.d().floatValue();
        if (bj_02.flipGirlYaw) {
            f2 += 180.0f;
        }
        try {
            if (minecraft.field_71439_g.field_70125_A > bj_02.maxGirlPitch) {
                minecraft.field_71439_g.field_70125_A = bj_02.maxGirlPitch;
                minecraft.field_71439_g.field_70127_C = bj_02.maxGirlPitch;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (minecraft.field_71439_g.field_70125_A < bj_02.minGirlPitch) {
                minecraft.field_71439_g.field_70125_A = bj_02.minGirlPitch;
                minecraft.field_71439_g.field_70127_C = bj_02.minGirlPitch;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (minecraft.field_71439_g.field_70177_z > f2 + 90.0f) {
                minecraft.field_71439_g.field_70177_z = f2 + 90.0f;
                minecraft.field_71439_g.field_70126_B = f2 + 90.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (minecraft.field_71439_g.field_70177_z < f2 - 90.0f) {
                minecraft.field_71439_g.field_70177_z = f2 - 90.0f;
                minecraft.field_71439_g.field_70126_B = f2 - 90.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(EntityViewRenderEvent.CameraSetup cameraSetup) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            if (minecraft.field_71439_g == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        bg bg2 = bg.e(minecraft.field_71439_g.getPersistentID());
        try {
            if (bg2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (!bg2.n()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (!bg2.j()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        cameraSetup.setRoll(180.0f);
        cameraSetup.setPitch(-cameraSetup.getPitch());
        cameraSetup.setYaw(-cameraSetup.getYaw());
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(RenderWorldLastEvent renderWorldLastEvent) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
            if (this.e == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        try {
            if (minecraft.field_71474_y.field_74320_O != 0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        bg bg2 = bg.e(minecraft.field_71439_g.getPersistentID());
        try {
            if (bg2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        Vec3d vec3d = minecraft.field_71439_g.func_174791_d();
        Vec3d vec3d2 = b1.a(this.d, this.e, (double)renderWorldLastEvent.getPartialTicks());
        Vec3d vec3d3 = vec3d2.func_178788_d(vec3d);
        d_0.a(bg2, (EntityPlayer)minecraft.field_71439_g, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, renderWorldLastEvent.getPartialTicks());
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GlStateManager.func_179141_d();
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void b(TickEvent.RenderTickEvent renderTickEvent) {
        bg bg2;
        Minecraft minecraft;
        block19: {
            block20: {
                block17: {
                    block18: {
                        minecraft = Minecraft.func_71410_x();
                        try {
                            if (minecraft.field_71439_g == null) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw d_0.a(runtimeException);
                        }
                        try {
                            if (renderTickEvent.phase == TickEvent.Phase.END) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw d_0.a(runtimeException);
                        }
                        bg2 = bg.e(minecraft.field_71439_g.getPersistentID());
                        try {
                            try {
                                if (bg2 != null) break block17;
                                if (!this.b) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw d_0.a(runtimeException);
                            }
                            this.b = false;
                            minecraft.field_71439_g.eyeHeight = minecraft.field_71439_g.getDefaultEyeHeight();
                        }
                        catch (RuntimeException runtimeException) {
                            throw d_0.a(runtimeException);
                        }
                    }
                    return;
                }
                try {
                    try {
                        if (!bg2.j()) break block19;
                        if (!this.b) break block20;
                    }
                    catch (RuntimeException runtimeException) {
                        throw d_0.a(runtimeException);
                    }
                    this.b = false;
                    minecraft.field_71439_g.eyeHeight = minecraft.field_71439_g.getDefaultEyeHeight();
                }
                catch (RuntimeException runtimeException) {
                    throw d_0.a(runtimeException);
                }
            }
            return;
        }
        try {
            if (this.c != bg2) {
                d_0.a(bg2, (EntityPlayer)minecraft.field_71439_g, 0.0, 500.0, 0.0, renderTickEvent.renderTickTime);
                this.c = bg2;
            }
        }
        catch (RuntimeException runtimeException) {
            throw d_0.a(runtimeException);
        }
        minecraft.field_71439_g.eyeHeight = bg2.H();
        this.b = true;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

