/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.client.event.RenderHandEvent
 *  net.minecraftforge.client.event.RenderPlayerEvent$Pre
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$RenderTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import java.util.ConcurrentModificationException;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class bn {
    Vec3d a = null;
    Vec3d b = null;

    /*
     * Loose catch block
     */
    @SubscribeEvent
    public void a(RenderPlayerEvent.Pre pre) {
        try {
            for (bi bi2 : bi.J()) {
                block10: {
                    if (bi2.field_70128_L || bi2.r() == null) continue;
                    try {
                        if (bi2.D() == bj_0.NULL) {
                            continue;
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                    EntityPlayer entityPlayer = pre.getEntityPlayer();
                    if (!bi2.D().hasPlayer) continue;
                    try {
                        block11: {
                            if (bi2.r().equals(entityPlayer.getPersistentID())) break block10;
                            break block11;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bn.a(concurrentModificationException);
                            }
                        }
                        if (!bi2.r().equals(entityPlayer.func_110124_au())) continue;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                }
                pre.setCanceled(true);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    /*
     * Loose catch block
     */
    @SubscribeEvent
    public void a(RenderHandEvent renderHandEvent) {
        EntityPlayerSP entityPlayerSP;
        block14: {
            Minecraft minecraft = Minecraft.func_71410_x();
            entityPlayerSP = minecraft.field_71439_g;
            bg bg2 = bg.c((EntityPlayer)entityPlayerSP);
            if (bg2 == null) break block14;
            try {
                block16: {
                    if (!bg2.j()) break block14;
                    break block16;
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                }
                renderHandEvent.setCanceled(true);
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bn.a(concurrentModificationException);
            }
        }
        try {
            for (bi bi2 : bi.J()) {
                block15: {
                    UUID uUID = bi2.r();
                    bj_0 bj_02 = bi2.D();
                    if (bi2.field_70128_L || uUID == null) continue;
                    try {
                        if (bj_02 == null) {
                            continue;
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                    if (!bj_02.hasPlayer) continue;
                    try {
                        block17: {
                            if (uUID.equals(entityPlayerSP.func_110124_au())) break block15;
                            break block17;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bn.a(concurrentModificationException);
                            }
                        }
                        if (!uUID.equals(entityPlayerSP.getPersistentID())) continue;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                }
                renderHandEvent.setCanceled(true);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent
    public void a(TickEvent.RenderTickEvent renderTickEvent) {
        Minecraft minecraft;
        block19: {
            block20: {
                minecraft = Minecraft.func_71410_x();
                try {
                    if (minecraft.field_71439_g == null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bn.a(concurrentModificationException);
                }
                try {
                    try {
                        if (renderTickEvent.phase != TickEvent.Phase.END) break block19;
                        if (this.a == null) break block20;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bn.a(concurrentModificationException);
                    }
                    minecraft.field_71439_g.func_70107_b(this.a.field_72450_a, this.a.field_72448_b, this.a.field_72449_c);
                    minecraft.field_71439_g.field_70142_S = this.b.field_72450_a;
                    minecraft.field_71439_g.field_70137_T = this.b.field_72448_b;
                    minecraft.field_71439_g.field_70136_U = this.b.field_72449_c;
                    this.a = null;
                    this.b = null;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bn.a(concurrentModificationException);
                }
            }
            return;
        }
        try {
            if (minecraft.field_71474_y.field_74320_O != 0) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bn.a(concurrentModificationException);
        }
        bi bi2 = bi.e(minecraft.field_71439_g.getPersistentID());
        try {
            if (bi2 == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bn.a(concurrentModificationException);
        }
        try {
            if (bi2.field_70128_L) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bn.a(concurrentModificationException);
        }
        try {
            if (!bi2.D().useBoyCam) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bn.a(concurrentModificationException);
        }
        this.a = minecraft.field_71439_g.func_174791_d();
        this.b = new Vec3d(minecraft.field_71439_g.field_70142_S, minecraft.field_71439_g.field_70137_T, minecraft.field_71439_g.field_70136_U);
        Vec3d vec3d = bi2.d("boyCam");
        vec3d = vec3d.func_178787_e(bi2.o());
        minecraft.field_71439_g.field_70165_t = vec3d.field_72450_a;
        minecraft.field_71439_g.field_70163_u = vec3d.field_72448_b - (double)minecraft.field_71439_g.func_70047_e();
        minecraft.field_71439_g.field_70161_v = vec3d.field_72449_c;
        minecraft.field_71439_g.field_70142_S = vec3d.field_72450_a;
        minecraft.field_71439_g.field_70137_T = vec3d.field_72448_b - (double)minecraft.field_71439_g.func_70047_e();
        minecraft.field_71439_g.field_70136_U = vec3d.field_72449_c;
    }

    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }
}

