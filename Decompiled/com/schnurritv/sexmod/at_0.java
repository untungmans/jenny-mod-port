/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.schnurritv.sexmod.O
 *  com.schnurritv.sexmod.O$a
 *  com.schnurritv.sexmod.af
 *  com.schnurritv.sexmod.af$a
 *  com.schnurritv.sexmod.ar
 *  com.schnurritv.sexmod.ar$a
 *  com.schnurritv.sexmod.l
 *  com.schnurritv.sexmod.l$a
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 *  net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  net.minecraftforge.fml.relauncher.Side
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.L;
import com.schnurritv.sexmod.N;
import com.schnurritv.sexmod.O;
import com.schnurritv.sexmod.R;
import com.schnurritv.sexmod.T;
import com.schnurritv.sexmod.a3;
import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.aF;
import com.schnurritv.sexmod.aH;
import com.schnurritv.sexmod.aM;
import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.ac;
import com.schnurritv.sexmod.af;
import com.schnurritv.sexmod.ar;
import com.schnurritv.sexmod.as;
import com.schnurritv.sexmod.aw;
import com.schnurritv.sexmod.b0;
import com.schnurritv.sexmod.b6;
import com.schnurritv.sexmod.b7;
import com.schnurritv.sexmod.b9;
import com.schnurritv.sexmod.bD;
import com.schnurritv.sexmod.bU;
import com.schnurritv.sexmod.bZ;
import com.schnurritv.sexmod.b_;
import com.schnurritv.sexmod.bl;
import com.schnurritv.sexmod.bw;
import com.schnurritv.sexmod.c;
import com.schnurritv.sexmod.c8;
import com.schnurritv.sexmod.cD;
import com.schnurritv.sexmod.cF;
import com.schnurritv.sexmod.cS;
import com.schnurritv.sexmod.cY;
import com.schnurritv.sexmod.ck;
import com.schnurritv.sexmod.i;
import com.schnurritv.sexmod.l;
import com.schnurritv.sexmod.o;
import com.schnurritv.sexmod.s;
import com.schnurritv.sexmod.u;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

/*
 * Renamed from com.schnurritv.sexmod.at
 */
public class at_0 {
    public static SimpleNetworkWrapper a;
    private static int b;

    private static int a() {
        return b++;
    }

    public static void b() {
        a = NetworkRegistry.INSTANCE.newSimpleChannel("sexmodchannel");
        a.registerMessage(aw.a.class, aw.class, at_0.a(), Side.CLIENT);
        a.registerMessage(aw.a.class, aw.class, at_0.a(), Side.SERVER);
        a.registerMessage(a5.a.class, a5.class, at_0.a(), Side.CLIENT);
        a.registerMessage(b0.a.class, b0.class, at_0.a(), Side.SERVER);
        a.registerMessage(T.a.class, T.class, at_0.a(), Side.SERVER);
        a.registerMessage(cD.a.class, cD.class, at_0.a(), Side.SERVER);
        a.registerMessage(bZ.a.class, bZ.class, at_0.a(), Side.SERVER);
        a.registerMessage(ac.a.class, ac.class, at_0.a(), Side.CLIENT);
        a.registerMessage(ac.a.class, ac.class, at_0.a(), Side.SERVER);
        a.registerMessage(R.a.class, R.class, at_0.a(), Side.SERVER);
        a.registerMessage(c.a.class, c.class, at_0.a(), Side.SERVER);
        a.registerMessage(cY.a.class, cY.class, at_0.a(), Side.SERVER);
        a.registerMessage(N.a.class, N.class, at_0.a(), Side.SERVER);
        a.registerMessage(b9.a.class, b9.class, at_0.a(), Side.SERVER);
        a.registerMessage(ar.a.class, ar.class, at_0.a(), Side.SERVER);
        a.registerMessage(aM.a.class, aM.class, at_0.a(), Side.SERVER);
        a.registerMessage(a3.a.class, a3.class, at_0.a(), Side.SERVER);
        a.registerMessage(u.a.class, u.class, at_0.a(), Side.SERVER);
        a.registerMessage(bl.a.class, bl.class, at_0.a(), Side.SERVER);
        a.registerMessage(b6.a.class, b6.class, at_0.a(), Side.SERVER);
        a.registerMessage(cF.a.class, cF.class, at_0.a(), Side.SERVER);
        a.registerMessage(cF.a.class, cF.class, at_0.a(), Side.CLIENT);
        a.registerMessage(bw.a.class, bw.class, at_0.a(), Side.SERVER);
        a.registerMessage(b_.a.class, b_.class, at_0.a(), Side.SERVER);
        a.registerMessage(o.a.class, o.class, at_0.a(), Side.SERVER);
        a.registerMessage(ck.a.class, ck.class, at_0.a(), Side.SERVER);
        a.registerMessage(aH.a.class, aH.class, at_0.a(), Side.SERVER);
        a.registerMessage(l.a.class, l.class, at_0.a(), Side.SERVER);
        a.registerMessage(b7.a.class, b7.class, at_0.a(), Side.SERVER);
        a.registerMessage(b7.a.class, b7.class, at_0.a(), Side.CLIENT);
        a.registerMessage(aF.a.class, aF.class, at_0.a(), Side.SERVER);
        a.registerMessage(O.a.class, O.class, at_0.a(), Side.SERVER);
        a.registerMessage(aR.a.class, aR.class, at_0.a(), Side.CLIENT);
        a.registerMessage(aR.a.class, aR.class, at_0.a(), Side.SERVER);
        a.registerMessage(L.a.class, L.class, at_0.a(), Side.SERVER);
        a.registerMessage(af.a.class, af.class, at_0.a(), Side.CLIENT);
        a.registerMessage(s.a.class, s.class, at_0.a(), Side.SERVER);
        a.registerMessage(bU.a.class, bU.class, at_0.a(), Side.SERVER);
        a.registerMessage(i.a.class, i.class, at_0.a(), Side.CLIENT);
        a.registerMessage(cS.a.class, cS.class, at_0.a(), Side.CLIENT);
        a.registerMessage(c8.a.class, c8.class, at_0.a(), Side.SERVER);
        a.registerMessage(as.a.class, as.class, at_0.a(), Side.SERVER);
        a.registerMessage(as.a.class, as.class, at_0.a(), Side.CLIENT);
        a.registerMessage(bD.b.class, bD.class, at_0.a(), Side.SERVER);
        a.registerMessage(bD.b.class, bD.class, at_0.a(), Side.CLIENT);
    }

    static {
        b = 0;
    }
}

