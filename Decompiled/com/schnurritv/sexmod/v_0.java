/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemFishingRod
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.n_0;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/*
 * Renamed from com.schnurritv.sexmod.V
 */
public class v_0
extends Render<n_0> {
    static final double d = 0.1896224320030116;
    static final double c = -0.5;
    static final double b = 0.08742380916962415;
    private static final ResourceLocation a = new ResourceLocation("textures/particle/particles.png");

    public v_0(RenderManager renderManager) {
        super(renderManager);
    }

    public void a(n_0 n_02, double d2, double d3, double d4, float f2, float f3) {
        double d5;
        int n2;
        int n3;
        Vec3d vec3d;
        BufferBuilder bufferBuilder;
        c9 c92;
        block28: {
            c92 = n_02.c();
            try {
                block27: {
                    try {
                        try {
                            if (c92 == null || this.field_188301_f) break block27;
                        }
                        catch (RuntimeException runtimeException) {
                            throw v_0.a(runtimeException);
                        }
                        if (c92.am != 1.0f) break block28;
                    }
                    catch (RuntimeException runtimeException) {
                        throw v_0.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw v_0.a(runtimeException);
            }
        }
        c92.W = n_02;
        ItemStack itemStack = (ItemStack)c92.func_184212_Q().func_187225_a(c9.ah);
        if (!itemStack.func_77973_b().equals(Items.field_190931_a)) {
            float f4 = Minecraft.func_175610_ah();
            if (f4 == 0.0f) {
                f4 = 0.1f;
            }
            c92.am += 60.0f / f4 * 0.01666f * 2.0f;
            c92.am = Math.min(1.0f, c92.am);
            bufferBuilder = Minecraft.func_71410_x().field_71439_g;
            Vec3d vec3d2 = b1.a(new Vec3d(bufferBuilder.field_70142_S, bufferBuilder.field_70137_T, bufferBuilder.field_70136_U), bufferBuilder.func_174791_d(), (double)f3);
            vec3d = new Vec3d(d2, d3, d4);
            Vec3d vec3d3 = b1.a(new Vec3d(c92.field_70142_S, c92.field_70137_T + 0.875, c92.field_70136_U), c92.func_174791_d().func_72441_c(0.0, 0.875, 0.0), (double)f3);
            vec3d3 = vec3d3.func_178788_d(vec3d2);
            vec3d = b1.a(vec3d, vec3d3, (double)c92.am);
            d2 = vec3d.field_72450_a;
            d3 = vec3d.field_72448_b;
            d4 = vec3d.field_72449_c;
        } else {
            c92.am = 0.0f;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)d2), (float)((float)d3), (float)((float)d4));
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
        this.func_180548_c(n_02);
        Tessellator tessellator = Tessellator.func_178181_a();
        bufferBuilder = tessellator.func_178180_c();
        try {
            GlStateManager.func_179114_b((float)(180.0f - this.field_76990_c.field_78735_i), (float)0.0f, (float)1.0f, (float)0.0f);
            n3 = this.field_76990_c.field_78733_k.field_74320_O == 2 ? -1 : 1;
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        try {
            GlStateManager.func_179114_b((float)((float)n3 * -this.field_76990_c.field_78732_j), (float)1.0f, (float)0.0f, (float)0.0f);
            if (this.field_188301_f) {
                GlStateManager.func_179142_g();
                GlStateManager.func_187431_e((int)this.func_188298_c(n_02));
            }
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        try {
            if (!itemStack.func_77973_b().equals(Items.field_190931_a)) {
                GlStateManager.func_179152_a((float)2.0f, (float)2.0f, (float)2.0f);
                GlStateManager.func_179109_b((float)0.0f, (float)-0.2f, (float)0.0f);
                Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)c92, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
                GlStateManager.func_179109_b((float)0.0f, (float)0.2f, (float)0.0f);
                GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
            }
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        try {
            this.func_180548_c(n_02);
            bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181710_j);
            bufferBuilder.func_181662_b(-0.5, -0.5, 0.0).func_187315_a(0.0625, 0.1875).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            bufferBuilder.func_181662_b(0.5, -0.5, 0.0).func_187315_a(0.125, 0.1875).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            bufferBuilder.func_181662_b(0.5, 0.5, 0.0).func_187315_a(0.125, 0.125).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            bufferBuilder.func_181662_b(-0.5, 0.5, 0.0).func_187315_a(0.0625, 0.125).func_181663_c(0.0f, 1.0f, 0.0f).func_181675_d();
            tessellator.func_78381_a();
            if (this.field_188301_f) {
                GlStateManager.func_187417_n();
                GlStateManager.func_179119_h();
            }
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        try {
            GlStateManager.func_179101_C();
            GlStateManager.func_179121_F();
            n2 = c92.func_184591_cq() == EnumHandSide.RIGHT ? 1 : -1;
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        int n4 = n2;
        vec3d = c92.func_184614_ca();
        if (!(vec3d.func_77973_b() instanceof ItemFishingRod)) {
            n4 = -n4;
        }
        c92.field_70177_z = c92.d().floatValue();
        c92.field_70761_aq = c92.d().floatValue();
        c92.field_70165_t = c92.o().field_72450_a;
        c92.field_70163_u = c92.o().field_72448_b;
        c92.field_70161_v = c92.o().field_72449_c;
        c92.field_70169_q = c92.o().field_72450_a;
        c92.field_70167_r = c92.o().field_72448_b;
        c92.field_70166_s = c92.o().field_72449_c;
        float f5 = (c92.field_70760_ar + (c92.field_70761_aq - c92.field_70760_ar) * f3) * ((float)Math.PI / 180);
        double d6 = MathHelper.func_76126_a((float)f5);
        double d7 = MathHelper.func_76134_b((float)f5);
        double d8 = (double)n4 * 0.35;
        double d9 = c92.field_70169_q + (c92.field_70165_t - c92.field_70169_q) * (double)f3 - d7 * d8 - d6 * 0.8;
        double d10 = c92.field_70167_r + (double)c92.func_70047_e() + (c92.field_70163_u - c92.field_70167_r) * (double)f3 - 0.45;
        double d11 = c92.field_70166_s + (c92.field_70161_v - c92.field_70166_s) * (double)f3 - d6 * d8 + d7 * 0.8;
        try {
            d5 = c92.func_70093_af() ? -0.1875 : 0.0;
        }
        catch (RuntimeException runtimeException) {
            throw v_0.a(runtimeException);
        }
        double d12 = d5;
        double d13 = n_02.field_70169_q + (n_02.field_70165_t - n_02.field_70169_q) * (double)f3 - Math.sin((double)(c92.d().floatValue() + 90.0f) * (Math.PI / 180)) * 0.1896224320030116 - Math.sin((double)c92.d().floatValue() * (Math.PI / 180)) * 0.08742380916962415;
        double d14 = n_02.field_70167_r + (n_02.field_70163_u - n_02.field_70167_r) * (double)f3 + 0.25 + -0.5;
        double d15 = n_02.field_70166_s + (n_02.field_70161_v - n_02.field_70166_s) * (double)f3 + Math.cos((double)(c92.d().floatValue() + 90.0f) * (Math.PI / 180)) * 0.1896224320030116 + Math.cos((double)c92.d().floatValue() * (Math.PI / 180)) * 0.08742380916962415;
        double d16 = (float)(d9 - d13);
        double d17 = (double)((float)(d10 - d14)) + d12;
        double d18 = (float)(d11 - d15);
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        if (itemStack.func_77973_b().equals(Items.field_190931_a)) {
            bufferBuilder.func_181668_a(3, DefaultVertexFormats.field_181706_f);
            for (int j = 0; j <= 16; ++j) {
                float f6 = (float)j / 16.0f;
                bufferBuilder.func_181662_b(d2 + d16 * (double)f6, d3 + d17 * (double)(f6 * f6 + f6) * 0.5 + 0.25, d4 + d18 * (double)f6).func_181669_b(0, 0, 0, 255).func_181675_d();
            }
            tessellator.func_78381_a();
        }
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
        super.func_76986_a((Entity)n_02, d2, d3, d4, f2, f3);
    }

    @Nullable
    protected ResourceLocation a(n_0 n_02) {
        return a;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

