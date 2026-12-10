/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Tuple3f
 *  javax.vecmath.Tuple4f
 *  javax.vecmath.Vector3f
 *  javax.vecmath.Vector4f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.culling.ICamera
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a1;
import com.schnurritv.sexmod.a4;
import com.schnurritv.sexmod.a8;
import com.schnurritv.sexmod.ad;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bQ;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bw_0;
import com.schnurritv.sexmod.c8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.geo.render.built.GeoQuad;
import software.bernie.geckolib3.geo.render.built.GeoVertex;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;
import software.bernie.geckolib3.util.MatrixStack;

/*
 * Renamed from com.schnurritv.sexmod.bd
 */
public class bd_0
extends GeoEntityRenderer<a8> {
    public static final float i = 1.876945f;
    public static final float c = 2.876945f;
    Minecraft a;
    a8 g = null;
    bk.b h = null;
    HashMap<String, String> d = new HashMap();
    HashMap<String, String> k = new HashMap();
    HashMap<String, a1> j = new HashMap();
    public static boolean b = false;
    Vec3d e = new Vec3d(1.0, 1.0, 1.0);
    Vec3d f;

    public bd_0(RenderManager renderManager, AnimatedGeoModel<a8> animatedGeoModel) {
        super(renderManager, animatedGeoModel);
        this.a = Minecraft.func_71410_x();
        this.a();
    }

    void a() {
        this.d.put("customLegL", "legL");
        this.d.put("customShinL", "shinL");
        this.d.put("customLegR", "legR");
        this.d.put("customShinR", "shinR");
        this.k.put("top", "upperBody");
        this.k.put("customArmL", "armL");
        this.k.put("customLowerArmL", "lowerArmL");
        this.k.put("customArmR", "armR");
        this.k.put("customLowerArmR", "lowerArmR");
        this.j.put("lowerArmR", bi2 -> b1.b(bi2.i()));
        this.j.put("lowerArmL", bi2 -> b1.b(bi2.F()));
    }

    boolean c(a8 a82) {
        String string = a82.b();
        try {
            if (a82.d) {
                return false;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (bk.k(string)) {
                return false;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (this.a.func_147104_D() != null) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        UUID uUID = a82.a();
        bi bi2 = bi.f(uUID);
        try {
            if (bi2 == null) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        HashSet<String> hashSet = bi2.K();
        hashSet.remove(string);
        String string2 = bi.a(hashSet);
        at_0.a.sendToServer((IMessage)new c8(string2, a82.a()));
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public static void a(bi bi2, float f2) {
        try {
            if (bi2.field_70128_L) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (!bi2.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (!bi2.C()) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
        for (String string : bi2.K()) {
            a8 a82 = new a8(bi2.field_70170_p, bi2.A(), string);
            b = true;
            renderManager.func_188391_a((Entity)a82, 0.0, 0.0, 0.0, 0.0f, f2, false);
        }
    }

    public boolean a(a8 a82, ICamera iCamera, double d2, double d3, double d4) {
        return super.func_177071_a((Entity)a82, iCamera, d2, d3, d4);
    }

    boolean a(float f2) {
        try {
            if (f2 == 2.876945f) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (f2 == 1.876945f) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (b) {
                b = false;
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        return false;
    }

    void a(bk.b b10, a8 a82, float f2) {
        Vec3d vec3d;
        block6: {
            try {
                try {
                    if (b10 != null && b10.g() != ad.DEFAULT) break block6;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                this.f = null;
                return;
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
        }
        try {
            GL11.glDisable((int)2896);
            bd_0 bd_02 = this;
            vec3d = b10.g() == ad.SEXMOD ? b1.a(a82, f2) : null;
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        bd_02.f = vec3d;
    }

    public void a(a8 a82, double d2, double d3, double d4, float f2, float f3) {
        EntityPlayer entityPlayer;
        UUID uUID;
        bi bi2;
        bi bi3;
        block36: {
            bk.b b10;
            block35: {
                try {
                    if (!this.a(f3)) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                try {
                    if (bk.c) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                try {
                    if (this.c(a82)) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                a82.g = new MatrixStack();
                b10 = bk.l(a82.b());
                try {
                    try {
                        this.g = a82;
                        this.h = b10;
                        this.a(b10, a82, f3);
                        if (f3 != 1.876945f && f3 != 2.876945f) break block35;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bd_0.a(illegalStateException);
                    }
                    this.e = new Vec3d(1.0, 1.0, 1.0);
                    super.doRender(a82, d2, d3, d4, f2, f3);
                    GL11.glEnable((int)2896);
                    return;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
            }
            UUID uUID2 = a82.a();
            try {
                if (uUID2 == null) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            bi3 = bi.f(uUID2);
            try {
                if (bi3 == null) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            try {
                try {
                    try {
                        if (b10 == null || b10.j()) break block36;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bd_0.a(illegalStateException);
                    }
                    if (bi3.L() != 0) break block36;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                return;
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
        }
        if (!(bi3 instanceof bg)) {
            bi2 = bi3;
        } else {
            bi bi4;
            uUID = ((bg)bi3).q();
            try {
                if (uUID == null) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            entityPlayer = a82.field_70170_p.func_152378_a(uUID);
            try {
                bi4 = entityPlayer == null ? bi3 : entityPlayer;
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            bi2 = bi4;
        }
        uUID = this.a(a82, (EntityLivingBase)bi2, bi3, f3);
        entityPlayer = new BlockPos(Math.floor(((EntityLivingBase)bi2).field_70165_t), Math.floor(((EntityLivingBase)bi2).field_70163_u), Math.floor(((EntityLivingBase)bi2).field_70161_v));
        int n = ((EntityLivingBase)bi2).field_70170_p.func_175721_c((BlockPos)entityPlayer, true);
        Vec3d vec3d = new Vec3d(1.0, 1.0, 1.0);
        float f4 = b1.b(n, 10.0f, 15.0f) / 15.0f;
        try {
            this.e = new Vec3d(vec3d.field_72450_a * (double)f4, vec3d.field_72448_b * (double)f4, vec3d.field_72449_c * (double)f4);
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b((double)((Vec3d)uUID).field_72450_a, (double)((Vec3d)uUID).field_72448_b, (double)((Vec3d)uUID).field_72449_c);
            if (bi3.j()) {
                GlStateManager.func_179114_b((float)bi3.d().floatValue(), (float)0.0f, (float)1.0f, (float)0.0f);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        super.doRender(a82, 0.0, 0.0, 0.0, f2, f3);
        GlStateManager.func_179121_F();
        GL11.glEnable((int)2896);
    }

    Vec3d a(a8 a82, EntityLivingBase entityLivingBase, bi bi2, float f2) {
        Vec3d vec3d;
        Vec3d vec3d2;
        if (bi2.j()) {
            vec3d2 = bi2.o();
            float f3 = bi2.d().floatValue();
            a82.field_70169_q = vec3d2.field_72450_a;
            a82.field_70167_r = vec3d2.field_72448_b;
            a82.field_70166_s = vec3d2.field_72449_c;
            a82.field_70142_S = vec3d2.field_72450_a;
            a82.field_70137_T = vec3d2.field_72448_b;
            a82.field_70136_U = vec3d2.field_72449_c;
            a82.field_70165_t = vec3d2.field_72450_a;
            a82.field_70163_u = vec3d2.field_72448_b;
            a82.field_70161_v = vec3d2.field_72449_c;
            a82.field_70177_z = f3;
            a82.field_70126_B = f3;
            a82.field_70759_as = f3;
            a82.field_70758_at = f3;
            a82.field_70761_aq = f3;
            a82.field_70760_ar = f3;
            a82.field_70125_A = f3;
            a82.field_70127_C = f3;
            vec3d = vec3d2;
        } else {
            a82.field_70177_z = entityLivingBase.field_70177_z;
            a82.field_70126_B = entityLivingBase.field_70126_B;
            a82.field_70759_as = entityLivingBase.field_70759_as;
            a82.field_70758_at = entityLivingBase.field_70758_at;
            a82.field_70761_aq = entityLivingBase.field_70761_aq;
            a82.field_70760_ar = entityLivingBase.field_70760_ar;
            a82.field_70125_A = entityLivingBase.field_70125_A;
            a82.field_70127_C = entityLivingBase.field_70127_C;
            a82.field_70169_q = entityLivingBase.field_70169_q;
            a82.field_70167_r = entityLivingBase.field_70167_r;
            a82.field_70166_s = entityLivingBase.field_70166_s;
            a82.field_70142_S = entityLivingBase.field_70142_S;
            a82.field_70137_T = entityLivingBase.field_70137_T;
            a82.field_70136_U = entityLivingBase.field_70136_U;
            a82.field_70165_t = entityLivingBase.field_70165_t;
            a82.field_70163_u = entityLivingBase.field_70163_u;
            a82.field_70161_v = entityLivingBase.field_70161_v;
            vec3d = b1.a(new Vec3d(entityLivingBase.field_70142_S, entityLivingBase.field_70137_T, entityLivingBase.field_70136_U), entityLivingBase.func_174791_d(), (double)f2);
        }
        vec3d2 = this.a.field_71439_g;
        Vec3d vec3d3 = b1.a(new Vec3d(vec3d2.field_70142_S, vec3d2.field_70137_T, vec3d2.field_70136_U), vec3d2.func_174791_d(), (double)f2);
        return vec3d.func_178788_d(vec3d3);
    }

    public void a(GeoModel geoModel, a8 a82, float f2, float f3, float f4, float f5, float f6) {
        GlStateManager.func_179129_p();
        GlStateManager.func_179091_B();
        BufferBuilder bufferBuilder = Tessellator.func_178181_a().func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        for (GeoBone geoBone : geoModel.topLevelBones) {
            try {
                if (f2 != 1.876945f) {
                    this.a(a82, geoBone, f2);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            a82.g.translate(-geoBone.getPivotX() / 16.0f, -geoBone.getPivotY() / 16.0f, -geoBone.getPivotZ() / 16.0f);
            this.renderRecursively(bufferBuilder, geoBone, f3, f4, f5, f6);
        }
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179089_o();
    }

    EntityLivingBase a(a8 a82) {
        bi bi2;
        bi bi3 = this.b(a82);
        try {
            if (bi3 == null) {
                return null;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        if (!(bi3 instanceof bg)) {
            bi2 = bi3;
        } else {
            bi bi4;
            EntityPlayer entityPlayer = a82.field_70170_p.func_152378_a(((bg)bi3).q());
            try {
                bi4 = entityPlayer == null ? bi3 : entityPlayer;
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            bi2 = bi4;
        }
        return bi2;
    }

    bi b(a8 a82) {
        return bi.f(a82.a());
    }

    void a(a8 a82, GeoBone geoBone, float f2) {
        String string = this.d(a82);
        try {
            if (string == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        this.a(a82, geoBone, f2, string);
    }

    void a(a8 a82, GeoBone geoBone, float f2, String string) {
        block4: {
            bi bi2 = this.b(a82);
            EntityLivingBase entityLivingBase = this.a(a82);
            float f3 = b1.b(b1.a(entityLivingBase.field_70760_ar, entityLivingBase.field_70761_aq, this.a.func_184121_ak()));
            try {
                try {
                    a82.g = bi2.a(string, false, 0.0f);
                    if (a82.d && f2 == 2.876945f) break block4;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
                return;
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
        }
        a82.g.scale(0.5f, 0.5f, 0.5f);
        a82.g.rotateY((float)Math.toRadians(-a4.l));
    }

    String d(a8 a82) {
        try {
            if (a82.d) {
                return a82.a.boneName;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        bk.b b10 = bk.l(a82.b());
        try {
            if (b10 == null) {
                return null;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        try {
            if (bQ.CUSTOM_BONE.equals((Object)b10.l())) {
                return b10.k();
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        return b10.l().boneName;
    }

    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        this.g.g.push();
        this.g.g.translate(geoBone);
        this.g.g.moveToPivot(geoBone);
        this.g.g.rotate(geoBone);
        this.g.g.scale(geoBone);
        this.g.g.moveBackFromPivot(geoBone);
        if (!geoBone.isHidden()) {
            for (GeoCube object : geoBone.childCubes) {
                this.g.g.push();
                GlStateManager.func_179094_E();
                this.renderCube(bufferBuilder, object, f2, f3, f4, f5);
                GlStateManager.func_179121_F();
                this.g.g.pop();
            }
        }
        if (!geoBone.childBonesAreHiddenToo()) {
            for (GeoBone geoBone2 : geoBone.childBones) {
                this.renderRecursively(bufferBuilder, geoBone2, f2, f3, f4, f5);
            }
        }
        try {
            this.g.g.pop();
        }
        catch (IllegalStateException illegalStateException) {
            // empty catch block
        }
    }

    @Override
    public void renderCube(BufferBuilder bufferBuilder, GeoCube geoCube, float f2, float f3, float f4, float f5) {
        this.g.g.moveToPivot(geoCube);
        this.g.g.rotate(geoCube);
        this.g.g.moveBackFromPivot(geoCube);
        for (GeoQuad geoQuad : geoCube.quads) {
            Vector3f vector3f;
            block28: {
                block27: {
                    block26: {
                        try {
                            if (geoQuad == null) {
                                continue;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bd_0.a(illegalStateException);
                        }
                        vector3f = new Vector3f((float)geoQuad.normal.func_177958_n(), (float)geoQuad.normal.func_177956_o(), (float)geoQuad.normal.func_177952_p());
                        try {
                            try {
                                try {
                                    this.g.g.getNormalMatrix().transform((Tuple3f)vector3f);
                                    if (geoCube.size.y != 0.0f && geoCube.size.z != 0.0f) break block26;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw bd_0.a(illegalStateException);
                                }
                                if (!(vector3f.getX() < 0.0f)) break block26;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bd_0.a(illegalStateException);
                            }
                            vector3f.x *= -1.0f;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bd_0.a(illegalStateException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (geoCube.size.x != 0.0f && geoCube.size.z != 0.0f) break block27;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bd_0.a(illegalStateException);
                            }
                            if (!(vector3f.getY() < 0.0f)) break block27;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bd_0.a(illegalStateException);
                        }
                        vector3f.y *= -1.0f;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bd_0.a(illegalStateException);
                    }
                }
                try {
                    try {
                        try {
                            if (geoCube.size.x != 0.0f && geoCube.size.y != 0.0f) break block28;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bd_0.a(illegalStateException);
                        }
                        if (!(vector3f.getZ() < 0.0f)) break block28;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bd_0.a(illegalStateException);
                    }
                    vector3f.z *= -1.0f;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bd_0.a(illegalStateException);
                }
            }
            try {
                if (this.f != null) {
                    this.e = this.a(this.e, vector3f);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bd_0.a(illegalStateException);
            }
            for (GeoVertex geoVertex : geoQuad.vertices) {
                Vector4f vector4f = new Vector4f(geoVertex.position.getX(), geoVertex.position.getY(), geoVertex.position.getZ(), 1.0f);
                this.g.g.getModelMatrix().transform((Tuple4f)vector4f);
                bufferBuilder.func_181662_b((double)vector4f.getX(), (double)vector4f.getY(), (double)vector4f.getZ()).func_187315_a((double)geoVertex.textureU, (double)geoVertex.textureV).func_181666_a((float)this.e.field_72450_a, (float)this.e.field_72448_b, (float)this.e.field_72449_c, f5).func_181663_c(vector3f.getX(), vector3f.getY(), vector3f.getZ()).func_181675_d();
            }
        }
    }

    public Vec3d a(Vec3d vec3d, Vector3f vector3f) {
        Vec3d vec3d2;
        Vec3d vec3d3;
        double d2 = b1.a(vector3f, this.f);
        try {
            vec3d3 = vec3d;
            vec3d2 = d2 > 0.0 ? bw_0.k : bw_0.m;
        }
        catch (IllegalStateException illegalStateException) {
            throw bd_0.a(illegalStateException);
        }
        return b1.a(vec3d3, vec3d2, b1.d(Math.abs(d2)) * (double)0.1f);
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }
}

