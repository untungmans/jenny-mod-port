/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.schnurritv.sexmod.ah$a
 *  com.schnurritv.sexmod.bK$a
 *  com.schnurritv.sexmod.cA$a
 *  com.schnurritv.sexmod.m
 *  net.minecraftforge.common.MinecraftForge
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.K;
import com.schnurritv.sexmod.a0;
import com.schnurritv.sexmod.a4;
import com.schnurritv.sexmod.aE;
import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.aZ;
import com.schnurritv.sexmod.ac_0;
import com.schnurritv.sexmod.ag;
import com.schnurritv.sexmod.ah;
import com.schnurritv.sexmod.aj_0;
import com.schnurritv.sexmod.al;
import com.schnurritv.sexmod.ap;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.b3;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bK;
import com.schnurritv.sexmod.bV;
import com.schnurritv.sexmod.ba_0;
import com.schnurritv.sexmod.bb_0;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bn;
import com.schnurritv.sexmod.bq_0;
import com.schnurritv.sexmod.c0;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cA;
import com.schnurritv.sexmod.cE;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.d_0;
import com.schnurritv.sexmod.e_0;
import com.schnurritv.sexmod.g_0;
import com.schnurritv.sexmod.m;
import com.schnurritv.sexmod.m_0;
import com.schnurritv.sexmod.q;
import com.schnurritv.sexmod.s_0;
import com.schnurritv.sexmod.u_0;
import com.schnurritv.sexmod.w;
import com.schnurritv.sexmod.x_0;
import com.schnurritv.sexmod.z_0;
import java.io.File;
import java.io.IOException;
import net.minecraftforge.common.MinecraftForge;

public class cl {
    public static void a(boolean bl2) throws IOException {
        block4: {
            block6: {
                block5: {
                    try {
                        try {
                            MinecraftForge.EVENT_BUS.register((Object)new q());
                            MinecraftForge.EVENT_BUS.register((Object)new aE());
                            MinecraftForge.EVENT_BUS.register((Object)new u_0());
                            MinecraftForge.EVENT_BUS.register((Object)new c0());
                            MinecraftForge.EVENT_BUS.register((Object)new bV());
                            MinecraftForge.EVENT_BUS.register((Object)new ah.a());
                            MinecraftForge.EVENT_BUS.register((Object)new w.a());
                            MinecraftForge.EVENT_BUS.register((Object)K.i);
                            MinecraftForge.EVENT_BUS.register((Object)m.b);
                            MinecraftForge.EVENT_BUS.register((Object)ag.a);
                            MinecraftForge.EVENT_BUS.register((Object)new bb_0());
                            MinecraftForge.EVENT_BUS.register((Object)new e_0());
                            MinecraftForge.EVENT_BUS.register((Object)new z_0());
                            MinecraftForge.EVENT_BUS.register((Object)new c9.b());
                            MinecraftForge.EVENT_BUS.register((Object)new ap());
                            MinecraftForge.EVENT_BUS.register((Object)s_0.a);
                            MinecraftForge.EVENT_BUS.register((Object)new cA.a());
                            MinecraftForge.EVENT_BUS.register((Object)new m_0.a());
                            MinecraftForge.EVENT_BUS.register((Object)new bK.a("tribes"));
                            MinecraftForge.EVENT_BUS.register((Object)new g_0());
                            MinecraftForge.EVENT_BUS.register((Object)new a0());
                            MinecraftForge.EVENT_BUS.register((Object)new ct.a());
                            MinecraftForge.EVENT_BUS.register((Object)new K.a());
                            MinecraftForge.EVENT_BUS.register((Object)new b1.a());
                            if (!bl2) break block4;
                            if (!cl.a()) break block5;
                        }
                        catch (IOException iOException) {
                            throw cl.a(iOException);
                        }
                        MinecraftForge.EVENT_BUS.register((Object)new cE());
                        break block6;
                    }
                    catch (IOException iOException) {
                        throw cl.a(iOException);
                    }
                }
                x_0.c = false;
            }
            MinecraftForge.EVENT_BUS.register((Object)new aT());
            MinecraftForge.EVENT_BUS.register((Object)new ba_0());
            MinecraftForge.EVENT_BUS.register((Object)new bE());
            MinecraftForge.EVENT_BUS.register((Object)new bn());
            MinecraftForge.EVENT_BUS.register((Object)new aZ());
            MinecraftForge.EVENT_BUS.register((Object)new aj_0());
            MinecraftForge.EVENT_BUS.register((Object)new d_0());
            MinecraftForge.EVENT_BUS.register((Object)new b3());
            MinecraftForge.EVENT_BUS.register((Object)new bq_0.b());
            MinecraftForge.EVENT_BUS.register((Object)new ac_0());
            MinecraftForge.EVENT_BUS.register((Object)new al());
            MinecraftForge.EVENT_BUS.register((Object)new a4.a());
            MinecraftForge.EVENT_BUS.register((Object)new bk.a());
        }
    }

    static boolean a() {
        boolean bl2;
        File file = new File("sexmod/dontAskAgain");
        try {
            file.getParentFile().mkdirs();
            bl2 = !file.exists();
        }
        catch (RuntimeException runtimeException) {
            throw cl.a(runtimeException);
        }
        return bl2;
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

