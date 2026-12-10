/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.client.registry.RenderingRegistry
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.B;
import com.schnurritv.sexmod.D;
import com.schnurritv.sexmod.E;
import com.schnurritv.sexmod.G;
import com.schnurritv.sexmod.H;
import com.schnurritv.sexmod.J;
import com.schnurritv.sexmod.a8;
import com.schnurritv.sexmod.aV;
import com.schnurritv.sexmod.ad_0;
import com.schnurritv.sexmod.ag_0;
import com.schnurritv.sexmod.bH;
import com.schnurritv.sexmod.bJ;
import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bX;
import com.schnurritv.sexmod.bb;
import com.schnurritv.sexmod.bd_0;
import com.schnurritv.sexmod.be_0;
import com.schnurritv.sexmod.bf;
import com.schnurritv.sexmod.bf_0;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bh_0;
import com.schnurritv.sexmod.bi_0;
import com.schnurritv.sexmod.bl_0;
import com.schnurritv.sexmod.bm;
import com.schnurritv.sexmod.bo_0;
import com.schnurritv.sexmod.bp_0;
import com.schnurritv.sexmod.bq_0;
import com.schnurritv.sexmod.br;
import com.schnurritv.sexmod.bu_0;
import com.schnurritv.sexmod.bw_0;
import com.schnurritv.sexmod.bx_0;
import com.schnurritv.sexmod.by_0;
import com.schnurritv.sexmod.c2;
import com.schnurritv.sexmod.c4;
import com.schnurritv.sexmod.c7;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cQ;
import com.schnurritv.sexmod.cR;
import com.schnurritv.sexmod.cU;
import com.schnurritv.sexmod.cZ;
import com.schnurritv.sexmod.c_0;
import com.schnurritv.sexmod.ca;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.ck_0;
import com.schnurritv.sexmod.cn;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.ct_0;
import com.schnurritv.sexmod.cw;
import com.schnurritv.sexmod.f_0;
import com.schnurritv.sexmod.i_0;
import com.schnurritv.sexmod.n_0;
import com.schnurritv.sexmod.v_0;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bC
 */
public class bc_0 {
    public static void a() {
        RenderingRegistry.registerEntityRenderingHandler(ca_0.class, renderManager -> new bf(renderManager, (AnimatedGeoModel)new H(), -0.4));
        RenderingRegistry.registerEntityRenderingHandler(ck_0.class, renderManager -> new bw_0(renderManager, new G(), -0.15));
        RenderingRegistry.registerEntityRenderingHandler(ca.class, renderManager -> new bw_0(renderManager, new E(), 0.05));
        RenderingRegistry.registerEntityRenderingHandler(cZ.class, renderManager -> new bw_0(renderManager, new J(), -0.2));
        RenderingRegistry.registerEntityRenderingHandler(bH.class, renderManager -> new bh_0(renderManager, (AnimatedGeoModel)new D(), -0.4));
        RenderingRegistry.registerEntityRenderingHandler(bO.class, renderManager -> new be_0(renderManager, (AnimatedGeoModel)new B(), -0.4));
        RenderingRegistry.registerEntityRenderingHandler(c4.class, renderManager -> new bw_0(renderManager, new c_0(), -0.4));
        RenderingRegistry.registerEntityRenderingHandler(aV.class, bl_0::new);
        RenderingRegistry.registerEntityRenderingHandler(c9.class, renderManager -> new by_0(renderManager, (AnimatedGeoModel)new i_0(), -0.4));
        RenderingRegistry.registerEntityRenderingHandler(ct.class, renderManager -> new bg_0(renderManager, (AnimatedGeoModel)new f_0(), -0.6));
        RenderingRegistry.registerEntityRenderingHandler(c7.class, renderManager -> new bf_0(renderManager, new ad_0()));
        RenderingRegistry.registerEntityRenderingHandler(cR.class, renderManager -> new bJ(renderManager, (AnimatedGeoModel)new D()));
        RenderingRegistry.registerEntityRenderingHandler(cQ.class, renderManager -> new bi_0(renderManager, (AnimatedGeoModel)new G()));
        RenderingRegistry.registerEntityRenderingHandler(cw.class, renderManager -> new bX(renderManager, (AnimatedGeoModel)new E()));
        RenderingRegistry.registerEntityRenderingHandler(ct_0.class, renderManager -> new bx_0(renderManager, (AnimatedGeoModel)new J()));
        RenderingRegistry.registerEntityRenderingHandler(br.class, renderManager -> new bq_0(renderManager, (AnimatedGeoModel)new B()));
        RenderingRegistry.registerEntityRenderingHandler(bm.class, renderManager -> new bo_0(renderManager, (AnimatedGeoModel)new c_0()));
        RenderingRegistry.registerEntityRenderingHandler(c2.class, renderManager -> new bp_0(renderManager, (AnimatedGeoModel)new i_0()));
        RenderingRegistry.registerEntityRenderingHandler(cn.class, renderManager -> new bu_0(renderManager, (AnimatedGeoModel)new H()));
        RenderingRegistry.registerEntityRenderingHandler(cU.class, renderManager -> new bb(renderManager, (AnimatedGeoModel)new f_0()));
        RenderingRegistry.registerEntityRenderingHandler(n_0.class, v_0::new);
        RenderingRegistry.registerEntityRenderingHandler(a8.class, renderManager -> new bd_0(renderManager, new ag_0()));
    }
}

