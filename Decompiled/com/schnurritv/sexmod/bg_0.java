/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  javax.vecmath.Vector4f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bP;
import com.schnurritv.sexmod.bc;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.c6;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.cU;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.w_0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.vecmath.Vector4f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Renamed from com.schnurritv.sexmod.bG
 */
public class bg_0
extends bP<ct> {
    static final Vec3i M = new Vec3i(255, 255, 255);
    static final float P = -420.69f;
    static final float B = 8.0f;
    static final float Q = 3.0f;
    static final Vec3d D = new Vec3d(10.0, -20.0, -10.0);
    static final float C = 0.1f;
    static final HashSet<String> H = new HashSet<String>(Arrays.asList("meatTorso", "meatCheekR", "meatCheekL", "meatFootR", "meatFootL", "meatShinR", "meatShinL", "meatLegL", "meatLegR", "nippleR", "nippleL", "preggy", "shoeL", "shoeR", "frontAndInside", "Lside", "Rside", "cheekR", "cheekL", "fuckhole", "head", "nose", "neck", "armL", "lowerArmL", "armR", "lowerArmR", "torso", "LegL", "LegR", "shinL", "shinR"));
    static final HashSet<String> y = new HashSet<String>(Arrays.asList("lashR", "lashL", "closedR", "closedL", "browL", "browR", "closedL", "closedL"));
    static final HashSet<String> A = new HashSet<String>(Arrays.asList("meatLegR", "meatShinR", "meatFootR", "boobR", "boobR1", "boobR2"));
    static Minecraft L;
    float z = 0.0f;
    boolean K = false;
    boolean R = false;
    float J = 0.0f;
    float G = 0.0f;
    float O = 0.0f;
    float E = 0.0f;
    float N = 0.0f;
    float F = 0.0f;
    float I = 0.0f;
    float S = 0.0f;

    public bg_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel, d2);
        L = Minecraft.func_71410_x();
    }

    @Override
    protected ResourceLocation a(ct ct2) throws IOException {
        ResourceLocation resourceLocation;
        block10: {
            UUID uUID;
            block9: {
                uUID = ct2.r();
                if (uUID == null) {
                    uUID = ct2.a();
                }
                try {
                    if (!(ct2.field_70170_p instanceof b) && uUID != null) break block9;
                }
                catch (IOException iOException) {
                    throw bg_0.a(iOException);
                }
                resourceLocation = (ResourceLocation)f.get(L.func_110432_I().func_148256_e().getId());
                try {
                    if (resourceLocation == null) {
                        return this.a(L.func_110432_I().func_148256_e().getId(), ct2.field_70170_p);
                    }
                    break block10;
                }
                catch (IOException iOException) {
                    throw bg_0.a(iOException);
                }
            }
            resourceLocation = (ResourceLocation)f.get(uUID);
            try {
                if (resourceLocation == null) {
                    return this.a(uUID, ct2.field_70170_p);
                }
            }
            catch (IOException iOException) {
                throw bg_0.a(iOException);
            }
        }
        return resourceLocation;
    }

    public void b(ct ct2, float f2) {
        L.func_175598_ae().func_188391_a((Entity)ct2, 0.0, 0.0, 0.0, -420.69f, f2, false);
    }

    private void a(float f2) {
        if (L.func_175606_aa() instanceof EntityPlayer) {
            EntityPlayer entityPlayer = (EntityPlayer)L.func_175606_aa();
            float f3 = entityPlayer.field_70140_Q - entityPlayer.field_70141_P;
            float f4 = -(entityPlayer.field_70140_Q + f3 * f2);
            float f5 = entityPlayer.field_71107_bF + (entityPlayer.field_71109_bG - entityPlayer.field_71107_bF) * f2;
            float f6 = MathHelper.func_76126_a((float)(f4 * (float)Math.PI)) * f5 * 0.5f;
            GlStateManager.func_179137_b((double)(Math.cos((double)bg_0.L.field_71439_g.field_70177_z * (Math.PI / 180)) * (double)f6), (double)Math.abs(MathHelper.func_76134_b((float)(f4 * (float)Math.PI)) * f5), (double)(Math.sin((double)bg_0.L.field_71439_g.field_70177_z * (Math.PI / 180)) * (double)f6));
        }
    }

    @Override
    public void a(GeoModel geoModel, ct ct2, float f2, float f3, float f4, float f5, float f6) {
        super.a(geoModel, ct2, f2, f3, f4, f5, ct2.Q);
    }

    public void func_76979_b(Entity entity, double d2, double d3, double d4, float f2, float f3) {
        block7: {
            try {
                if (!(entity instanceof ct)) {
                    super.func_76979_b(entity, d2, d3, d4, f2, f3);
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
            ct ct2 = (ct)entity;
            try {
                try {
                    if (ct2.D() != bj_0.PICK_UP && ct2.D() != bj_0.SHOULDER_IDLE) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        super.func_76979_b(entity, d2, d3, d4, f2, f3);
    }

    Vec3d a(World world, ct ct2, UUID uUID, double d2, double d3, double d4) {
        try {
            if (world == null) {
                return new Vec3d(d2, d3, d4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        try {
            if (uUID == null) {
                return new Vec3d(d2, d3, d4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        try {
            if (ct2 == null) {
                return new Vec3d(d2, d3, d4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = world.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return new Vec3d(d2, d3, d4);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        Vec3d vec3d = entityPlayer.func_174791_d();
        Vec3d vec3d2 = bg_0.L.field_71439_g.func_174791_d();
        ct2.field_70760_ar = entityPlayer.field_70758_at;
        ct2.field_70761_aq = entityPlayer.field_70759_as;
        ct2.b(bj_0.START_THROWING);
        return vec3d.func_178788_d(vec3d2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void a(ct var1_1, double var2_2, double var4_3, double var6_4, float var8_5, float var9_6) {
        block78: {
            block77: {
                block74: {
                    block68: {
                        block72: {
                            block73: {
                                block69: {
                                    block70: {
                                        block66: {
                                            block67: {
                                                block65: {
                                                    block64: {
                                                        block63: {
                                                            block62: {
                                                                try {
                                                                    try {
                                                                        this.g = var1_1;
                                                                        v0 = this;
                                                                        if (-420.69f != var8_5 || var1_1.D() != bj_0.SHOULDER_IDLE) break block62;
                                                                    }
                                                                    catch (RuntimeException v1) {
                                                                        throw bg_0.a(v1);
                                                                    }
                                                                    v2 = true;
                                                                    break block63;
                                                                }
                                                                catch (RuntimeException v3) {
                                                                    throw bg_0.a(v3);
                                                                }
                                                            }
                                                            v2 = false;
                                                        }
                                                        try {
                                                            try {
                                                                v0.K = v2;
                                                                v4 = this;
                                                                if (-420.69f != var8_5 || var1_1.D() != bj_0.PICK_UP) break block64;
                                                            }
                                                            catch (RuntimeException v5) {
                                                                throw bg_0.a(v5);
                                                            }
                                                            v6 = true;
                                                            break block65;
                                                        }
                                                        catch (RuntimeException v7) {
                                                            throw bg_0.a(v7);
                                                        }
                                                    }
                                                    v6 = false;
                                                }
                                                v4.R = v6;
                                                this.G = var1_1.field_70170_p.func_175721_c(var1_1.func_180425_c(), true);
                                                this.z = var9_6;
                                                this.J = var8_5;
                                                var10_7 = var1_1.D();
                                                var11_8 = var1_1.a();
                                                if (var1_1.aB) {
                                                    var12_9 = this.a(var1_1.field_70170_p, var1_1, var11_8, var2_2, var4_3, var6_4);
                                                    var2_2 = var12_9.field_72450_a;
                                                    var4_3 = var12_9.field_72448_b;
                                                    var6_4 = var12_9.field_72449_c;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var10_7 != bj_0.THROWN && var10_7 != bj_0.START_THROWING) break block66;
                                                                }
                                                                catch (RuntimeException v8) {
                                                                    throw bg_0.a(v8);
                                                                }
                                                                if (bg_0.L.field_71474_y.field_74320_O != 0) break block67;
                                                            }
                                                            catch (RuntimeException v9) {
                                                                throw bg_0.a(v9);
                                                            }
                                                            if (var8_5 != -420.69f) break block67;
                                                        }
                                                        catch (RuntimeException v10) {
                                                            throw bg_0.a(v10);
                                                        }
                                                        if (var1_1.aB) break block67;
                                                    }
                                                    catch (RuntimeException v11) {
                                                        throw bg_0.a(v11);
                                                    }
                                                    return;
                                                }
                                                catch (RuntimeException v12) {
                                                    throw bg_0.a(v12);
                                                }
                                            }
                                            if (!var1_1.aB) {
                                                var1_1.field_70760_ar = var12_10 = var1_1.d().floatValue();
                                                var1_1.field_70761_aq = var12_10;
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (!bg_0.a(var1_1, var10_7)) break block68;
                                                    if (!bg_0.L.field_71439_g.getPersistentID().equals(var11_8)) break block69;
                                                }
                                                catch (RuntimeException v13) {
                                                    throw bg_0.a(v13);
                                                }
                                                if (-420.69f == var8_5) break block70;
                                            }
                                            catch (RuntimeException v14) {
                                                throw bg_0.a(v14);
                                            }
                                            return;
                                        }
                                        catch (RuntimeException v15) {
                                            throw bg_0.a(v15);
                                        }
                                    }
                                    var1_1.field_70761_aq = bg_0.L.field_71439_g.field_70177_z + 180.0f;
                                    var1_1.field_70760_ar = bg_0.L.field_71439_g.field_70177_z + 180.0f;
                                    var12_11 = bg_0.L.field_71439_g.func_70040_Z();
                                    GlStateManager.func_179094_E();
                                    GlStateManager.func_179137_b((double)var12_11.field_72450_a, (double)(var12_11.field_72448_b + (double)bg_0.L.field_71439_g.func_70047_e()), (double)var12_11.field_72449_c);
                                    var13_17 = ct.a(new Vec3d((double)(-Math.abs(bg_0.L.field_71439_g.field_70125_A)), 0.0, 0.0), bg_0.L.field_71439_g.field_70177_z);
                                    GlStateManager.func_179114_b((float)bg_0.L.field_71439_g.field_70125_A, (float)((float)var13_17.field_72450_a), (float)0.0f, (float)((float)var13_17.field_72449_c));
                                    var2_2 = 0.0;
                                    var4_3 = 0.0;
                                    var6_4 = 0.0;
                                    break block77;
                                }
                                try {
                                    try {
                                        block71: {
                                            try {
                                                try {
                                                    if (!var1_1.aB || var11_8 == null) break block71;
                                                }
                                                catch (RuntimeException v16) {
                                                    throw bg_0.a(v16);
                                                }
                                                if (!bg_0.L.field_71439_g.getPersistentID().equals(var11_8)) break block72;
                                            }
                                            catch (RuntimeException v17) {
                                                throw bg_0.a(v17);
                                            }
                                        }
                                        if (var11_8 == null) break block73;
                                    }
                                    catch (RuntimeException v18) {
                                        throw bg_0.a(v18);
                                    }
                                    if (bg_0.L.field_71439_g.getPersistentID().equals(var11_8)) break block73;
                                }
                                catch (RuntimeException v19) {
                                    throw bg_0.a(v19);
                                }
                                var12_12 = var1_1.field_70170_p.func_152378_a(var11_8);
                                try {
                                    if (var12_12 == null) ** GOTO lbl131
                                    var1_1.field_70761_aq = var12_12.field_70177_z;
                                    var1_1.field_70760_ar = var12_12.field_70177_z;
                                }
                                catch (RuntimeException v20) {
                                    throw bg_0.a(v20);
                                }
                            }
                            var1_1.field_70761_aq = bg_0.L.field_71439_g.field_70177_z;
                            var1_1.field_70760_ar = bg_0.L.field_71439_g.field_70177_z;
                        }
                        var12_13 = this.a(var1_1, var9_6);
                        var2_2 = var12_13.field_72450_a;
                        var4_3 = var12_13.field_72448_b;
                        var6_4 = var12_13.field_72449_c;
                        break block77;
                    }
                    if (this.K) {
                        this.a(var9_6);
                        var12_14 = new Vec3d((double)b1.a(-0.1f, 0.2f, bg_0.L.field_71474_y.field_74334_X / 110.0f), 0.0, 0.0);
                        var12_14 = ct.a(var12_14, bg_0.L.field_71439_g.field_70177_z);
                        var2_2 = var12_14.field_72450_a;
                        var4_3 = var12_14.field_72448_b;
                        var6_4 = var12_14.field_72449_c;
                        var1_1.field_70761_aq = bg_0.L.field_71439_g.field_70177_z;
                        var1_1.field_70760_ar = bg_0.L.field_71439_g.field_70126_B;
                        if (bg_0.L.field_71439_g.func_70093_af()) {
                            var4_3 -= 0.075;
                        }
                    } else {
                        block76: {
                            block75: {
                                try {
                                    try {
                                        if (var10_7 != bj_0.SHOULDER_IDLE) break block74;
                                        if (var11_8 != null) break block75;
                                    }
                                    catch (RuntimeException v21) {
                                        throw bg_0.a(v21);
                                    }
                                    return;
                                }
                                catch (RuntimeException v22) {
                                    throw bg_0.a(v22);
                                }
                            }
                            try {
                                try {
                                    if (!bg_0.L.field_71439_g.getPersistentID().equals(var11_8) || bg_0.L.field_71474_y.field_74320_O != 0) break block76;
                                }
                                catch (RuntimeException v23) {
                                    throw bg_0.a(v23);
                                }
                                return;
                            }
                            catch (RuntimeException v24) {
                                throw bg_0.a(v24);
                            }
                        }
                        var12_15 = var1_1.field_70170_p.func_152378_a(var11_8);
                        try {
                            if (var12_15 == null) {
                                return;
                            }
                        }
                        catch (RuntimeException v25) {
                            throw bg_0.a(v25);
                        }
                        var13_18 = this.a(var12_15, var9_6);
                        var2_2 = var13_18.x;
                        var4_3 = var13_18.y;
                        var6_4 = var13_18.z;
                        var1_1.field_70761_aq = var13_18.w;
                        if (var12_15.func_70093_af()) {
                            var4_3 -= 0.32;
                        }
                    }
                    break block77;
                }
                try {
                    if (var10_7 != bj_0.PICK_UP || var11_8 == null) break block77;
                }
                catch (RuntimeException v26) {
                    throw bg_0.a(v26);
                }
                var12_16 = var1_1.field_70170_p.func_152378_a(var11_8);
                try {
                    if (var12_16 != null) {
                        var1_1.field_70760_ar = var12_16.field_70758_at;
                        var1_1.field_70761_aq = var12_16.field_70759_as;
                    }
                }
                catch (RuntimeException v27) {
                    throw bg_0.a(v27);
                }
            }
            try {
                try {
                    try {
                        super.a(var1_1, var2_2, var4_3, var6_4, var8_5, var9_6);
                        if (!bg_0.a(var1_1, var10_7) || bg_0.L.field_71474_y.field_74320_O != 0) break block78;
                    }
                    catch (RuntimeException v28) {
                        throw bg_0.a(v28);
                    }
                    if (!bg_0.L.field_71439_g.getPersistentID().equals(var11_8)) break block78;
                }
                catch (RuntimeException v29) {
                    throw bg_0.a(v29);
                }
                GlStateManager.func_179121_F();
            }
            catch (RuntimeException v30) {
                throw bg_0.a(v30);
            }
        }
    }

    public static boolean a(ct ct2, bj_0 bj_02) {
        block16: {
            block15: {
                try {
                    try {
                        if (bj_02 != bj_0.START_THROWING || ct2.aB) break block15;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bg_0.a(runtimeException);
                    }
                    return false;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
            }
            try {
                block17: {
                    try {
                        try {
                            if (bg_0.L.field_71474_y.field_74320_O == 0) break block16;
                            if (bj_02 == bj_0.START_THROWING) break block17;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bg_0.a(runtimeException);
                        }
                        if (bj_02 != bj_0.PICK_UP) break block16;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bg_0.a(runtimeException);
                    }
                }
                return false;
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        try {
            switch (bj_02) {
                case PICK_UP: 
                case CATCH: 
                case CATCH_BJ: 
                case CATCH_BJ_IDLE: 
                case START_THROWING: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
    }

    Vec3d a(ct ct2, float f2) {
        UUID uUID = ct2.a();
        try {
            if (uUID == null) {
                return Vec3d.field_186680_a;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = ct2.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return Vec3d.field_186680_a;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        Vec3d vec3d = b1.a(new Vec3d(entityPlayer.field_70169_q, entityPlayer.field_70167_r, entityPlayer.field_70166_s), entityPlayer.func_174791_d(), (double)f2);
        Vec3d vec3d2 = b1.a(new Vec3d(bg_0.L.field_71439_g.field_70169_q, bg_0.L.field_71439_g.field_70167_r, bg_0.L.field_71439_g.field_70166_s), bg_0.L.field_71439_g.func_174791_d(), (double)f2);
        return vec3d.func_178788_d(vec3d2);
    }

    Vector4f a(EntityPlayer entityPlayer, float f2) {
        EntityPlayerSP entityPlayerSP = bg_0.L.field_71439_g;
        float f3 = b1.a(entityPlayer.field_70760_ar, entityPlayer.field_70761_aq, f2);
        Vec3d vec3d = b1.a(new Vec3d(entityPlayer.field_70142_S, entityPlayer.field_70137_T, entityPlayer.field_70136_U), entityPlayer.func_174791_d(), (double)f2);
        Vec3d vec3d2 = b1.a(new Vec3d(entityPlayerSP.field_70142_S, entityPlayerSP.field_70137_T, entityPlayerSP.field_70136_U), entityPlayerSP.func_174791_d(), (double)f2);
        Vec3d vec3d3 = vec3d.func_178788_d(vec3d2);
        return new Vector4f((float)vec3d3.field_72450_a, (float)vec3d3.field_72448_b, (float)vec3d3.field_72449_c, f3);
    }

    @Override
    protected Vec3i a(String string) {
        String[] stringArray;
        block24: {
            block23: {
                stringArray = cC.a(this.g);
                try {
                    if (stringArray.length < 8) {
                        return w;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                try {
                    if (string.contains("band")) {
                        return M;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                try {
                    try {
                        if (!string.contains("eyeColor") && !string.contains("eyeColor2")) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bg_0.a(runtimeException);
                    }
                    return bg_0.b(stringArray[8]);
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
            }
            try {
                try {
                    if (!string.contains("variant") && !string.contains("boob")) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return bg_0.c(stringArray[7]);
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        try {
            if (string.contains("hair")) {
                return bg_0.d(stringArray[6]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        try {
            if (H.contains(string)) {
                return bg_0.c(stringArray[7]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        try {
            if (y.contains(string)) {
                return bg_0.d(stringArray[6]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        return w;
    }

    public static Vec3i b(String string) {
        return w_0.values()[Integer.parseInt(string)].a();
    }

    public static Vec3i c(String string) {
        return bc.values()[Integer.parseInt(string)].a();
    }

    public static Vec3i d(String string) {
        return c6.values()[Integer.parseInt(string)].a();
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void a(BufferBuilder var1_1, String var2_2, GeoBone var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 5[SWITCH]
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

    public static void a(bi bi2, GeoBone geoBone, String string) {
        block10: {
            block9: {
                try {
                    if (!bi2.j) break block9;
                    geoBone.setHidden(true);
                    break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
            }
            if (bi2 instanceof ct) {
                boolean bl2;
                GeoBone geoBone2;
                int n = Integer.parseInt(string);
                try {
                    geoBone2 = geoBone;
                    bl2 = n == 0;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                geoBone2.setHidden(bl2);
            } else {
                try {
                    if (bi2 instanceof cU) {
                        geoBone.setHidden(((ItemStack)bi2.func_184212_Q().func_187225_a(bs.G)).func_190926_b());
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
            }
        }
    }

    void a(GeoBone geoBone, float f2, float f3) {
        try {
            if (L.func_147113_T()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        try {
            if (!this.K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        geoBone.setRotationX(geoBone.getRotationX() + b1.b(b1.b(this.S, -f2, f2)));
        geoBone.setRotationZ(geoBone.getRotationZ() + b1.b(b1.b(this.I, -f3, f3)));
    }

    void a(GeoBone geoBone) {
        block13: {
            try {
                try {
                    if (this.J == -420.69f && ((ct)this.g).D() == bj_0.SHOULDER_IDLE) break block13;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        UUID uUID = ((ct)this.g).a();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        EntityPlayer entityPlayer = ((ct)this.g).field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        float f2 = -bg_0.L.func_175598_ae().field_78732_j;
        try {
            geoBone.setPivotY(8.0f);
            if (L.func_147113_T()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        geoBone.setRotationX(geoBone.getRotationX() + b1.b(f2));
    }

    public static void a(GeoBone geoBone, String string) {
        int n = Integer.parseInt(string);
        bg_0.a(geoBone, n);
    }

    static HashSet<Integer> b(int n, String string) {
        int n2;
        int n3 = n - 1;
        ArrayList<HashSet<Integer>> arrayList = bg_0.a(n3);
        for (n2 = Integer.parseInt(string); n2 >= arrayList.size(); n2 -= arrayList.size()) {
        }
        return arrayList.get(n2);
    }

    static ArrayList<HashSet<Integer>> a(int n) {
        ArrayList<HashSet<Integer>> arrayList = new ArrayList<HashSet<Integer>>();
        bg_0.a(0, new HashSet<Integer>(), n, arrayList);
        return arrayList;
    }

    static void a(int n, HashSet<Integer> hashSet, int n2, ArrayList<HashSet<Integer>> arrayList) {
        try {
            if (n > n2) {
                arrayList.add(hashSet);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        HashSet<Integer> hashSet2 = new HashSet<Integer>(hashSet);
        bg_0.a(n + 1, hashSet, n2, arrayList);
        hashSet2.add(n);
        bg_0.a(n + 1, hashSet2, n2, arrayList);
    }

    static HashSet<Integer> a(int n, String string) {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        int n2 = Integer.parseInt(string);
        n2 = (int)(0.01f * (float)n2 * (float)n2);
        int n3 = Math.round((float)n2 / 100.0f * (float)n);
        Random random = new Random(n2);
        for (int j = 0; j < n3; ++j) {
            int n4 = random.nextInt(n);
            try {
                if (!hashSet.contains(n4)) {
                    hashSet.add(n4);
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
            --j;
        }
        return hashSet;
    }

    static void a(GeoBone geoBone2, String string, String string2, String string3) {
        GeoBone geoBone3 = bg_0.a(geoBone2, Integer.parseInt(string));
        GeoBone geoBone4 = bg_0.a(geoBone3, Integer.parseInt(string2));
        List<GeoBone> list = geoBone4.childBones;
        int n2 = list.size();
        HashSet<Integer> hashSet = bg_0.b(n2, string3);
        geoBone4.childBones.forEach(geoBone -> geoBone.setHidden(true));
        hashSet.forEach(n -> bg_0.b(geoBone4, n));
    }

    @Override
    protected Vec3i a(Vec3i vec3i) {
        block4: {
            try {
                try {
                    if (this.K || this.R) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return vec3i;
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        float f2 = b1.b(this.G, 2.0f, 15.0f) / 15.0f;
        return new Vec3i((double)((float)vec3i.func_177958_n() * f2), (double)((float)vec3i.func_177956_o() * f2), (double)((float)vec3i.func_177952_p() * f2));
    }

    @Override
    protected ItemStack a(@Nullable ItemStack itemStack) {
        block4: {
            bj_0 bj_02 = ((ct)this.g).D();
            try {
                try {
                    if (bj_02 != bj_0.RUN && bj_02 != bj_0.CATCH) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return (ItemStack)((ct)this.g).func_184212_Q().func_187225_a(ct.aa);
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        return itemStack;
    }

    @Override
    protected HashSet<String> b() {
        return new HashSet<String>(this){
            final /* synthetic */ bg_0 this$0;
            {
                this.this$0 = bg_02;
                this.add("boobs");
                this.add("booty");
                this.add("vagina");
                this.add("fuckhole");
                this.add("preggy");
                this.add("LegL");
                this.add("LegR");
                this.add("cheekR");
                this.add("cheekL");
            }
        };
    }

    @Override
    protected float b() {
        try {
            if (((ct)this.g).D() == bj_0.CATCH) {
                return 0.5f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        return 1.0f;
    }

    @Override
    protected Vec3d a(ItemStack itemStack) {
        block7: {
            try {
                if (itemStack == null) {
                    return Vec3d.field_186680_a;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
            try {
                try {
                    if (!(itemStack.func_77973_b() instanceof ItemBlock) && itemStack.func_77976_d() != 1) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return super.a(itemStack);
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        return new Vec3d(180.0, 0.0, 0.0);
    }

    @Override
    public void a(BufferBuilder bufferBuilder, GeoCube geoCube, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        block7: {
            try {
                try {
                    if (!this.K || A.contains(geoBone.getName())) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw bg_0.a(runtimeException);
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw bg_0.a(runtimeException);
            }
        }
        try {
            if (this.e.contains(geoBone.getName())) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bg_0.a(runtimeException);
        }
        this.v = geoBone;
        super.a(bufferBuilder, geoCube, geoBone, f2, f3, f4, f5, d2);
    }

    private static Exception a(Exception exception) {
        return exception;
    }
}

