/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainerCreative
 *  net.minecraft.client.gui.inventory.GuiInventory
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemShield
 *  net.minecraft.item.ItemStack
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ao;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bw_0;
import com.schnurritv.sexmod.q_0;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemShield;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.core.util.Color;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

/*
 * Renamed from com.schnurritv.sexmod.bM
 */
public class bm_0
extends bw_0 {
    public static boolean x = false;
    ItemStack C = ItemStack.field_190927_a;
    ItemStack w = ItemStack.field_190927_a;
    boolean y = false;
    boolean D = false;
    protected bg A;
    protected float B;
    float z = 0.0f;

    public bm_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel, 0.0);
    }

    public void func_76979_b(Entity entity, double d2, double d3, double d4, float f2, float f3) {
    }

    public void a(bi bi2, double d2, double d3, double d4, float f2, float f3) {
        block12: {
            block11: {
                try {
                    if (!x) break block11;
                    x = false;
                    break block12;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bm_0.a(illegalStateException);
                }
            }
            return;
        }
        bg bg2 = (bg)bi2;
        try {
            if (bg2.q() == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        EntityPlayer entityPlayer = Minecraft.func_71410_x().field_71439_g.field_70170_p.func_152378_a(bg2.q());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        try {
            this.C = entityPlayer.func_184614_ca();
            this.w = entityPlayer.func_184592_cb();
            this.D = bg2.ah;
            this.y = bg2.ab;
            this.A = (bg)bi2;
            this.B = f3;
            bg2.d(entityPlayer);
            if (this.a(entityPlayer, bi2)) {
                this.func_147906_a((Entity)bi2, entityPlayer.func_70005_c_(), d2, d3 + (double)bg2.s(), d4, 300);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        super.a(bi2, d2, d3, d4, f2, f3);
    }

    boolean a(EntityPlayer entityPlayer, bi bi2) {
        boolean bl2;
        try {
            if (entityPlayer.getPersistentID().equals(Minecraft.func_71410_x().field_71439_g.getPersistentID())) {
                return false;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        bj_0 bj_02 = bi2.D();
        try {
            if (bj_02 == null) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        try {
            bl2 = !bj_02.hideNameTag;
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        return bl2;
    }

    protected void a(String string, GeoBone geoBone) {
    }

    protected void a(String string, GeoBone geoBone, bg bg2, BufferBuilder bufferBuilder) {
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Override
    public void renderRecursively(BufferBuilder var1_1, GeoBone var2_2, float var3_3, float var4_4, float var5_5, float var6_6) {
        block68: {
            block79: {
                block67: {
                    block66: {
                        block65: {
                            block63: {
                                block64: {
                                    block73: {
                                        block61: {
                                            block62: {
                                                block71: {
                                                    block70: {
                                                        block59: {
                                                            block60: {
                                                                var7_7 = var2_2.getName();
                                                                if (!this.y) break block59;
                                                                try {
                                                                    block69: {
                                                                        if (!var7_7.equals("upperBody")) break block60;
                                                                        break block69;
                                                                        catch (IllegalStateException v0) {
                                                                            throw bm_0.a(v0);
                                                                        }
                                                                    }
                                                                    var2_2.setRotationX(var2_2.getRotationX() - 0.5f);
                                                                }
                                                                catch (IllegalStateException v1) {
                                                                    throw bm_0.a(v1);
                                                                }
                                                            }
                                                            try {
                                                                if (var7_7.equals("head")) {
                                                                    var2_2.setRotationX(var2_2.getRotationX() + 0.5f);
                                                                }
                                                            }
                                                            catch (IllegalStateException v2) {
                                                                throw bm_0.a(v2);
                                                            }
                                                        }
                                                        try {
                                                            if (var7_7.equals("head")) {
                                                                this.a(var1_1, var2_2, Color.ofRGB(var3_3, var4_4, var5_5));
                                                            }
                                                        }
                                                        catch (IllegalStateException v3) {
                                                            throw bm_0.a(v3);
                                                        }
                                                        this.a(var7_7, var2_2);
                                                        this.a(var7_7, var2_2, this.A, var1_1);
                                                        if (!this.D) break block61;
                                                        if (this.C.func_77973_b() instanceof ItemBow) ** GOTO lbl43
                                                        break block70;
                                                        catch (IllegalStateException v4) {
                                                            throw bm_0.a(v4);
                                                        }
                                                    }
                                                    if (!(this.w.func_77973_b() instanceof ItemBow)) break block61;
                                                    break block71;
                                                    catch (IllegalStateException v5) {
                                                        throw bm_0.a(v5);
                                                    }
                                                }
                                                try {
                                                    block72: {
                                                        if (!var7_7.equals("armR")) break block62;
                                                        break block72;
                                                        catch (IllegalStateException v6) {
                                                            throw bm_0.a(v6);
                                                        }
                                                    }
                                                    var2_2.setRotationX(var2_2.getRotationX() - this.g.field_70125_A / 50.0f);
                                                }
                                                catch (IllegalStateException v7) {
                                                    throw bm_0.a(v7);
                                                }
                                            }
                                            try {
                                                if (var7_7.equals("armL")) {
                                                    var2_2.setRotationY(var2_2.getRotationY() - this.g.field_70125_A / 50.0f);
                                                }
                                            }
                                            catch (IllegalStateException v8) {
                                                throw bm_0.a(v8);
                                            }
                                            if (this.w.func_77973_b() instanceof ItemBow) {
                                                var8_8 = this.w;
                                                this.w = this.C;
                                                this.C = var8_8;
                                            }
                                        }
                                        if (!this.D) break block63;
                                        if (!(this.C.func_77973_b() instanceof ItemShield)) break block63;
                                        break block73;
                                        catch (IllegalStateException v9) {
                                            throw bm_0.a(v9);
                                        }
                                    }
                                    try {
                                        block74: {
                                            if (!var7_7.equals("armR")) break block64;
                                            break block74;
                                            catch (IllegalStateException v10) {
                                                throw bm_0.a(v10);
                                            }
                                        }
                                        var2_2.setRotationZ(0.0f);
                                        var2_2.setRotationX(0.5f);
                                        break block63;
                                    }
                                    catch (IllegalStateException v11) {
                                        throw bm_0.a(v11);
                                    }
                                }
                                if (!(this.w.func_77973_b() instanceof ItemShield)) break block63;
                                try {
                                    block75: {
                                        if (!var7_7.equals("armL")) break block63;
                                        break block75;
                                        catch (IllegalStateException v12) {
                                            throw bm_0.a(v12);
                                        }
                                    }
                                    var2_2.setRotationZ(0.0f);
                                    var2_2.setRotationX(0.5f);
                                }
                                catch (IllegalStateException v13) {
                                    throw bm_0.a(v13);
                                }
                            }
                            if (!var7_7.equals("weapon")) break block65;
                            try {
                                block76: {
                                    if (this.C.func_190926_b()) break block65;
                                    break block76;
                                    catch (IllegalStateException v14) {
                                        throw bm_0.a(v14);
                                    }
                                }
                                this.a(var1_1, var2_2, false);
                            }
                            catch (IllegalStateException v15) {
                                throw bm_0.a(v15);
                            }
                        }
                        if (!var7_7.equals("offhand")) break block66;
                        try {
                            block77: {
                                if (this.w.func_190926_b()) break block66;
                                break block77;
                                catch (IllegalStateException v16) {
                                    throw bm_0.a(v16);
                                }
                            }
                            this.a(var1_1, var2_2, true);
                        }
                        catch (IllegalStateException v17) {
                            throw bm_0.a(v17);
                        }
                    }
                    bm_0.MATRIX_STACK.push();
                    bm_0.MATRIX_STACK.translate(var2_2);
                    bm_0.MATRIX_STACK.moveToPivot(var2_2);
                    bm_0.MATRIX_STACK.rotate(var2_2);
                    bm_0.MATRIX_STACK.scale(var2_2);
                    bm_0.MATRIX_STACK.moveBackFromPivot(var2_2);
                    if (!"Head2".equals(var7_7)) break block67;
                    try {
                        block78: {
                            if (this.c()) break block67;
                            break block78;
                            catch (IllegalStateException v18) {
                                throw bm_0.a(v18);
                            }
                        }
                        bm_0.MATRIX_STACK.pop();
                        return;
                    }
                    catch (IllegalStateException v19) {
                        throw bm_0.a(v19);
                    }
                }
                if ("neck".equals(var7_7)) ** GOTO lbl152
                if (!"head".equals(var7_7)) break block68;
                break block79;
                catch (IllegalStateException v20) {
                    throw bm_0.a(v20);
                }
            }
            try {
                block80: {
                    if (this.b()) break block68;
                    break block80;
                    catch (IllegalStateException v21) {
                        throw bm_0.a(v21);
                    }
                }
                bm_0.MATRIX_STACK.pop();
                return;
            }
            catch (IllegalStateException v22) {
                throw bm_0.a(v22);
            }
        }
        if (!var2_2.isHidden) {
            var8_8 = this.a(var7_7, var3_3, var4_4, var5_5);
            var3_3 = var8_8.x;
            var4_4 = var8_8.y;
            var5_5 = var8_8.z;
            var9_10 = var8_8.w;
            if (!this.e.contains(var7_7)) {
                for (Object var12_12 : var2_2.childCubes) {
                    bm_0.MATRIX_STACK.push();
                    GlStateManager.func_179094_E();
                    this.v = var2_2;
                    this.a(var1_1, (GeoCube)var12_12, var3_3, var4_4, var5_5, var6_6, var9_10);
                    GlStateManager.func_179121_F();
                    bm_0.MATRIX_STACK.pop();
                }
            }
            for (Object var12_12 : var2_2.childBones) {
                try {
                    if (var9_10 == 0.0) {
                        this.renderRecursively(var1_1, (GeoBone)var12_12, var3_3, var4_4, var5_5, var6_6);
                        continue;
                    }
                }
                catch (IllegalStateException v23) {
                    throw bm_0.a(v23);
                }
                this.a(var1_1, (GeoBone)var12_12, var3_3, var4_4, var5_5, var6_6, var9_10);
            }
        }
        try {
            bm_0.MATRIX_STACK.pop();
        }
        catch (IllegalStateException var8_9) {
            // empty catch block
        }
    }

    boolean b() {
        boolean bl2;
        block11: {
            block10: {
                try {
                    if (!((bg)this.g).m()) {
                        return true;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bm_0.a(illegalStateException);
                }
                try {
                    if (this.n.field_71474_y.field_74320_O != 0) {
                        return true;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bm_0.a(illegalStateException);
                }
                try {
                    try {
                        if (!(this.n.field_71462_r instanceof GuiInventory) && !(this.n.field_71462_r instanceof GuiContainerCreative)) break block10;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bm_0.a(illegalStateException);
                    }
                    bl2 = true;
                    break block11;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bm_0.a(illegalStateException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    void a(BufferBuilder bufferBuilder, GeoBone geoBone, Color color) {
        GlStateManager.func_179094_E();
        Tessellator.func_178181_a().func_78381_a();
        q_0.a(IGeoRenderer.MATRIX_STACK, geoBone);
        GL11.glEnable((int)2896);
        this.a();
        new ao((IGeoRenderer)this).render((EntityLivingBase)this.g, this.g.field_184619_aG, this.g.field_70721_aZ, this.B, 0.0f, 0.0f, 0.0f, color);
        this.func_110776_a(Objects.requireNonNull(this.getEntityTexture(this.g)));
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GL11.glDisable((int)2896);
        GlStateManager.func_179121_F();
    }

    protected void a() {
    }

    /*
     * Exception decompiling
     */
    void a(BufferBuilder var1_1, GeoBone var2_2, boolean var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 5[SWITCH]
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

    protected void a(boolean bl2, ItemStack itemStack) {
        float f2;
        try {
            f2 = bl2 ? 200.0f : 90.0f;
        }
        catch (IllegalStateException illegalStateException) {
            throw bm_0.a(illegalStateException);
        }
        GlStateManager.func_179114_b((float)f2, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    protected void a(boolean bl2) {
        GlStateManager.func_179114_b((float)20.0f, (float)1.0f, (float)0.0f, (float)0.0f);
    }

    protected void a(boolean bl2, boolean bl3) {
        block8: {
            block7: {
                try {
                    try {
                        if (!bl2) break block7;
                        GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                        GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                        if (!bl3) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bm_0.a(illegalStateException);
                    }
                    GlStateManager.func_179114_b((float)-90.0f, (float)0.0f, (float)1.0f, (float)0.0f);
                    GlStateManager.func_179114_b((float)35.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179114_b((float)-20.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)0.228f);
                    break block8;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bm_0.a(illegalStateException);
                }
            }
            try {
                if (bl3) {
                    GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
                    GlStateManager.func_179114_b((float)-90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
                    GlStateManager.func_179109_b((float)0.0f, (float)0.165f, (float)0.0f);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bm_0.a(illegalStateException);
            }
        }
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }
}

