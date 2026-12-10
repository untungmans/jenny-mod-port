/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.schnurritv.sexmod.bq
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.Vec2f
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bm_0;
import com.schnurritv.sexmod.bq;
import com.schnurritv.sexmod.br;
import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec2f;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bq
 */
public class bq_0
extends bm_0 {
    static final float O = 8.0f;
    static final float F = 1.68f;
    static final float M = 5.0f;
    static Collection<bq_0> E = new ArrayList<bq_0>();
    double K = 0.0;
    double N = 0.0;
    double L = 0.0;
    double I = 0.0;
    float P = 0.0f;
    float Q = 0.0f;
    float G;
    float J;
    double H = 0.0;
    double R = 0.0;

    public bq_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
        E.add(this);
    }

    @Override
    protected void a() {
        GlStateManager.func_179109_b((float)0.0f, (float)-1.1f, (float)0.0f);
        GlStateManager.func_179152_a((float)0.7f, (float)0.7f, (float)0.7f);
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void a(boolean var1_1, ItemStack var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    protected void a(boolean bl2) {
        block3: {
            block2: {
                try {
                    super.a(bl2);
                    if (!bl2) break block2;
                    GlStateManager.func_179137_b((double)0.15, (double)0.0, (double)0.0);
                    break block3;
                }
                catch (RuntimeException runtimeException) {
                    throw bq_0.a(runtimeException);
                }
            }
            GlStateManager.func_179137_b((double)-0.05, (double)0.0, (double)0.0);
        }
    }

    @Override
    protected void a(boolean bl2, boolean bl3) {
        block9: {
            block8: {
                try {
                    try {
                        super.a(bl2, bl3);
                        if (!bl2 || bl3) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bq_0.a(runtimeException);
                    }
                    GlStateManager.func_179137_b((double)-0.025, (double)-0.1, (double)-0.1);
                    GlStateManager.func_179114_b((float)10.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw bq_0.a(runtimeException);
                }
            }
            try {
                try {
                    if (bl2 || bl3) break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw bq_0.a(runtimeException);
                }
                GlStateManager.func_179137_b((double)-0.05, (double)-0.125, (double)0.125);
                GlStateManager.func_179114_b((float)50.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bq_0.a(runtimeException);
            }
        }
    }

    @Override
    protected void a(String string, GeoBone geoBone) {
        try {
            if (((Boolean)this.A.func_184212_Q().func_187225_a(bi.z)).booleanValue()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if ("tail".equals(string)) {
                this.a(geoBone, 0.0f, 0.0f, 1.0f);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if ("body".equals(string)) {
                this.a(geoBone);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if (this.A.D() == bj_0.BOW) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if ("armL".equals(string)) {
                this.a(geoBone, 0.0f, -0.34906584f, 0.15f);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if (this.A.D() == bj_0.ATTACK) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            if ("armR".equals(string)) {
                this.a(geoBone, 0.0f, 0.34906584f, 0.15f);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
    }

    void a(GeoBone geoBone, float f2, float f3, float f4) {
        double d2 = this.K - this.L;
        double d3 = this.N - this.I;
        double d4 = Math.PI / 180 * (double)this.A.field_70177_z;
        Vec2f vec2f = new Vec2f((float)(d2 * Math.cos(d4) + d3 * Math.sin(d4)), (float)(-d2 * Math.sin(d4) + d3 * Math.cos(d4)));
        this.G = vec2f.field_189983_j * -8.0f;
        this.J = vec2f.field_189982_i * 8.0f;
        this.G = b1.b(this.G, -1.68f, 1.68f);
        this.J = b1.b(this.J, -1.68f, 1.68f);
        this.G = b1.a(this.P, this.G, this.B);
        this.J = b1.a(this.Q, this.J, this.B);
        geoBone.setRotationX(f2 + this.G * f4);
        geoBone.setRotationZ(f3 + this.J * f4);
    }

    void a(GeoBone geoBone) {
        double d2 = this.K - this.L;
        double d3 = this.N - this.I;
        try {
            this.R = (Math.abs(d2) + Math.abs(d3)) * 5.0;
            this.R = b1.b((float)this.R, 0.0f, 1.0f);
            geoBone.setPositionY((float)b1.c(5.0, 0.0, b1.a(this.H, this.R, (double)this.B)));
            if (this.A instanceof br) {
                ((br)this.A).ao = (float)b1.c((double)0.3f, 0.0, b1.a(this.H, this.R, (double)this.B));
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
    }

    void b() {
        try {
            if (this.A == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        try {
            this.P = this.G;
            this.Q = this.J;
            this.H = this.R;
            if (this.A.q() == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = this.g.field_70170_p.func_152378_a(this.A.q());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bq_0.a(runtimeException);
        }
        this.L = this.K;
        this.I = this.N;
        this.K = entityPlayer.field_70165_t;
        this.N = entityPlayer.field_70161_v;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    @Mod.EventBusSubscriber
    public static class b {
        @SubscribeEvent
        public void a(TickEvent.ClientTickEvent clientTickEvent) {
            for (bq bq2 : bq.E) {
                bq2.b();
            }
        }
    }
}

