/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.vecmath.Tuple3f
 *  javax.vecmath.Vector2f
 *  javax.vecmath.Vector3f
 *  javax.vecmath.Vector4d
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.b_0;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.m_0;
import com.schnurritv.sexmod.q_0;
import com.schnurritv.sexmod.y_0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector2f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4d;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

/*
 * Renamed from com.schnurritv.sexmod.bS
 */
public class bs_0
extends GeoItemRenderer<m_0> {
    private static final ResourceLocation b = new ResourceLocation("textures/entity/endercrystal/endercrystal.png");
    private final b_0 k = new b_0();
    static final float j = 10.0f;
    static final float p = 1.5f;
    static final float n = 0.175f;
    static final float d = 0.1f;
    static final float f = 0.04f;
    static final float o = 8.0f;
    static final float h = 6.0f;
    static final float l = 1.3f;
    static final Vector2f[] a = new Vector2f[]{new Vector2f(1.0f, 0.0f), new Vector2f(0.0f, 1.0f), new Vector2f(0.0f, 0.0f), new Vector2f(0.5f, 0.5f), new Vector2f(0.75f, 0.25f), new Vector2f(0.25f, 0.75f), new Vector2f(0.25f, 0.75f)};
    static boolean i = false;
    Minecraft g = Minecraft.func_71410_x();
    Vector2f c;
    double e = 0.0;
    EntityPlayer r;
    ItemStack m;
    static HashMap<ItemStack, Vector3f> q = new HashMap();

    public bs_0() {
        super(new y_0());
    }

    public static boolean b() {
        return i;
    }

    public static void a() {
        boolean bl2;
        try {
            bl2 = !i;
        }
        catch (RuntimeException runtimeException) {
            throw bs_0.a(runtimeException);
        }
        i = bl2;
    }

    public void a(m_0 m_02, ItemStack itemStack) {
        EntityPlayer entityPlayer = null;
        for (EntityPlayer entityPlayer2 : this.g.field_71441_e.field_73010_i) {
            if (entityPlayer2.field_71071_by.field_70462_a.contains((Object)itemStack)) {
                entityPlayer = entityPlayer2;
                break;
            }
            if (!entityPlayer2.field_71071_by.field_184439_c.contains((Object)itemStack)) continue;
            entityPlayer = entityPlayer2;
            break;
        }
        if (entityPlayer != null) {
            double d2 = entityPlayer.field_70165_t - entityPlayer.field_70142_S;
            double d3 = entityPlayer.field_70161_v - entityPlayer.field_70136_U;
            double d4 = Math.PI / 180 * (double)entityPlayer.field_70177_z;
            this.c = new Vector2f((float)(d2 * Math.cos(d4) + d3 * Math.sin(d4)), (float)(-d2 * Math.sin(d4) + d3 * Math.cos(d4)));
        } else {
            this.c = new Vector2f(0.0f, 0.0f);
        }
        try {
            if (!Minecraft.func_71410_x().func_147113_T()) {
                this.e = (float)Minecraft.func_71410_x().field_71439_g.field_70173_aa + this.g.func_184121_ak();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bs_0.a(runtimeException);
        }
        this.m = itemStack;
        this.r = entityPlayer;
        super.render(m_02, itemStack);
    }

    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        if ("staff".equals(geoBone.getName())) {
            float f6;
            float f7;
            Vector3f vector3f;
            Vector3f vector3f2;
            Vector3f vector3f3;
            GlStateManager.func_179094_E();
            Tessellator.func_178181_a().func_78381_a();
            q_0.a(IGeoRenderer.MATRIX_STACK, geoBone);
            GlStateManager.func_179137_b((double)0.0, (double)(1.5 + 0.001 * Math.sin(0.005 * this.e) + 0.001), (double)0.0);
            Vector3f vector3f4 = q.get(this.m);
            GlStateManager.func_179139_a((double)this.c(), (double)this.c(), (double)this.c());
            if (vector3f4 == null) {
                vector3f4 = new Vector3f(0.0f, 0.0f, 0.0f);
            }
            try {
                Vector3f vector3f5;
                vector3f3 = vector3f4;
                vector3f2 = vector3f5;
                vector3f = vector3f5;
                f7 = this.c.x;
                f6 = this.r == null ? 0.0f : (float)(this.r.field_70163_u - this.r.field_70137_T);
            }
            catch (RuntimeException runtimeException) {
                throw bs_0.a(runtimeException);
            }
            vector3f2(f7, f6, this.c.y);
            vector3f3.add((Tuple3f)vector3f);
            GlStateManager.func_179114_b((float)(vector3f4.z * 10.0f), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)(vector3f4.x * 10.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)(-vector3f4.y * 10.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GlStateManager.func_179114_b((float)((float)(this.e * (double)0.1f)), (float)1.0f, (float)1.0f, (float)1.0f);
            q.put(this.m, vector3f4);
            this.g.func_110434_K().func_110577_a(b);
            this.k.func_78088_a((Entity)Minecraft.func_71410_x().field_71439_g, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GlStateManager.func_179121_F();
            if (this.r != null) {
                this.d();
            }
            this.g.func_110434_K().func_110577_a(new y_0().b(null));
            bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        }
        super.renderRecursively(bufferBuilder, geoBone, f2, f3, f4, f5);
    }

    void d() {
        block7: {
            ArrayList<Integer> arrayList;
            block6: {
                arrayList = new ArrayList<Integer>();
                ArrayList<Vec3d> arrayList2 = new ArrayList<Vec3d>();
                for (Vector4d vector4d : ca_0.aM) {
                    arrayList.add((int)vector4d.getW());
                    arrayList2.add(new Vec3d(vector4d.getX(), vector4d.getY(), vector4d.getZ()));
                }
                try {
                    if (arrayList.size() == 0) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bs_0.a(runtimeException);
                }
                try {
                    if (!i) break block6;
                    this.a(arrayList, arrayList2);
                    break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw bs_0.a(runtimeException);
                }
            }
            this.a(arrayList);
        }
    }

    void a(List<Integer> list, List<Vec3d> list2) {
        for (int j = 0; j < list.size(); ++j) {
            float f2 = b1.a(this.r.field_70758_at, this.r.field_70759_as, this.g.func_184121_ak());
            float f3 = b1.a(this.r.field_70127_C, this.r.field_70125_A, this.g.func_184121_ak());
            Vec3d vec3d = b1.a(new Vec3d(this.r.field_70169_q, this.r.field_70167_r + (double)this.r.func_70047_e(), this.r.field_70166_s), this.r.func_174791_d().func_72441_c(0.0, (double)this.r.func_70047_e(), 0.0), (double)this.g.func_184121_ak());
            Vec3d vec3d2 = vec3d.func_178788_d(list2.get(j));
            vec3d2 = b1.a(vec3d2, -f3, f2);
            double d2 = Math.abs(vec3d2.field_72450_a) + Math.abs(vec3d2.field_72449_c) + Math.abs(vec3d2.field_72448_b);
            double d3 = -vec3d2.field_72450_a / d2;
            double d4 = -vec3d2.field_72448_b / d2;
            double d5 = vec3d2.field_72449_c / d2;
            d3 = this.a(d3);
            d4 = this.a(d4);
            d5 = this.a(d5);
            this.b(list.get(j), (float)(d3 *= (double)1.3f), (float)(d4 *= (double)1.3f), (float)(d5 *= (double)1.3f));
        }
    }

    void a(List<Integer> list) {
        float f2 = 1.0f / (float)list.size();
        float f3 = 0.0f;
        for (int j = 0; j < list.size(); ++j) {
            this.a(list.get(j), 1.0f - (f3 += f2), 0.0f + f3, (float)b1.a((double)0.8f, (double)1.2f, (double)j / (double)list.size()));
        }
    }

    double a(double d2) {
        return d2 * Math.sqrt(1.0 - d2 * d2 / 2.0);
    }

    double c() {
        return (double)0.175f + 0.025 * Math.sin(0.005 * this.e) + 0.025;
    }

    void a(int n, float f2, float f3, float f4) {
        this.a(new ItemStack(Blocks.field_150325_L, 1, n), f2, f3, f4);
    }

    void b(int n, float f2, float f3, float f4) {
        this.b(new ItemStack(Blocks.field_150325_L, 1, n), f2, f3, f4);
    }

    void b(ItemStack itemStack, float f2, float f3, float f4) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)0.0, (double)(1.5 + 0.001 * Math.sin(0.005 * this.e) + 0.001), (double)0.0);
        GlStateManager.func_179152_a((float)0.04f, (float)0.04f, (float)0.04f);
        GlStateManager.func_179109_b((float)(f2 * 6.0f), (float)(f3 * 6.0f), (float)(f4 * 6.0f));
        this.g.func_175597_ag().func_178099_a((EntityLivingBase)Minecraft.func_71410_x().field_71439_g, itemStack, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }

    void a(ItemStack itemStack, float f2, float f3, float f4) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)0.0, (double)(1.5 + 0.001 * Math.sin(0.005 * this.e) + 0.001), (double)0.0);
        GlStateManager.func_179152_a((float)0.04f, (float)0.04f, (float)0.04f);
        GlStateManager.func_179114_b((float)((float)(this.e * 8.0 * (double)f4)), (float)0.0f, (float)f2, (float)f3);
        GlStateManager.func_179109_b((float)6.0f, (float)0.0f, (float)0.0f);
        this.g.func_175597_ag().func_178099_a((EntityLivingBase)Minecraft.func_71410_x().field_71439_g, itemStack, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

