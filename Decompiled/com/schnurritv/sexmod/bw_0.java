/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  javax.vecmath.Matrix4f
 *  javax.vecmath.Tuple3f
 *  javax.vecmath.Tuple4f
 *  javax.vecmath.Vector3f
 *  javax.vecmath.Vector4f
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityHanging
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  org.lwjgl.opengl.GL11
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.A;
import com.schnurritv.sexmod.a4;
import com.schnurritv.sexmod.ay_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bd_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.k_0;
import com.schnurritv.sexmod.q_0;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import javax.vecmath.Matrix4f;
import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.core.IAnimatableModel;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.core.util.Color;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.geo.render.built.GeoQuad;
import software.bernie.geckolib3.geo.render.built.GeoVertex;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.model.provider.GeoModelProvider;
import software.bernie.geckolib3.model.provider.data.EntityModelData;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;
import software.bernie.geckolib3.renderers.geo.GeoLayerRenderer;
import software.bernie.geckolib3.renderers.geo.RenderHurtColor;
import software.bernie.shadowed.eliotlash.mclib.utils.Interpolations;

/*
 * Renamed from com.schnurritv.sexmod.bW
 */
public class bw_0<T extends bi>
extends GeoEntityRenderer<T> {
    static final float l = 1.5f;
    public static final float h = 0.1f;
    public static final Vec3d k = new Vec3d(0.95, 0.65, 0.85);
    public static final Vec3d m = new Vec3d(0.0, 0.2, 0.3);
    protected double o;
    static boolean p = false;
    protected T g;
    protected Minecraft n;
    protected static HashMap<k_0, HashMap<String, Boolean>> t = new HashMap();
    protected static HashMap<UUID, ResourceLocation> f = new HashMap();
    java.awt.Color r = new java.awt.Color(245, 199, 165);
    java.awt.Color u = new java.awt.Color(245, 157, 169);
    boolean q = false;
    protected HashSet<String> e = new HashSet();
    Vec3d s;
    Integer b = null;
    Integer j = null;
    Integer a = null;
    float d = 0.0f;
    public static BufferBuilder c;
    Matrix4f i = null;
    protected GeoBone v = null;

    public bw_0(RenderManager renderManager, AnimatedGeoModel<T> animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel);
        this.o = d2;
        this.n = Minecraft.func_71410_x();
        this.field_76989_e = 0.2f;
    }

    protected ResourceLocation a(T t) throws IOException {
        ResourceLocation resourceLocation;
        block9: {
            block8: {
                try {
                    if (!(((bi)t).field_70170_p instanceof b) && ((bi)t).r() != null) break block8;
                }
                catch (IOException iOException) {
                    throw bw_0.b(iOException);
                }
                resourceLocation = f.get(this.n.func_110432_I().func_148256_e().getId());
                try {
                    if (resourceLocation == null) {
                        return this.a(this.n.func_110432_I().func_148256_e().getId(), ((bi)t).field_70170_p);
                    }
                    break block9;
                }
                catch (IOException iOException) {
                    throw bw_0.b(iOException);
                }
            }
            resourceLocation = f.get(((bi)t).r());
            try {
                if (resourceLocation == null) {
                    return this.a(((bi)t).r(), ((bi)t).field_70170_p);
                }
            }
            catch (IOException iOException) {
                throw bw_0.b(iOException);
            }
        }
        return resourceLocation;
    }

    protected ResourceLocation a(UUID uUID, World world) throws IOException {
        BufferedImage bufferedImage;
        try {
            bufferedImage = ay_0.a(uUID);
            Graphics graphics = bufferedImage.getGraphics();
            graphics.setColor(this.r);
            graphics.fillRect(0, 0, 4, 3);
            graphics.setColor(this.u);
            graphics.fillRect(4, 0, 3, 3);
        }
        catch (Exception exception) {
            try {
                if (!this.q) {
                    this.q = true;
                }
            }
            catch (Exception exception2) {
                throw bw_0.b(exception2);
            }
            bufferedImage = ImageIO.read(this.n.func_110442_L().func_110536_a(new ResourceLocation("sexmod", "textures/player/steve.png")).func_110527_b());
        }
        f.put(uUID, this.field_76990_c.field_78724_e.func_110578_a("player" + uUID, new DynamicTexture(bufferedImage)));
        return f.get(uUID);
    }

    protected void d() {
    }

    protected void f() {
    }

    float a(World world, Vec3d vec3d, float f2, float f3) {
        RayTraceResult rayTraceResult = this.a(vec3d, vec3d.func_178787_e(b1.a(new Vec3d(0.0, 0.0, -4.0), f2, f3)), world);
        try {
            if (rayTraceResult == null) {
                return 4.0f;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        Vec3d vec3d2 = rayTraceResult.field_72307_f;
        try {
            if (vec3d2 == null) {
                return 4.0f;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        return (float)vec3d.func_72438_d(vec3d2);
    }

    boolean a(T t, EntityPlayer entityPlayer) {
        try {
            if (t instanceof bg) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        World world = ((bi)t).field_70170_p;
        Vec3d vec3d = t.func_174791_d();
        float f2 = ((bi)t).field_70130_N * 1.5f;
        float f3 = ((bi)t).field_70131_O * 1.5f;
        Vec3d vec3d2 = entityPlayer.func_174791_d().func_72441_c(0.0, (double)entityPlayer.func_70047_e(), 0.0);
        int n = this.n.field_71474_y.field_74320_O;
        try {
            if (n != 0) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        if (n > 0) {
            float f4 = entityPlayer.field_70177_z;
            float f5 = entityPlayer.field_70125_A;
            if (n == 2) {
                f5 += 180.0f;
            }
            float f6 = 4.0f;
            Vec3d vec3d3 = vec3d2.func_72441_c((double)(MathHelper.func_76126_a((float)(f4 * ((float)Math.PI / 180))) * MathHelper.func_76134_b((float)(f5 * ((float)Math.PI / 180))) * f6), (double)(MathHelper.func_76126_a((float)(f5 * ((float)Math.PI / 180))) * f6), (double)(-MathHelper.func_76134_b((float)(f4 * ((float)Math.PI / 180))) * MathHelper.func_76134_b((float)(f5 * ((float)Math.PI / 180))) * f6));
            BlockPos blockPos = new BlockPos(vec3d3);
            boolean bl2 = world.func_175623_d(blockPos);
            if (!bl2) {
                vec3d2 = vec3d3;
            } else if (world.func_175623_d(blockPos.func_177982_a(0, 1, 0))) {
                vec3d2 = new Vec3d(vec3d3.field_72450_a, (double)(blockPos.func_177956_o() + 1), vec3d3.field_72449_c);
            }
        }
        Vec3d[] vec3dArray = new Vec3d[]{vec3d.func_72441_c((double)(-f2 / 2.0f), 0.0, (double)(-f2 / 2.0f)), vec3d.func_72441_c((double)(-f2 / 2.0f), 0.0, (double)(f2 / 2.0f)), vec3d.func_72441_c((double)(f2 / 2.0f), 0.0, (double)(-f2 / 2.0f)), vec3d.func_72441_c((double)(f2 / 2.0f), 0.0, (double)(f2 / 2.0f)), vec3d.func_72441_c((double)(-f2 / 2.0f), (double)f3, (double)(-f2 / 2.0f)), vec3d.func_72441_c((double)(-f2 / 2.0f), (double)f3, (double)(f2 / 2.0f)), vec3d.func_72441_c((double)(f2 / 2.0f), (double)f3, (double)(-f2 / 2.0f)), vec3d.func_72441_c((double)(f2 / 2.0f), (double)f3, (double)(f2 / 2.0f))};
        for (Vec3d vec3d3 : vec3dArray) {
            RayTraceResult rayTraceResult = this.a(vec3d2, vec3d3, world);
            try {
                if (rayTraceResult == null) {
                    return true;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            IBlockState iBlockState = world.func_180495_p(rayTraceResult.func_178782_a());
            try {
                if (iBlockState.func_185895_e()) {
                    return true;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            try {
                if (iBlockState.func_177230_c().func_180664_k() == BlockRenderLayer.SOLID) continue;
                return true;
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
        }
        return false;
    }

    HashSet<String> a(Boolean bl2, boolean bl3) {
        HashSet<String> hashSet = bl2 != false ? a4.d() : ((bi)this.g).K();
        HashSet<String> hashSet2 = new HashSet<String>();
        for (String string : hashSet) {
            bk.b b10 = bk.l(string);
            try {
                if (b10 == null) {
                    continue;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            try {
                try {
                    if (!b10.j() && bl3) {
                        continue;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            hashSet2.addAll(b10.b());
        }
        return hashSet2;
    }

    /*
     * Loose catch block
     */
    public void a(GeoModel geoModel, T t, float f2, float f3, float f4, float f5, float f6) {
        block18: {
            GeoBone geoBone;
            BufferBuilder bufferBuilder;
            block19: {
                boolean bl2;
                Boolean bl3;
                bw_0 bw_02;
                block17: {
                    block20: {
                        if (this.n.field_71439_g == null) break block17;
                        if (((bi)t).j) break block17;
                        break block20;
                        catch (IOException iOException) {
                            throw bw_0.b(iOException);
                        }
                    }
                    try {
                        block21: {
                            if (this.a(t, (EntityPlayer)this.n.field_71439_g)) break block17;
                            break block21;
                            catch (IOException iOException) {
                                throw bw_0.b(iOException);
                            }
                        }
                        return;
                    }
                    catch (IOException iOException) {
                        throw bw_0.b(iOException);
                    }
                }
                GlStateManager.func_179091_B();
                this.a(t, f2, f3, f4, f5, f6);
                this.renderLate(t, f2, f3, f4, f5, f6);
                bufferBuilder = Tessellator.func_178181_a().func_178180_c();
                bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
                geoBone = null;
                try {
                    this.func_110776_a(Objects.requireNonNull(this.getEntityTexture(this.g)));
                    this.e.clear();
                    bw_0 bw_03 = this;
                    bw_02 = this;
                    bl3 = ((bi)t).j;
                    bl2 = ((bi)t).L() == 0;
                }
                catch (IOException iOException) {
                    throw bw_0.b(iOException);
                }
                bw_03.e = bw_02.a(bl3, bl2);
                this.d();
                k_0 k_02 = k_0.a(t);
                try {
                    if (bw_0.t.get((Object)k_02) == null) {
                        this.a(((bi)t).N().getModelRendererList(), this.b(), k_02);
                    }
                }
                catch (IOException iOException) {
                    throw bw_0.b(iOException);
                }
                this.s = b1.a(t, f2);
                for (GeoBone geoBone2 : geoModel.topLevelBones) {
                    if (geoBone2.getName().equals("steve")) {
                        geoBone = geoBone2;
                        continue;
                    }
                    this.renderRecursively(bufferBuilder, geoBone2, f3, f4, f5, f6);
                }
                try {
                    Tessellator.func_178181_a().func_78381_a();
                    this.f();
                    if (geoBone == null) break block18;
                    bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
                    Minecraft.func_71410_x().field_71446_o.func_110577_a(this.a(this.g));
                    break block19;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                {
                    catch (IOException iOException) {
                        iOException.printStackTrace();
                    }
                }
            }
            this.renderRecursively(bufferBuilder, geoBone, f3, f4, f5, f6);
            Tessellator.func_178181_a().func_78381_a();
        }
        this.renderAfter(t, f2, f3, f4, f5, f6);
        GlStateManager.func_179101_C();
        GlStateManager.func_179089_o();
    }

    String b(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(string));
            while (true) {
                String string2 = bufferedReader.readLine();
                try {
                    if (string2 == null) break;
                    stringBuilder.append(string2).append("//\n");
                }
                catch (IOException iOException) {
                    throw bw_0.b(iOException);
                }
            }
            bufferedReader.close();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return stringBuilder.toString();
    }

    protected void a(double d2, double d3, double d4) {
        try {
            if (((bi)this.g).j) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        try {
            if (((bi)this.g).D().hideNameTag) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        try {
            if (this.n.func_175598_ae().field_78734_h == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        this.func_147906_a((Entity)this.g, ((bi)this.g).P(), d2, d3 + (double)((bi)this.g).s(), d4, 300);
    }

    public void a(T t, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2;
        float f4;
        float f5;
        float f6;
        T t2;
        AnimationEvent<T> animationEvent;
        AnimationEvent<T> animationEvent2;
        float f7;
        float f8;
        float f9;
        float f10;
        EntityModelData entityModelData;
        block59: {
            block58: {
                block57: {
                    float f11;
                    boolean bl3;
                    block56: {
                        boolean bl4;
                        Vec3d vec3d;
                        block55: {
                            block54: {
                                block48: {
                                    float f12;
                                    EntityDataManager entityDataManager;
                                    block53: {
                                        EntityLiving entityLiving;
                                        EntityPlayer entityPlayer;
                                        block52: {
                                            boolean bl5;
                                            block51: {
                                                block49: {
                                                    try {
                                                        block50: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        this.g = t;
                                                                        if (((bi)this.g).field_70170_p instanceof b) break block48;
                                                                        if (!((bi)this.g).G()) break block49;
                                                                    }
                                                                    catch (IllegalStateException illegalStateException) {
                                                                        throw bw_0.b(illegalStateException);
                                                                    }
                                                                    if (!(this.g instanceof bg)) break block50;
                                                                }
                                                                catch (IllegalStateException illegalStateException) {
                                                                    throw bw_0.b(illegalStateException);
                                                                }
                                                                if (this.n.field_71474_y.field_74320_O == 0) break block49;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                throw bw_0.b(illegalStateException);
                                                            }
                                                        }
                                                        this.a(d2, d3, d4);
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw bw_0.b(illegalStateException);
                                                    }
                                                }
                                                entityDataManager = t.func_184212_Q();
                                                bl5 = false;
                                                if (!((String)entityDataManager.func_187225_a(bi.h)).equals("")) {
                                                    entityPlayer = ((bi)this.g).field_70170_p.func_152378_a(UUID.fromString((String)entityDataManager.func_187225_a(bi.h)));
                                                    try {
                                                        try {
                                                            try {
                                                                if (entityPlayer == null || !entityPlayer.func_184218_aH()) break block51;
                                                            }
                                                            catch (IllegalStateException illegalStateException) {
                                                                throw bw_0.b(illegalStateException);
                                                            }
                                                            if (!(entityPlayer.func_184187_bx() instanceof EntityHorse)) break block51;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw bw_0.b(illegalStateException);
                                                        }
                                                        if (!((EntityHorse)entityPlayer.func_184187_bx()).func_110257_ck()) break block51;
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw bw_0.b(illegalStateException);
                                                    }
                                                    entityLiving = (EntityLiving)entityPlayer.func_184187_bx();
                                                    EntityPlayerSP entityPlayerSP = this.n.field_71439_g;
                                                    vec3d = entityLiving.func_70040_Z();
                                                    Vec3d vec3d2 = b1.a(new Vec3d(entityPlayer.field_70142_S, entityPlayer.field_70137_T, entityPlayer.field_70136_U), entityPlayer.func_174791_d(), (double)f3);
                                                    Vec3d vec3d3 = b1.a(new Vec3d(entityPlayerSP.field_70142_S, entityPlayerSP.field_70137_T, entityPlayerSP.field_70136_U), entityPlayerSP.func_174791_d(), (double)f3);
                                                    vec3d3 = vec3d2.func_178788_d(vec3d3);
                                                    d2 = vec3d3.field_72450_a + vec3d.field_72450_a * -0.5;
                                                    d3 = vec3d3.field_72448_b + (double)0.15f;
                                                    d4 = vec3d3.field_72449_c + vec3d.field_72449_c * -0.5;
                                                    ((bi)t).field_70761_aq = entityLiving.field_70761_aq;
                                                    bl5 = true;
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (bl5 || !((Boolean)entityDataManager.func_187225_a(bi.z)).booleanValue()) break block48;
                                                        }
                                                        catch (IllegalStateException illegalStateException) {
                                                            throw bw_0.b(illegalStateException);
                                                        }
                                                        if (!(t instanceof bg)) break block52;
                                                    }
                                                    catch (IllegalStateException illegalStateException) {
                                                        throw bw_0.b(illegalStateException);
                                                    }
                                                    if (!((bg)t).m()) break block52;
                                                }
                                                catch (IllegalStateException illegalStateException) {
                                                    throw bw_0.b(illegalStateException);
                                                }
                                                if (this.n.field_71474_y.field_74320_O != 0) break block53;
                                            }
                                            catch (IllegalStateException illegalStateException) {
                                                throw bw_0.b(illegalStateException);
                                            }
                                        }
                                        entityPlayer = b1.a(new Vec3d(this.n.field_71439_g.field_70142_S, this.n.field_71439_g.field_70137_T, this.n.field_71439_g.field_70136_U), this.n.field_71439_g.func_174791_d(), (double)f3);
                                        entityLiving = ((bi)this.g).o().func_178788_d((Vec3d)entityPlayer);
                                        d2 = entityLiving.field_72450_a;
                                        d3 = entityLiving.field_72448_b;
                                        d4 = entityLiving.field_72449_c;
                                    }
                                    ((bi)t).field_70177_z = f12 = ((Float)entityDataManager.func_187225_a(bi.l)).floatValue();
                                    ((bi)t).field_70760_ar = f12;
                                    ((bi)t).field_70761_aq = f12;
                                    ((bi)t).field_70758_at = f12;
                                    ((bi)t).field_70759_as = f12;
                                }
                                try {
                                    if (t.func_110167_bD()) {
                                        this.a((bi)t, d2, d3 + this.o, d4, f3);
                                    }
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw bw_0.b(illegalStateException);
                                }
                                try {
                                    try {
                                        GlStateManager.func_179094_E();
                                        GlStateManager.func_179137_b((double)d2, (double)d3, (double)d4);
                                        GL11.glDisable((int)2896);
                                        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)0.5f);
                                        GlStateManager.func_179108_z();
                                        GlStateManager.func_179147_l();
                                        GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                                        if (t.func_184187_bx() == null || !t.func_184187_bx().shouldRiderSit()) break block54;
                                    }
                                    catch (IllegalStateException illegalStateException) {
                                        throw bw_0.b(illegalStateException);
                                    }
                                    bl4 = true;
                                    break block55;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw bw_0.b(illegalStateException);
                                }
                            }
                            bl4 = false;
                        }
                        bl3 = bl4;
                        entityModelData = new EntityModelData();
                        entityModelData.isSitting = bl3;
                        entityModelData.isChild = t.func_70631_g_();
                        f11 = Interpolations.lerpYaw(((bi)t).field_70760_ar, ((bi)t).field_70761_aq, f3);
                        float f13 = Interpolations.lerpYaw(((bi)t).field_70758_at, ((bi)t).field_70759_as, f3);
                        f10 = f13 - f11;
                        try {
                            if (!bl3 || !(t.func_184187_bx() instanceof EntityLivingBase)) break block56;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        vec3d = (EntityLivingBase)t.func_184187_bx();
                        f11 = Interpolations.lerpYaw(vec3d.field_70760_ar, vec3d.field_70761_aq, f3);
                        f10 = f13 - f11;
                        float f14 = MathHelper.func_76142_g((float)f10);
                        if (f14 < -85.0f) {
                            f14 = -85.0f;
                        }
                        if (f14 >= 85.0f) {
                            f14 = 85.0f;
                        }
                        f11 = f13 - f14;
                        if (f14 * f14 > 2500.0f) {
                            f11 += f14 * 0.2f;
                        }
                        f10 = f13 - f11;
                    }
                    f9 = Interpolations.lerp(((bi)t).field_70127_C, ((bi)t).field_70125_A, f3);
                    float f15 = this.handleRotationFloat(t, f3);
                    this.a(t, f15, f11, f3);
                    f8 = 0.0f;
                    f7 = 0.0f;
                    try {
                        if (bl3 || !t.func_70089_S()) break block57;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                    f8 = Interpolations.lerp(((bi)t).field_184618_aE, ((bi)t).field_70721_aZ, f3);
                    f7 = ((bi)t).field_184619_aG - ((bi)t).field_70721_aZ * (1.0f - f3);
                    if (t.func_70631_g_()) {
                        f7 *= 3.0f;
                    }
                    if (f8 > 1.0f) {
                        f8 = 1.0f;
                    }
                }
                try {
                    AnimationEvent<T> animationEvent3;
                    entityModelData.headPitch = -f9;
                    entityModelData.netHeadYaw = -f10;
                    animationEvent2 = animationEvent3;
                    animationEvent = animationEvent3;
                    t2 = t;
                    f6 = f7;
                    f5 = f8;
                    f4 = f3;
                    if (f8 > -0.15f && f8 < 0.15f) break block58;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                bl2 = true;
                break block59;
            }
            bl2 = false;
        }
        animationEvent2(t2, f6, f5, f4, bl2, Collections.singletonList(entityModelData));
        AnimationEvent<T> animationEvent4 = animationEvent;
        GeoModelProvider geoModelProvider = super.getGeoModelProvider();
        ResourceLocation resourceLocation = geoModelProvider.getModelLocation(t);
        GeoModel geoModel = geoModelProvider.getModel(resourceLocation);
        try {
            if (geoModelProvider instanceof IAnimatableModel) {
                ((IAnimatableModel)((Object)geoModelProvider)).setLivingAnimations(t, t.func_110124_au().hashCode(), animationEvent4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)0.0f, (float)0.01f, (float)0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.getEntityTexture(t));
        Color color = this.getRenderColor(t, f3);
        boolean bl6 = this.setDoRenderBrightness(t, f3);
        try {
            this.a(geoModel, t, f3, (float)color.getRed() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getAlpha() / 255.0f);
            if (bl6) {
                RenderHurtColor.unset();
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        for (GeoLayerRenderer geoLayerRenderer : this.layerRenderers) {
            geoLayerRenderer.render(t, f7, f8, f3, f7, f10, f9, color);
        }
        GL11.glEnable((int)2896);
        GlStateManager.func_179084_k();
        GlStateManager.func_179133_A();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
        bd_0.a(t, f3);
    }

    protected void a(T t, float f2, float f3, float f4) {
        block14: {
            try {
                super.applyRotations(t, f2, f3, f4);
                if (!(t instanceof bg)) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            UUID uUID = ((bg)t).q();
            try {
                if (uUID == null) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            EntityPlayer entityPlayer = ((bi)t).field_70170_p.func_152378_a(uUID);
            try {
                if (entityPlayer == null) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            try {
                if (!entityPlayer.func_184613_cA()) {
                    return;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            float f5 = (float)entityPlayer.func_184599_cB() + f4;
            float f6 = MathHelper.func_76131_a((float)(f5 * f5 / 100.0f), (float)0.0f, (float)1.0f);
            GlStateManager.func_179114_b((float)(f6 * (-90.0f - entityPlayer.field_70125_A)), (float)1.0f, (float)0.0f, (float)0.0f);
            Vec3d vec3d = entityPlayer.func_70676_i(f4);
            double d2 = entityPlayer.field_70159_w * entityPlayer.field_70159_w + entityPlayer.field_70179_y * entityPlayer.field_70179_y;
            double d3 = vec3d.field_72450_a * vec3d.field_72450_a + vec3d.field_72449_c * vec3d.field_72449_c;
            try {
                if (!(d2 > 0.0) || !(d3 > 0.0)) break block14;
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            double d4 = (entityPlayer.field_70159_w * vec3d.field_72450_a + entityPlayer.field_70179_y * vec3d.field_72449_c) / (Math.sqrt(d2) * Math.sqrt(d3));
            double d5 = entityPlayer.field_70159_w * vec3d.field_72449_c - entityPlayer.field_70179_y * vec3d.field_72450_a;
            GlStateManager.func_179114_b((float)((float)(Math.signum(d5) * Math.acos(d4)) * 180.0f / (float)Math.PI), (float)0.0f, (float)1.0f, (float)0.0f);
        }
    }

    protected void a(BufferBuilder bufferBuilder, String string, GeoBone geoBone) {
    }

    protected void a(bi bi2, double d2, double d3, double d4, float f2) {
        float f3;
        float f4;
        float f5;
        float f6;
        int n;
        Entity entity = bi2.func_110166_bE();
        d3 -= (1.6 - (double)bi2.field_70131_O) * 0.5;
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        double d5 = (double)b1.a(entity.field_70126_B, entity.field_70177_z, f2 * 0.5f) * 0.01745329238474369;
        double d6 = (double)b1.a(entity.field_70127_C, entity.field_70125_A, f2 * 0.5f) * 0.01745329238474369;
        double d7 = Math.cos(d5);
        double d8 = Math.sin(d5);
        double d9 = Math.sin(d6);
        if (entity instanceof EntityHanging) {
            d7 = 0.0;
            d8 = 0.0;
            d9 = -1.0;
        }
        double d10 = Math.cos(d6);
        double d11 = b1.a(entity.field_70169_q, entity.field_70165_t, (double)f2) - d7 * 0.7 - d8 * 0.5 * d10;
        double d12 = b1.a(entity.field_70167_r + (double)entity.func_70047_e() * 0.7, entity.field_70163_u + (double)entity.func_70047_e() * 0.7, (double)f2) - d9 * 0.5 - 0.25;
        double d13 = b1.a(entity.field_70166_s, entity.field_70161_v, (double)f2) - d8 * 0.7 + d7 * 0.5 * d10;
        double d14 = (double)b1.a(bi2.field_70760_ar, bi2.field_70761_aq, f2) * 0.01745329238474369 + 1.5707963267948966;
        d7 = Math.cos(d14) * (double)bi2.field_70130_N * 0.4;
        d8 = Math.sin(d14) * (double)bi2.field_70130_N * 0.4;
        double d15 = b1.a(bi2.field_70169_q, bi2.field_70165_t, (double)f2) + d7;
        double d16 = b1.a(bi2.field_70167_r, bi2.field_70163_u, (double)f2);
        double d17 = b1.a(bi2.field_70166_s, bi2.field_70161_v, (double)f2) + d8;
        d2 += d7;
        d4 += d8;
        double d18 = (float)(d11 - d15);
        double d19 = (float)(d12 - d16);
        double d20 = (float)(d13 - d17);
        GlStateManager.func_179090_x();
        GlStateManager.func_179140_f();
        GlStateManager.func_179129_p();
        bufferBuilder.func_181668_a(5, DefaultVertexFormats.field_181706_f);
        for (n = 0; n <= 24; ++n) {
            f6 = 0.5f;
            f5 = 0.4f;
            f4 = 0.3f;
            if (n % 2 == 0) {
                f6 *= 0.7f;
                f5 *= 0.7f;
                f4 *= 0.7f;
            }
            f3 = (float)n / 24.0f;
            bufferBuilder.func_181662_b(d2 + d18 * (double)f3 + 0.0, d3 + d19 * (double)(f3 * f3 + f3) * 0.5 + (double)((24.0f - (float)n) / 18.0f + 0.125f), d4 + d20 * (double)f3).func_181666_a(f6, f5, f4, 1.0f).func_181675_d();
            bufferBuilder.func_181662_b(d2 + d18 * (double)f3 + 0.025, d3 + d19 * (double)(f3 * f3 + f3) * 0.5 + (double)((24.0f - (float)n) / 18.0f + 0.125f) + 0.025, d4 + d20 * (double)f3).func_181666_a(f6, f5, f4, 1.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        bufferBuilder.func_181668_a(5, DefaultVertexFormats.field_181706_f);
        for (n = 0; n <= 24; ++n) {
            f6 = 0.5f;
            f5 = 0.4f;
            f4 = 0.3f;
            if (n % 2 == 0) {
                f6 *= 0.7f;
                f5 *= 0.7f;
                f4 *= 0.7f;
            }
            f3 = (float)n / 24.0f;
            bufferBuilder.func_181662_b(d2 + d18 * (double)f3 + 0.0, d3 + d19 * (double)(f3 * f3 + f3) * 0.5 + (double)((24.0f - (float)n) / 18.0f + 0.125f) + 0.025, d4 + d20 * (double)f3).func_181666_a(f6, f5, f4, 1.0f).func_181675_d();
            bufferBuilder.func_181662_b(d2 + d18 * (double)f3 + 0.025, d3 + d19 * (double)(f3 * f3 + f3) * 0.5 + (double)((24.0f - (float)n) / 18.0f + 0.125f), d4 + d20 * (double)f3 + 0.025).func_181666_a(f6, f5, f4, 1.0f).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179145_e();
        GlStateManager.func_179098_w();
        GlStateManager.func_179089_o();
    }

    /*
     * Could not resolve type clashes
     * Loose catch block
     */
    @Override
    public void renderRecursively(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5) {
        String string;
        block29: {
            block28: {
                block27: {
                    try {
                        if (((bi)this.g).field_70170_p instanceof b) {
                            return;
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                    string = geoBone.getName();
                    if (!string.equals("weapon")) break block27;
                    try {
                        block30: {
                            if (!(this.g instanceof bs)) break block27;
                            break block30;
                            catch (IllegalStateException illegalStateException) {
                                throw bw_0.b(illegalStateException);
                            }
                        }
                        this.b(bufferBuilder, geoBone);
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                }
                if (!string.equals("itemRenderer")) break block28;
                try {
                    block31: {
                        if (((bi)this.g).D() != bj_0.PAYMENT) break block28;
                        break block31;
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                    }
                    this.a(bufferBuilder, geoBone);
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
            }
            c = bufferBuilder;
            this.a(bufferBuilder, string, geoBone);
            MATRIX_STACK.push();
            MATRIX_STACK.translate(geoBone);
            MATRIX_STACK.moveToPivot(geoBone);
            MATRIX_STACK.rotate(geoBone);
            MATRIX_STACK.scale(geoBone);
            MATRIX_STACK.moveBackFromPivot(geoBone);
            if (!"Head2".equals(string)) break block29;
            try {
                block32: {
                    if (this.c()) break block29;
                    break block32;
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                }
                MATRIX_STACK.pop();
                return;
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
        }
        try {
            if (!this.a(string)) {
                MATRIX_STACK.pop();
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        if (!geoBone.isHidden) {
            Vector4f vector4f = this.a(string, f2, f3, f4);
            f2 = vector4f.x;
            f3 = vector4f.y;
            f4 = vector4f.z;
            double d2 = vector4f.w;
            if (!this.e.contains(string)) {
                for (Object object : geoBone.childCubes) {
                    MATRIX_STACK.push();
                    GlStateManager.func_179094_E();
                    this.v = geoBone;
                    this.a(bufferBuilder, (GeoCube)object, f2, f3, f4, f5, d2);
                    GlStateManager.func_179121_F();
                    MATRIX_STACK.pop();
                }
            }
            for (Object object : geoBone.childBones) {
                try {
                    if (d2 == 0.0) {
                        this.renderRecursively(bufferBuilder, (GeoBone)object, f2, f3, f4, f5);
                        continue;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                this.a(bufferBuilder, (GeoBone)object, f2, f3, f4, f5, d2);
            }
        }
        try {
            MATRIX_STACK.pop();
        }
        catch (IllegalStateException illegalStateException) {
            // empty catch block
        }
    }

    protected Vector4f a(float f2, float f3, float f4) {
        return new Vector4f(f2, f3, f4, 0.0f);
    }

    boolean a(String string) {
        try {
            if (!string.startsWith("armor")) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        return this.g instanceof bs;
    }

    protected Vector4f a(String string, float f2, float f3, float f4) {
        try {
            if (!string.startsWith("armor")) {
                return this.a(f2, f3, f4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        try {
            if (!(this.g instanceof bs)) {
                return this.a(f2, f3, f4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        try {
            if ((Integer)((bi)this.g).D.func_187225_a(bi.t) == 0) {
                return this.a(f2, f3, f4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        GeoModelProvider geoModelProvider = this.getGeoModelProvider();
        try {
            if (!(geoModelProvider instanceof A)) {
                return this.a(f2, f3, f4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        A a10 = (A)geoModelProvider;
        ItemStack itemStack = a10.a((bi)this.g, string);
        try {
            if (!(itemStack.func_77973_b() instanceof ItemArmor)) {
                return this.a(f2, f3, f4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
        ItemArmor.ArmorMaterial armorMaterial = itemArmor.func_82812_d();
        float f5 = 0.0f;
        switch (armorMaterial) {
            case GOLD: {
                f5 = 1.0f;
                break;
            }
            case CHAIN: 
            case IRON: {
                f5 = 2.0f;
                break;
            }
            case LEATHER: {
                f5 = 4.0f;
                int n = itemArmor.func_82814_b(itemStack);
                float f6 = (float)(n >> 16 & 0xFF) / 255.0f;
                float f7 = (float)(n >> 8 & 0xFF) / 255.0f;
                float f8 = (float)(n & 0xFF) / 255.0f;
                f2 *= f6;
                f3 *= f7;
                f4 *= f8;
            }
        }
        return new Vector4f(f2, f3, f4, 72.0f * f5 / 4096.0f);
    }

    public void a(T t, float f2, float f3, float f4, float f5, float f6) {
        this.i = (Matrix4f)MATRIX_STACK.getModelMatrix().clone();
    }

    public void a(BufferBuilder bufferBuilder, GeoBone geoBone, float f2, float f3, float f4, float f5, double d2) {
        block10: {
            block11: {
                try {
                    if (((bi)this.g).field_70170_p instanceof b) {
                        return;
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                String string = geoBone.getName();
                try {
                    if (string.equals("weapon")) {
                        this.b(bufferBuilder, geoBone);
                    }
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                try {
                    this.a(bufferBuilder, geoBone.getName(), geoBone);
                    MATRIX_STACK.push();
                    MATRIX_STACK.translate(geoBone);
                    MATRIX_STACK.moveToPivot(geoBone);
                    MATRIX_STACK.rotate(geoBone);
                    MATRIX_STACK.scale(geoBone);
                    MATRIX_STACK.moveBackFromPivot(geoBone);
                    if (geoBone.isHidden) break block10;
                    if (this.e.contains(string)) break block11;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
                for (GeoCube object : geoBone.childCubes) {
                    MATRIX_STACK.push();
                    GlStateManager.func_179094_E();
                    this.v = geoBone;
                    this.a(bufferBuilder, object, f2, f3, f4, f5, d2);
                    GlStateManager.func_179121_F();
                    MATRIX_STACK.pop();
                }
            }
            for (GeoBone geoBone2 : geoBone.childBones) {
                this.a(bufferBuilder, geoBone2, f2, f3, f4, f5, d2);
            }
        }
        MATRIX_STACK.pop();
    }

    protected boolean c() {
        boolean bl2;
        try {
            if (!((bi)this.g).f()) {
                return true;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        try {
            bl2 = this.n.field_71474_y.field_74320_O != 0;
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        return bl2;
    }

    public void a(BufferBuilder bufferBuilder, GeoCube geoCube, float f2, float f3, float f4, float f5, double d2) {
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
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        vector3f = new Vector3f((float)geoQuad.normal.func_177958_n(), (float)geoQuad.normal.func_177956_o(), (float)geoQuad.normal.func_177952_p());
                        try {
                            try {
                                try {
                                    MATRIX_STACK.getNormalMatrix().transform((Tuple3f)vector3f);
                                    if (geoCube.size.y != 0.0f && geoCube.size.z != 0.0f) break block25;
                                }
                                catch (IllegalStateException illegalStateException) {
                                    throw bw_0.b(illegalStateException);
                                }
                                if (!(vector3f.getX() < 0.0f)) break block25;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bw_0.b(illegalStateException);
                            }
                            vector3f.x *= -1.0f;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (geoCube.size.x != 0.0f && geoCube.size.z != 0.0f) break block26;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bw_0.b(illegalStateException);
                            }
                            if (!(vector3f.getY() < 0.0f)) break block26;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        vector3f.y *= -1.0f;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                }
                try {
                    try {
                        try {
                            if (geoCube.size.x != 0.0f && geoCube.size.y != 0.0f) break block27;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        if (!(vector3f.getZ() < 0.0f)) break block27;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                    vector3f.z *= -1.0f;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
            }
            Vec3d vec3d2 = new Vec3d((double)f2, (double)f3, (double)f4);
            try {
                vec3d = this.e() ? this.a(vec3d2, vector3f) : vec3d2;
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            Vec3d vec3d3 = vec3d;
            for (GeoVertex geoVertex : geoQuad.vertices) {
                Vector4f vector4f = new Vector4f(geoVertex.position.getX(), geoVertex.position.getY(), geoVertex.position.getZ(), 1.0f);
                MATRIX_STACK.getModelMatrix().transform((Tuple4f)vector4f);
                bufferBuilder.func_181662_b((double)vector4f.getX(), (double)vector4f.getY(), (double)vector4f.getZ()).func_187315_a((double)geoVertex.textureU + d2, (double)geoVertex.textureV).func_181666_a((float)vec3d3.field_72450_a, (float)vec3d3.field_72448_b, (float)vec3d3.field_72449_c, f5).func_181663_c(vector3f.getX(), vector3f.getY(), vector3f.getZ()).func_181675_d();
            }
        }
    }

    protected HashSet<String> b() {
        return new HashSet<String>(){
            {
                this.add("boobs");
                this.add("booty");
                this.add("vagina");
                this.add("fuckhole");
            }
        };
    }

    protected boolean e() {
        k_0 k_02 = k_0.a(this.g);
        HashMap<String, Boolean> hashMap = t.get((Object)k_02);
        if (hashMap == null) {
            hashMap = new HashMap();
            boolean bl2 = this.a(this.b());
            hashMap.put(this.v.getName(), bl2);
            t.put(k_02, hashMap);
            return bl2;
        }
        Boolean bl3 = hashMap.get(this.v.getName());
        if (bl3 == null) {
            bl3 = this.a(this.b());
            hashMap.put(this.v.getName(), bl3);
            t.put(k_02, hashMap);
            return bl3;
        }
        return bl3;
    }

    boolean a(HashSet<String> hashSet) {
        return this.a(hashSet, this.v);
    }

    boolean a(HashSet<String> hashSet, GeoBone geoBone) {
        while (geoBone.parent != null) {
            String string = geoBone.getName();
            try {
                if (hashSet.contains(string)) {
                    return false;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            try {
                if (string.startsWith("armor")) {
                    return false;
                }
            }
            catch (IllegalStateException illegalStateException) {
                throw bw_0.b(illegalStateException);
            }
            geoBone = geoBone.parent;
        }
        return true;
    }

    protected void a(List<IBone> list, HashSet<String> hashSet, k_0 k_02) {
        HashMap<String, Boolean> hashMap = new HashMap<String, Boolean>();
        for (IBone iBone : list) {
            hashMap.put(iBone.getName(), this.a(hashSet, (GeoBone)iBone));
        }
        t.put(k_02, hashMap);
    }

    public Vec3d a(Vec3d vec3d, Vector3f vector3f) {
        Vec3d vec3d2;
        Vec3d vec3d3;
        double d2 = b1.a(vector3f, this.s);
        double d3 = b1.d(Math.abs(d2));
        d3 *= (double)0.1f;
        try {
            vec3d3 = vec3d;
            vec3d2 = d2 > 0.0 ? k : m;
        }
        catch (IllegalStateException illegalStateException) {
            throw bw_0.b(illegalStateException);
        }
        return b1.a(vec3d3, vec3d2, d3);
    }

    /*
     * Exception decompiling
     */
    protected ItemStack a() {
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

    /*
     * Exception decompiling
     */
    protected void a(BufferBuilder var1_1, GeoBone var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 3[SWITCH]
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

    protected ItemStack a(@Nullable ItemStack itemStack) {
        return itemStack;
    }

    protected void b(BufferBuilder bufferBuilder, GeoBone geoBone) {
        ItemStack itemStack;
        block27: {
            bs bs2;
            block28: {
                block26: {
                    block25: {
                        try {
                            if (this.g == null) {
                                return;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        try {
                            if (!(this.g instanceof bs)) {
                                return;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        EntityDataManager entityDataManager = this.g.func_184212_Q();
                        bs2 = (bs)this.g;
                        int n = (Integer)entityDataManager.func_187225_a(bs.J);
                        try {
                            if (bs2.D() != bj_0.BOW) {
                                this.d = 0.0f;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        itemStack = null;
                        if (n == 1) {
                            itemStack = (ItemStack)entityDataManager.func_187225_a(bs.K);
                        } else if (n == 2) {
                            itemStack = (ItemStack)entityDataManager.func_187225_a(bs.N);
                        }
                        itemStack = this.a(itemStack);
                        try {
                            if (itemStack == null) {
                                return;
                            }
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                        try {
                            try {
                                if (!itemStack.func_77973_b().equals(Items.field_151031_f) || bs2.D() != bj_0.BOW) break block25;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw bw_0.b(illegalStateException);
                            }
                            this.d += 0.015f;
                            bs2.a(Math.round(-this.d * 20.0f + (float)itemStack.func_77988_m()));
                            bs2.a(itemStack);
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw bw_0.b(illegalStateException);
                        }
                    }
                    try {
                        GlStateManager.func_179094_E();
                        Tessellator.func_178181_a().func_78381_a();
                        q_0.a(MATRIX_STACK, geoBone);
                        GL11.glEnable((int)2896);
                        if (!(itemStack.func_77973_b() instanceof ItemBow)) break block26;
                        GL11.glRotatef((float)bs2.I, (float)1.0f, (float)0.0f, (float)0.0f);
                        break block27;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                }
                try {
                    try {
                        if (bs2.D() != bj_0.ATTACK || bs2.L != 0) break block28;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw bw_0.b(illegalStateException);
                    }
                    GlStateManager.func_179137_b((double)bs2.O.field_72450_a, (double)bs2.O.field_72448_b, (double)bs2.O.field_72449_c);
                    GL11.glRotatef((float)bs2.R, (float)1.0f, (float)0.0f, (float)0.0f);
                    break block27;
                }
                catch (IllegalStateException illegalStateException) {
                    throw bw_0.b(illegalStateException);
                }
            }
            GL11.glRotatef((float)bs2.M, (float)1.0f, (float)0.0f, (float)0.0f);
        }
        Minecraft.func_71410_x().func_175597_ag().func_178099_a(this.g, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
        this.func_110776_a(Objects.requireNonNull(this.getEntityTexture(this.g)));
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        GL11.glDisable((int)2896);
        GlStateManager.func_179121_F();
    }

    /*
     * Exception decompiling
     */
    RayTraceResult a(Vec3d var1_1, Vec3d var2_2, World var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [54[UNCONDITIONALDOLOOP]], but top level block is 25[TRYBLOCK]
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

    private static Exception b(Exception exception) {
        return exception;
    }
}

