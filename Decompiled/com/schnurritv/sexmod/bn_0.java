/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Tuple3f
 *  javax.vecmath.Tuple4f
 *  javax.vecmath.Vector3f
 *  javax.vecmath.Vector4f
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemShield
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bm_0;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4f;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemShield;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.core.util.Color;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoQuad;
import software.bernie.geckolib3.geo.render.built.GeoVertex;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bN
 */
public abstract class bn_0
extends bm_0 {
    protected static final Vec3i E = new Vec3i(255, 255, 255);
    static HashMap<Integer, Vec3i> F = new HashMap();

    public bn_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel) {
        super(renderManager, animatedGeoModel);
    }

    public static void b() {
        F.clear();
    }

    protected Vec3i a(GeoBone geoBone) {
        String string = geoBone.getName();
        int n = string.hashCode() + this.g.getPersistentID().hashCode();
        Vec3i vec3i = F.get(n);
        try {
            if (vec3i != null) {
                return vec3i;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bn_0.b(illegalStateException);
        }
        vec3i = this.c(string);
        F.put(n, vec3i);
        return vec3i;
    }

    protected abstract Vec3i c(String var1);

    protected void b(GeoBone geoBone, int n) {
        List<GeoBone> list = geoBone.childBones;
        for (int j = 0; j < list.size(); ++j) {
            GeoBone geoBone2 = list.get(j);
            if (n != j) continue;
            GeoBone geoBone3 = geoBone2;
            geoBone3.setHidden(false);
            return;
        }
    }

    protected float c() {
        return 1.0f;
    }

    protected Vec3d a(ItemStack itemStack) {
        return new Vec3d(-90.0, 0.0, 0.0);
    }

    protected GeoBone a(GeoBone geoBone, int n) {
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

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Override
    public void renderRecursively(BufferBuilder var1_1, GeoBone var2_2, float var3_3, float var4_4, float var5_5, float var6_6) {
        block72: {
            block84: {
                block71: {
                    block70: {
                        block69: {
                            block67: {
                                block68: {
                                    block78: {
                                        block65: {
                                            block66: {
                                                block76: {
                                                    block75: {
                                                        block63: {
                                                            block64: {
                                                                var7_7 = var2_2.getName();
                                                                if (!this.y) break block63;
                                                                try {
                                                                    block73: {
                                                                        if (!var7_7.equals("upperBody")) break block64;
                                                                        break block73;
                                                                        catch (IllegalStateException v0) {
                                                                            throw bn_0.b(v0);
                                                                        }
                                                                    }
                                                                    var2_2.setRotationX(var2_2.getRotationX() - 0.5f);
                                                                }
                                                                catch (IllegalStateException v1) {
                                                                    throw bn_0.b(v1);
                                                                }
                                                            }
                                                            try {
                                                                if (var7_7.equals("head")) {
                                                                    var2_2.setRotationX(var2_2.getRotationX() + 0.5f);
                                                                }
                                                            }
                                                            catch (IllegalStateException v2) {
                                                                throw bn_0.b(v2);
                                                            }
                                                            if (var7_7.equals("legL")) ** GOTO lbl28
                                                            try {
                                                                block74: {
                                                                    if (!var7_7.equals("legR")) break block63;
                                                                    break block74;
                                                                    catch (IllegalStateException v3) {
                                                                        throw bn_0.b(v3);
                                                                    }
                                                                }
                                                                var2_2.setPositionZ(var2_2.getPositionZ() + 1.0f);
                                                            }
                                                            catch (IllegalStateException v4) {
                                                                throw bn_0.b(v4);
                                                            }
                                                        }
                                                        try {
                                                            if (var7_7.equals("head")) {
                                                                this.a(var1_1, var2_2, Color.ofRGB(var3_3, var4_4, var5_5));
                                                            }
                                                        }
                                                        catch (IllegalStateException v5) {
                                                            throw bn_0.b(v5);
                                                        }
                                                        this.a(var7_7, var2_2);
                                                        this.a(var7_7, var2_2, this.A, var1_1);
                                                        if (!this.D) break block65;
                                                        if (this.C.func_77973_b() instanceof ItemBow) ** GOTO lbl55
                                                        break block75;
                                                        catch (IllegalStateException v6) {
                                                            throw bn_0.b(v6);
                                                        }
                                                    }
                                                    if (!(this.w.func_77973_b() instanceof ItemBow)) break block65;
                                                    break block76;
                                                    catch (IllegalStateException v7) {
                                                        throw bn_0.b(v7);
                                                    }
                                                }
                                                try {
                                                    block77: {
                                                        if (!var7_7.equals("armR")) break block66;
                                                        break block77;
                                                        catch (IllegalStateException v8) {
                                                            throw bn_0.b(v8);
                                                        }
                                                    }
                                                    var2_2.setRotationX(var2_2.getRotationX() - this.g.field_70125_A / 50.0f);
                                                }
                                                catch (IllegalStateException v9) {
                                                    throw bn_0.b(v9);
                                                }
                                            }
                                            try {
                                                if (var7_7.equals("armL")) {
                                                    var2_2.setRotationY(var2_2.getRotationY() - this.g.field_70125_A / 50.0f);
                                                }
                                            }
                                            catch (IllegalStateException v10) {
                                                throw bn_0.b(v10);
                                            }
                                            if (this.w.func_77973_b() instanceof ItemBow) {
                                                var8_8 = this.w;
                                                this.w = this.C;
                                                this.C = var8_8;
                                            }
                                        }
                                        if (!this.D) break block67;
                                        if (!(this.C.func_77973_b() instanceof ItemShield)) break block67;
                                        break block78;
                                        catch (IllegalStateException v11) {
                                            throw bn_0.b(v11);
                                        }
                                    }
                                    try {
                                        block79: {
                                            if (!var7_7.equals("armR")) break block68;
                                            break block79;
                                            catch (IllegalStateException v12) {
                                                throw bn_0.b(v12);
                                            }
                                        }
                                        var2_2.setRotationZ(0.0f);
                                        var2_2.setRotationX(0.5f);
                                        break block67;
                                    }
                                    catch (IllegalStateException v13) {
                                        throw bn_0.b(v13);
                                    }
                                }
                                if (!(this.w.func_77973_b() instanceof ItemShield)) break block67;
                                try {
                                    block80: {
                                        if (!var7_7.equals("armL")) break block67;
                                        break block80;
                                        catch (IllegalStateException v14) {
                                            throw bn_0.b(v14);
                                        }
                                    }
                                    var2_2.setRotationZ(0.0f);
                                    var2_2.setRotationX(0.5f);
                                }
                                catch (IllegalStateException v15) {
                                    throw bn_0.b(v15);
                                }
                            }
                            if (!var7_7.equals("weapon")) break block69;
                            try {
                                block81: {
                                    if (this.C.func_190926_b()) break block69;
                                    break block81;
                                    catch (IllegalStateException v16) {
                                        throw bn_0.b(v16);
                                    }
                                }
                                this.a(var1_1, var2_2, false);
                            }
                            catch (IllegalStateException v17) {
                                throw bn_0.b(v17);
                            }
                        }
                        if (!var7_7.equals("offhand")) break block70;
                        try {
                            block82: {
                                if (this.w.func_190926_b()) break block70;
                                break block82;
                                catch (IllegalStateException v18) {
                                    throw bn_0.b(v18);
                                }
                            }
                            this.a(var1_1, var2_2, true);
                        }
                        catch (IllegalStateException v19) {
                            throw bn_0.b(v19);
                        }
                    }
                    bn_0.MATRIX_STACK.push();
                    bn_0.MATRIX_STACK.translate(var2_2);
                    bn_0.MATRIX_STACK.moveToPivot(var2_2);
                    bn_0.MATRIX_STACK.rotate(var2_2);
                    bn_0.MATRIX_STACK.scale(var2_2);
                    bn_0.MATRIX_STACK.moveBackFromPivot(var2_2);
                    if (!"Head2".equals(var7_7)) break block71;
                    try {
                        block83: {
                            if (this.c()) break block71;
                            break block83;
                            catch (IllegalStateException v20) {
                                throw bn_0.b(v20);
                            }
                        }
                        bn_0.MATRIX_STACK.pop();
                        return;
                    }
                    catch (IllegalStateException v21) {
                        throw bn_0.b(v21);
                    }
                }
                if ("neck".equals(var7_7)) ** GOTO lbl164
                if (!"head".equals(var7_7)) break block72;
                break block84;
                catch (IllegalStateException v22) {
                    throw bn_0.b(v22);
                }
            }
            try {
                block85: {
                    if (this.b()) break block72;
                    break block85;
                    catch (IllegalStateException v23) {
                        throw bn_0.b(v23);
                    }
                }
                bn_0.MATRIX_STACK.pop();
                return;
            }
            catch (IllegalStateException v24) {
                throw bn_0.b(v24);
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
                    bn_0.MATRIX_STACK.push();
                    GlStateManager.func_179094_E();
                    this.v = var2_2;
                    this.a(var1_1, (GeoCube)var12_12, var2_2, var3_3, var4_4, var5_5, var6_6, var9_10);
                    GlStateManager.func_179121_F();
                    bn_0.MATRIX_STACK.pop();
                }
            }
            for (Object var12_12 : var2_2.childBones) {
                try {
                    if (var9_10 == 0.0) {
                        this.renderRecursively(var1_1, (GeoBone)var12_12, var3_3, var4_4, var5_5, var6_6);
                        continue;
                    }
                }
                catch (IllegalStateException v25) {
                    throw bn_0.b(v25);
                }
                this.a(var1_1, (GeoBone)var12_12, var3_3, var4_4, var5_5, var6_6, var9_10);
            }
        }
        try {
            bn_0.MATRIX_STACK.pop();
        }
        catch (IllegalStateException var8_9) {
            // empty catch block
        }
    }

    public void a(BufferBuilder bufferBuilder, GeoCube geoCube, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        MATRIX_STACK.moveToPivot(geoCube);
        MATRIX_STACK.rotate(geoCube);
        MATRIX_STACK.moveBackFromPivot(geoCube);
        for (GeoQuad geoQuad : geoCube.quads) {
            Vec3d vec3d;
            Vector3f vector3f;
            block29: {
                block28: {
                    block27: {
                        try {
                            if (geoQuad == null) {
                                continue;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bn_0.b(illegalStateException);
                        }
                        vector3f = new Vector3f((float)geoQuad.normal.func_177958_n(), (float)geoQuad.normal.func_177956_o(), (float)geoQuad.normal.func_177952_p());
                        try {
                            try {
                                try {
                                    MATRIX_STACK.getNormalMatrix().transform((Tuple3f)vector3f);
                                    if (geoCube.size.y != 0.0f && geoCube.size.z != 0.0f) break block27;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw bn_0.b(illegalStateException);
                                }
                                if (!(vector3f.getX() < 0.0f)) break block27;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bn_0.b(illegalStateException);
                            }
                            vector3f.x *= -1.0f;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bn_0.b(illegalStateException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (geoCube.size.x != 0.0f && geoCube.size.z != 0.0f) break block28;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bn_0.b(illegalStateException);
                            }
                            if (!(vector3f.getY() < 0.0f)) break block28;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bn_0.b(illegalStateException);
                        }
                        vector3f.y *= -1.0f;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bn_0.b(illegalStateException);
                    }
                }
                try {
                    try {
                        try {
                            if (geoCube.size.x != 0.0f && geoCube.size.y != 0.0f) break block29;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bn_0.b(illegalStateException);
                        }
                        if (!(vector3f.getZ() < 0.0f)) break block29;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bn_0.b(illegalStateException);
                    }
                    vector3f.z *= -1.0f;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bn_0.b(illegalStateException);
                }
            }
            if (this.b(geoBone.getName())) {
                vec3d = new Vec3d((double)f2, (double)f3, (double)f4);
            } else {
                Vec3d vec3d2;
                GeoVertex[] geoVertexArray = this.a(geoBone);
                geoVertexArray = this.a((Vec3i)geoVertexArray);
                Vec3d vec3d3 = new Vec3d((double)((float)geoVertexArray.func_177958_n() / 255.0f), (double)((float)geoVertexArray.func_177956_o() / 255.0f), (double)((float)geoVertexArray.func_177952_p() / 255.0f));
                try {
                    vec3d2 = this.e() ? this.a(vec3d3, vector3f) : vec3d3;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bn_0.b(illegalStateException);
                }
                vec3d = vec3d2;
            }
            for (GeoVertex geoVertex : geoQuad.vertices) {
                Vector4f vector4f = new Vector4f(geoVertex.position.getX(), geoVertex.position.getY(), geoVertex.position.getZ(), 1.0f);
                MATRIX_STACK.getModelMatrix().transform((Tuple4f)vector4f);
                bufferBuilder.func_181662_b((double)vector4f.getX(), (double)vector4f.getY(), (double)vector4f.getZ()).func_187315_a((double)geoVertex.textureU + d2, (double)geoVertex.textureV).func_181666_a((float)vec3d.field_72450_a, (float)vec3d.field_72448_b, (float)vec3d.field_72449_c, f5).func_181663_c(vector3f.getX(), vector3f.getY(), vector3f.getZ()).func_181675_d();
            }
        }
    }

    protected boolean b(String string) {
        return string.startsWith("armor");
    }

    private static IllegalStateException b(IllegalStateException illegalStateException) {
        return illegalStateException;
    }
}

