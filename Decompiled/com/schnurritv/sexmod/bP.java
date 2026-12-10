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
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bw_0;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.q_0;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoQuad;
import software.bernie.geckolib3.geo.render.built.GeoVertex;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public abstract class bP<G extends cC>
extends bw_0<G> {
    protected static final Vec3i w = new Vec3i(255, 255, 255);
    static HashMap<Integer, Vec3i> x = new HashMap();

    public bP(RenderManager renderManager, AnimatedGeoModel animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel, d2);
    }

    public static void a() {
        x.clear();
    }

    protected Vec3i a(GeoBone geoBone) {
        String string = geoBone.getName();
        int n = string.hashCode() + ((cC)this.g).getPersistentID().hashCode();
        Vec3i vec3i = x.get(n);
        try {
            if (vec3i != null) {
                return vec3i;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bP.a(runtimeException);
        }
        vec3i = this.a(string);
        x.put(n, vec3i);
        return vec3i;
    }

    protected abstract Vec3i a(String var1);

    protected static void b(GeoBone geoBone, int n) {
        List<GeoBone> list = geoBone.childBones;
        for (int j = 0; j < list.size(); ++j) {
            GeoBone geoBone2 = list.get(j);
            if (n != j) continue;
            GeoBone geoBone3 = geoBone2;
            geoBone3.setHidden(false);
            return;
        }
    }

    @Override
    protected void b(BufferBuilder bufferBuilder, GeoBone geoBone) {
        ItemStack itemStack = this.a((ItemStack)null);
        float f2 = this.b();
        Vec3d vec3d = this.a(itemStack);
        try {
            if (itemStack == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bP.a(runtimeException);
        }
        GlStateManager.func_179094_E();
        Tessellator.func_178181_a().func_78381_a();
        q_0.a(IGeoRenderer.MATRIX_STACK, geoBone);
        GL11.glEnable((int)2896);
        GlStateManager.func_179152_a((float)f2, (float)f2, (float)f2);
        GlStateManager.func_179114_b((float)((float)vec3d.field_72450_a), (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)vec3d.field_72448_b), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)vec3d.field_72449_c), (float)0.0f, (float)0.0f, (float)1.0f);
        Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)this.g, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
        this.func_110776_a(Objects.requireNonNull(this.getEntityTexture(this.g)));
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        GL11.glDisable((int)2896);
        GlStateManager.func_179121_F();
    }

    protected float b() {
        return 1.0f;
    }

    protected Vec3d a(ItemStack itemStack) {
        return new Vec3d(-90.0, 0.0, 0.0);
    }

    protected static GeoBone a(GeoBone geoBone, int n) {
        List<GeoBone> list = geoBone.childBones;
        GeoBone geoBone2 = null;
        list.sort(Comparator.comparingDouble(GeoBone::getPivotY));
        for (int j = 0; j < list.size(); ++j) {
            GeoBone geoBone3 = list.get(j);
            if (n == j) {
                geoBone2 = geoBone3;
                geoBone2.setHidden(false);
                continue;
            }
            geoBone3.setHidden(true);
        }
        return geoBone2;
    }

    protected Vec3i a(Vec3i vec3i) {
        return vec3i;
    }

    @Override
    public void a(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        block13: {
            try {
                if (((cC)this.g).field_70170_p instanceof b) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bP.a(runtimeException);
            }
            String string = geoBone.getName();
            try {
                if (string.equals("weapon")) {
                    this.b(bufferBuilder, geoBone);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bP.a(runtimeException);
            }
            try {
                try {
                    if (!string.equals("itemRenderer") || ((cC)this.g).D() != bj_0.PAYMENT) break block13;
                }
                catch (RuntimeException runtimeException) {
                    throw bP.a(runtimeException);
                }
                this.a(bufferBuilder, geoBone);
            }
            catch (RuntimeException runtimeException) {
                throw bP.a(runtimeException);
            }
        }
        this.a(bufferBuilder, geoBone.getName(), geoBone);
        MATRIX_STACK.push();
        MATRIX_STACK.translate(geoBone);
        MATRIX_STACK.moveToPivot(geoBone);
        MATRIX_STACK.rotate(geoBone);
        MATRIX_STACK.scale(geoBone);
        MATRIX_STACK.moveBackFromPivot(geoBone);
        if (!geoBone.isHidden) {
            for (GeoCube object : geoBone.childCubes) {
                MATRIX_STACK.push();
                GlStateManager.func_179094_E();
                this.v = geoBone;
                this.a(bufferBuilder, object, geoBone, f2, f3, f4, f5, d2);
                GlStateManager.func_179121_F();
                MATRIX_STACK.pop();
            }
            for (GeoBone geoBone2 : geoBone.childBones) {
                this.a(bufferBuilder, geoBone2, f2, f3, f4, f5, d2);
            }
        }
        MATRIX_STACK.pop();
    }

    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        this.a(bufferBuilder, geoBone, f2, f3, f4, f5, 0.0);
    }

    public void a(BufferBuilder bufferBuilder, GeoCube geoCube, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        MATRIX_STACK.moveToPivot(geoCube);
        MATRIX_STACK.rotate(geoCube);
        MATRIX_STACK.moveBackFromPivot(geoCube);
        for (GeoQuad geoQuad : geoCube.quads) {
            Vec3d vec3d;
            Vector3f vector3f;
            block27: {
                block26: {
                    block25: {
                        try {
                            if (geoQuad == null) {
                                continue;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw bP.a(runtimeException);
                        }
                        vector3f = new Vector3f((float)geoQuad.normal.func_177958_n(), (float)geoQuad.normal.func_177956_o(), (float)geoQuad.normal.func_177952_p());
                        try {
                            try {
                                try {
                                    MATRIX_STACK.getNormalMatrix().transform((Tuple3f)vector3f);
                                    if (geoCube.size.y != 0.0f && geoCube.size.z != 0.0f) break block25;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw bP.a(runtimeException);
                                }
                                if (!(vector3f.getX() < 0.0f)) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bP.a(runtimeException);
                            }
                            vector3f.x *= -1.0f;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bP.a(runtimeException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (geoCube.size.x != 0.0f && geoCube.size.z != 0.0f) break block26;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bP.a(runtimeException);
                            }
                            if (!(vector3f.getY() < 0.0f)) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bP.a(runtimeException);
                        }
                        vector3f.y *= -1.0f;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bP.a(runtimeException);
                    }
                }
                try {
                    try {
                        try {
                            if (geoCube.size.x != 0.0f && geoCube.size.y != 0.0f) break block27;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bP.a(runtimeException);
                        }
                        if (!(vector3f.getZ() < 0.0f)) break block27;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bP.a(runtimeException);
                    }
                    vector3f.z *= -1.0f;
                }
                catch (RuntimeException runtimeException) {
                    throw bP.a(runtimeException);
                }
            }
            Vec3i vec3i = this.a(geoBone);
            vec3i = this.a(vec3i);
            Vec3d vec3d2 = new Vec3d((double)((float)vec3i.func_177958_n() / 255.0f), (double)((float)vec3i.func_177956_o() / 255.0f), (double)((float)vec3i.func_177952_p() / 255.0f));
            try {
                vec3d = this.e() ? this.a(vec3d2, vector3f) : vec3d2;
            }
            catch (RuntimeException runtimeException) {
                throw bP.a(runtimeException);
            }
            Vec3d vec3d3 = vec3d;
            for (GeoVertex geoVertex : geoQuad.vertices) {
                Vector4f vector4f = new Vector4f(geoVertex.position.getX(), geoVertex.position.getY(), geoVertex.position.getZ(), 1.0f);
                MATRIX_STACK.getModelMatrix().transform((Tuple4f)vector4f);
                bufferBuilder.func_181662_b((double)vector4f.getX(), (double)vector4f.getY(), (double)vector4f.getZ()).func_187315_a((double)geoVertex.textureU + d2, (double)geoVertex.textureV).func_181666_a((float)vec3d3.field_72450_a, (float)vec3d3.field_72448_b, (float)vec3d3.field_72449_c, f5).func_181663_c(vector3f.getX(), vector3f.getY(), vector3f.getZ()).func_181675_d();
            }
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

