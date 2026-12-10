/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  javax.vecmath.Matrix4f
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.item.EntityEnderPearl
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.apache.logging.log4j.Level
 */
package com.schnurritv.sexmod;

import com.b;
import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.R;
import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.a_0;
import com.schnurritv.sexmod.ac;
import com.schnurritv.sexmod.am_0;
import com.schnurritv.sexmod.as_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.aw;
import com.schnurritv.sexmod.ax_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b0;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bQ;
import com.schnurritv.sexmod.bZ;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.bw_0;
import com.schnurritv.sexmod.c;
import com.schnurritv.sexmod.c4;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.cj;
import com.schnurritv.sexmod.f;
import com.schnurritv.sexmod.k_0;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.vecmath.Matrix4f;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Level;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.builder.ILoopType;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.manager.AnimationFactory;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.model.provider.GeoModelProvider;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;
import software.bernie.geckolib3.util.MatrixStack;

public abstract class bi
extends EntityCreature
implements IAnimatable {
    public static int x = 22;
    private final AnimationFactory q;
    public EntityAIWanderAvoidWater m;
    public a_ u;
    static HashSet<bi> A = new HashSet();
    public Vec3d E;
    protected float y;
    protected EntityDataManager D;
    public boolean j;
    protected PathNavigate o;
    public Vec3d d;
    public EntityEnderPearl a;
    public float i;
    public boolean F;
    public static final DataParameter<String> h = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(110);
    public static final DataParameter<Boolean> z = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(109);
    public static final DataParameter<String> f = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(108);
    public static final DataParameter<Float> l = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187193_c).func_187156_b().func_187161_a(107);
    public static final DataParameter<String> v = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(106);
    public static final DataParameter<Integer> t = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187192_b).func_187156_b().func_187161_a(105);
    public static final DataParameter<String> k = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(104);
    public static final DataParameter<String> n = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(103);
    public static final DataParameter<String> C = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(102);
    public static final DataParameter<String> p = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(101);
    public static final DataParameter<String> c = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(100);
    protected static final List<Item> s = Arrays.asList(Items.field_151166_bC, Items.field_151045_i, Items.field_151043_k, Items.field_151079_bi);
    public AnimationController g;
    public AnimationController b;
    public AnimationController B;
    public String r;
    public boolean e;
    protected List<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> w;

    public void a(a a10) {
        this.D.func_187227_b(p, (Object)a10.toString());
    }

    public a z() {
        return com.schnurritv.sexmod.bi$a.valueOf((String)this.D.func_187225_a(p));
    }

    @SideOnly(value=Side.CLIENT)
    protected void a(String string, String string2) {
        at_0.a.sendToServer((IMessage)new c(this.A(), string, string2));
    }

    public UUID A() {
        try {
            return UUID.fromString((String)this.D.func_187225_a(v));
        }
        catch (Exception exception) {
            UUID uUID = UUID.randomUUID();
            this.D.func_187227_b(v, (Object)uUID.toString());
            return uUID;
        }
    }

    public bj_0 D() {
        return bj_0.valueOf((String)this.D.func_187225_a(k));
    }

    public void b(bj_0 bj_02) {
        bj_0 bj_03;
        block12: {
            bj_0 bj_04 = this.D();
            try {
                if (bj_04 == bj_02) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                try {
                    if (bj_02 != bj_0.ATTACK || bj_04 == bj_0.NULL) break block12;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        try {
            bj_03 = bj_02 == null ? bj_0.NULL : bj_02;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        bj_02 = bj_03;
        try {
            if (this.field_70170_p.field_72995_K) {
                this.a("currentAction", bj_02.toString());
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        bj_04.ticksPlaying = 0;
        this.D.func_187227_b(k, (Object)bj_02.toString());
    }

    public int L() {
        return (Integer)this.D.func_187225_a(t);
    }

    public void d(int n) {
        block3: {
            block2: {
                try {
                    if (!this.field_70170_p.field_72995_K) break block2;
                    this.a("currentModel", "0");
                    break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            this.D.func_187227_b(t, (Object)n);
        }
    }

    @Nullable
    public EntityPlayer h() {
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return this.field_70170_p.func_152378_a(uUID);
    }

    @Nullable
    public UUID r() {
        String string = (String)this.D.func_187225_a(C);
        try {
            if (string.equals("null")) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return UUID.fromString(string);
    }

    public void g(UUID uUID) {
        block10: {
            block9: {
                block6: {
                    block8: {
                        block7: {
                            try {
                                try {
                                    if (!this.field_70170_p.field_72995_K) break block6;
                                    if (uUID != null) break block7;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw bi.b(concurrentModificationException);
                                }
                                this.a("playerSheHasSexWith", (String)null);
                                break block8;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bi.b(concurrentModificationException);
                            }
                        }
                        this.a("playerSheHasSexWith", uUID.toString());
                    }
                    return;
                }
                try {
                    if (uUID != null) break block9;
                    this.D.func_187227_b(C, (Object)"null");
                    break block10;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            this.D.func_187227_b(C, (Object)uUID.toString());
        }
    }

    public Vec3d o() {
        String[] stringArray = ((String)this.D.func_187225_a(f)).split("\\|");
        return new Vec3d(Double.parseDouble(stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]));
    }

    public void a(Vec3d vec3d) {
        if (this.field_70170_p.field_72995_K) {
            String string = vec3d.field_72450_a + "f" + vec3d.field_72448_b + "f" + vec3d.field_72449_c + "f";
            this.a("targetPos", string);
            return;
        }
        this.D.func_187227_b(f, (Object)(vec3d.field_72450_a + "|" + vec3d.field_72448_b + "|" + vec3d.field_72449_c));
    }

    public Float d() {
        return (Float)this.D.func_187225_a(l);
    }

    public void b(float f2) {
        this.D.func_187227_b(l, (Object)Float.valueOf(f2));
    }

    public void a(boolean bl2) {
        try {
            if (this.field_70170_p.field_72995_K) {
                this.a("shouldbeattargetpos", String.valueOf(bl2));
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        this.D.func_187227_b(z, (Object)bl2);
    }

    public boolean j() {
        return (Boolean)this.D.func_187225_a(z);
    }

    protected boolean func_70692_ba() {
        return false;
    }

    protected bi(World world) {
        block8: {
            super(world);
            this.q = new AnimationFactory(this);
            this.j = false;
            this.d = Vec3d.field_186680_a;
            this.i = 1.0f;
            this.F = false;
            this.w = null;
            if (world.field_72995_K) {
                this.E();
            }
            try {
                try {
                    if (!world.field_72995_K || !(world instanceof b)) break block8;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        try {
            A.add(this);
            if (!(this instanceof c4)) {
                ((PathNavigateGround)this.func_70661_as()).func_179688_b(true);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    protected void E() {
        this.g = new AnimationController<bi>(this, "action", 0.0f, this::a);
        this.b = new AnimationController<bi>(this, "movement", 5.0f, this::a);
        this.B = new AnimationController<bi>(this, "eyes", 10.0f, this::a);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.o = this.func_70661_as();
        this.D = this.func_184212_Q();
        this.D.func_187214_a(v, (Object)UUID.randomUUID().toString());
        this.D.func_187214_a(t, (Object)1);
        this.D.func_187214_a(k, (Object)bj_0.NULL.toString());
        this.D.func_187214_a(n, (Object)"");
        this.D.func_187214_a(C, (Object)"null");
        this.D.func_187214_a(z, (Object)false);
        this.D.func_187214_a(l, (Object)Float.valueOf(0.0f));
        this.D.func_187214_a(f, (Object)"0|0|0");
        this.D.func_187214_a(h, (Object)"");
        this.D.func_187214_a(p, (Object)com.schnurritv.sexmod.bi$a.WALK.toString());
        this.D.func_187214_a(c, (Object)"");
    }

    public static HashSet<bi> J() {
        return A;
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.5);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(30.0);
    }

    protected void func_184651_r() {
        this.m = new EntityAIWanderAvoidWater((EntityCreature)this, 0.35);
        this.u = new a_((EntityLiving)this, EntityPlayer.class, 3.0f, 1.0f);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt((EntityCreature)this, 0.4, false, new HashSet<Item>(s)));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new as_0((EntityLiving)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.u);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.m);
    }

    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        try {
            nBTTagCompound.func_74780_a("homeX", this.d.field_72450_a);
            nBTTagCompound.func_74780_a("homeY", this.d.field_72448_b);
            nBTTagCompound.func_74780_a("homeZ", this.d.field_72449_c);
            nBTTagCompound.func_74778_a("girlID", (String)this.D.func_187225_a(v));
            if (bi.a((Entity)this)) {
                nBTTagCompound.func_74778_a("sexmod:customModel", this.M());
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        super.func_70014_b(nBTTagCompound);
    }

    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        super.func_70037_a(nBTTagCompound);
        this.d = new Vec3d(nBTTagCompound.func_74769_h("homeX"), nBTTagCompound.func_74769_h("homeY"), nBTTagCompound.func_74769_h("homeZ"));
        String string = nBTTagCompound.func_74779_i("girlID");
        try {
            if ("".equals(string)) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        UUID uUID = UUID.fromString(string);
        boolean bl2 = false;
        for (bi bi2 : bi.i(uUID)) {
            try {
                if (bi2.field_70170_p.field_72995_K) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                if (bi2 == this) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                if (bi2.field_70128_L) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                if (!bi2.isAddedToWorld()) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            bl2 = true;
            break;
        }
        try {
            if (bl2) {
                Main.LOGGER.log(Level.WARN, String.format("got a duped %s with id '%s'. Deleted her", this.P(), uUID));
                this.field_70170_p.func_72900_e((Entity)this);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            this.D.func_187227_b(v, (Object)uUID.toString());
            if (bi.a((Entity)this)) {
                this.f(nBTTagCompound.func_74779_i("sexmod:customModel"));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    public void func_70619_bc() {
        try {
            if (((Boolean)this.D.func_187225_a(z)).booleanValue()) {
                this.func_70034_d(this.d().floatValue());
                this.func_70080_a(this.o().field_72450_a, this.o().field_72448_b, this.o().field_72449_c, this.d().floatValue(), 0.0f);
                this.func_70101_b(this.d().floatValue(), this.field_70125_A);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (this.d.equals((Object)Vec3d.field_186680_a)) {
                this.d = new Vec3d((Vec3i)this.func_180425_c());
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        this.l();
        this.n();
    }

    protected void n() {
        HashSet<String> hashSet = this.K();
        k_0 k_02 = k_0.a((Entity)this);
        HashSet<String> hashSet2 = new HashSet<String>();
        for (String string : hashSet) {
            HashSet<k_0> hashSet3 = bk.a(string);
            try {
                if (hashSet3.isEmpty()) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                if (hashSet3.contains((Object)k_02)) continue;
                hashSet2.add(string);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        try {
            if (hashSet2.isEmpty()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        hashSet.removeAll(hashSet2);
        this.f(bi.a(hashSet));
    }

    protected void l() {
        bj_0 bj_02 = this.D();
        try {
            if (bj_02.followUp == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (++bj_02.ticksPlaying < bj_02.length) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        this.b(bj_02.followUp);
    }

    protected void e() {
        int n;
        Path path;
        block12: {
            block11: {
                path = this.func_70661_as().func_75505_d();
                try {
                    if (path == null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                try {
                    try {
                        if (!this.field_70122_E && !this.func_70090_H()) break block11;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bi.b(concurrentModificationException);
                    }
                    return;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            n = path.func_75873_e();
            int n2 = path.func_75874_d();
            try {
                try {
                    if (n2 != n && n2 - 1 != n) break block12;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        PathPoint pathPoint = path.func_75877_a(n);
        PathPoint pathPoint2 = path.func_75877_a(n + 1);
        Vec3d vec3d = new Vec3d((double)(pathPoint2.field_75839_a - pathPoint.field_75839_a), (double)(pathPoint2.field_75837_b - pathPoint.field_75837_b), (double)(pathPoint2.field_75838_c - pathPoint.field_75838_c));
        this.field_70159_w = vec3d.field_72450_a / 7.0;
        this.field_70179_y = vec3d.field_72449_c / 7.0;
    }

    public void w() {
    }

    @SideOnly(value=Side.CLIENT)
    public boolean b(EntityPlayer entityPlayer) {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    protected static void a(EntityPlayer entityPlayer, bi bi2) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(bi2, entityPlayer));
    }

    @SideOnly(value=Side.CLIENT)
    protected static void a(EntityPlayer entityPlayer, bi bi2, String[] stringArray, ItemStack[] itemStackArray, boolean bl2) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(bi2, entityPlayer, stringArray, itemStackArray, bl2));
    }

    @SideOnly(value=Side.CLIENT)
    protected static void a(EntityPlayer entityPlayer, bi bi2, String[] stringArray, boolean bl2) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(bi2, entityPlayer, stringArray, null, bl2));
    }

    public void a(ItemStack itemStack) {
        this.field_184627_bm = itemStack;
    }

    public void a(int n) {
        this.field_184628_bn = n;
    }

    public Vec3d p() {
        return new Vec3d(this.field_70169_q, this.field_70167_r, this.field_70166_s);
    }

    protected static Vec3d a(bi bi2) {
        return new Vec3d(bi2.field_70169_q, bi2.field_70167_r, bi2.field_70166_s);
    }

    public bi q() {
        return this;
    }

    public void m() {
        block3: {
            block2: {
                try {
                    if (!this.field_70170_p.field_72995_K) break block2;
                    this.a("master", "");
                    this.a("walk speed", com.schnurritv.sexmod.bi$a.WALK.toString());
                    break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            this.D.func_187227_b(h, (Object)"");
            this.D.func_187227_b(p, (Object)com.schnurritv.sexmod.bi$a.WALK.toString());
        }
    }

    protected void a(EntityPlayerMP entityPlayerMP, boolean bl2) {
        entityPlayerMP.field_70159_w = 0.0;
        entityPlayerMP.field_70181_x = 0.0;
        entityPlayerMP.field_70179_y = 0.0;
        if (bl2) {
            Vec3d vec3d = this.a(0.35);
            entityPlayerMP.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        }
    }

    public void j(UUID uUID) {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        entityPlayer.field_70159_w = 0.0;
        entityPlayer.field_70181_x = 0.0;
        entityPlayer.field_70179_y = 0.0;
        Vec3d vec3d = this.a(0.35);
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        this.b(entityPlayer.field_70759_as + 180.0f);
    }

    protected void a(boolean bl2, boolean bl3, UUID uUID) {
        block3: {
            block2: {
                try {
                    if (!this.field_70170_p.field_72995_K) break block2;
                    at_0.a.sendToServer((IMessage)new bZ(this.A(), uUID, bl2, bl3));
                    break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            bZ.a.a(this.A(), uUID, bl2, bl3);
        }
    }

    public static bi f(UUID uUID) {
        try {
            if (uUID == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        for (bi bi2 : bi.i(uUID)) {
            try {
                if (!bi2.field_70170_p.field_72995_K) continue;
                return bi2;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        return null;
    }

    public static bi d(UUID uUID) {
        try {
            if (uUID == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        for (bi bi2 : bi.i(uUID)) {
            try {
                if (bi2.field_70170_p.field_72995_K) continue;
                return bi2;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static ArrayList<bi> i(UUID uUID) {
        ArrayList<bi> arrayList = new ArrayList<bi>();
        try {
            for (bi bi2 : A) {
                try {
                    if (bi2 == null) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                try {
                    if (!bi2.A().equals(uUID)) continue;
                    arrayList.add(bi2);
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                    return arrayList;
                }
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            System.out.println("had a ConcurrentModificationException while cycling through the girl list... hopefully nothin borke owo");
        }
        return arrayList;
    }

    protected BlockPos a(BlockPos blockPos) {
        return this.a(blockPos, 1);
    }

    public BlockPos a(BlockPos blockPos, int n) {
        return this.a(blockPos, n, Blocks.field_150324_C, 22, 3, null);
    }

    public BlockPos a(BlockPos blockPos, int n, Block block, int n2, int n3, @Nullable HashSet<Biome> hashSet) {
        int n4 = 1;
        int n5 = -1;
        BlockPos blockPos2 = blockPos;
        int n6 = 0;
        while (n4 < n2) {
            for (int j = 0; j < 2; ++j) {
                int n7;
                int n8;
                n5 *= -1;
                block22: for (n8 = 0; n8 < n4; ++n8) {
                    blockPos2 = blockPos2.func_177982_a(0, 0, n5);
                    n7 = -n3;
                    while (true) {
                        block26: {
                            try {
                                block27: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (n7 >= n3 + 1) continue block22;
                                                    if (this.field_70170_p.func_180495_p(blockPos2.func_177982_a(0, n7, n5)).func_177230_c() != block) break block26;
                                                }
                                                catch (ConcurrentModificationException concurrentModificationException) {
                                                    throw bi.b(concurrentModificationException);
                                                }
                                                if (++n6 < n) break block26;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw bi.b(concurrentModificationException);
                                            }
                                            if (hashSet == null) break block27;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw bi.b(concurrentModificationException);
                                        }
                                        if (!hashSet.contains(this.field_70170_p.func_180494_b(blockPos2.func_177982_a(n5, n7, 0)))) break block26;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bi.b(concurrentModificationException);
                                    }
                                }
                                return blockPos2.func_177982_a(0, n7, n5);
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bi.b(concurrentModificationException);
                            }
                        }
                        ++n7;
                    }
                }
                block24: for (n8 = 0; n8 < n4; ++n8) {
                    blockPos2 = blockPos2.func_177982_a(n5, 0, 0);
                    n7 = -n3;
                    while (true) {
                        block28: {
                            try {
                                block29: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (n7 >= n3 + 1) continue block24;
                                                    if (this.field_70170_p.func_180495_p(blockPos2.func_177982_a(n5, n7, 0)).func_177230_c() != block) break block28;
                                                }
                                                catch (ConcurrentModificationException concurrentModificationException) {
                                                    throw bi.b(concurrentModificationException);
                                                }
                                                if (++n6 < n) break block28;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw bi.b(concurrentModificationException);
                                            }
                                            if (hashSet == null) break block29;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw bi.b(concurrentModificationException);
                                        }
                                        if (!hashSet.contains(this.field_70170_p.func_180494_b(blockPos2.func_177982_a(n5, n7, 0)))) break block28;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bi.b(concurrentModificationException);
                                    }
                                }
                                return blockPos2.func_177982_a(n5, n7, 0);
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bi.b(concurrentModificationException);
                            }
                        }
                        ++n7;
                    }
                }
                ++n4;
            }
        }
        return null;
    }

    protected List<BlockPos> a(BlockPos blockPos, Class clazz, int n, int n2, @Nullable HashSet<Biome> hashSet) {
        int n3 = 1;
        int n4 = -1;
        BlockPos blockPos2 = blockPos;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        while (n3 < n) {
            for (int j = 0; j < 2; ++j) {
                int n5;
                int n6;
                n4 *= -1;
                block18: for (n6 = 0; n6 < n3; ++n6) {
                    blockPos2 = blockPos2.func_177982_a(0, 0, n4);
                    n5 = -n2;
                    while (true) {
                        block22: {
                            try {
                                block23: {
                                    try {
                                        try {
                                            try {
                                                if (n5 >= n2 + 1) continue block18;
                                                if (!clazz.isInstance(this.field_70170_p.func_180495_p(blockPos2.func_177982_a(0, n5, n4)).func_177230_c())) break block22;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw bi.b(concurrentModificationException);
                                            }
                                            if (hashSet == null) break block23;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw bi.b(concurrentModificationException);
                                        }
                                        if (!hashSet.contains(this.field_70170_p.func_180494_b(blockPos2.func_177982_a(n4, n5, 0)))) break block22;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bi.b(concurrentModificationException);
                                    }
                                }
                                arrayList.add(blockPos2.func_177982_a(0, n5, n4));
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bi.b(concurrentModificationException);
                            }
                        }
                        ++n5;
                    }
                }
                block20: for (n6 = 0; n6 < n3; ++n6) {
                    blockPos2 = blockPos2.func_177982_a(n4, 0, 0);
                    n5 = -n2;
                    while (true) {
                        block24: {
                            try {
                                block25: {
                                    try {
                                        try {
                                            try {
                                                if (n5 >= n2 + 1) continue block20;
                                                if (!clazz.isInstance(this.field_70170_p.func_180495_p(blockPos2.func_177982_a(n4, n5, 0)).func_177230_c())) break block24;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw bi.b(concurrentModificationException);
                                            }
                                            if (hashSet == null) break block25;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw bi.b(concurrentModificationException);
                                        }
                                        if (!hashSet.contains(this.field_70170_p.func_180494_b(blockPos2.func_177982_a(n4, n5, 0)))) break block24;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bi.b(concurrentModificationException);
                                    }
                                }
                                arrayList.add(blockPos2.func_177982_a(n4, n5, 0));
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bi.b(concurrentModificationException);
                            }
                        }
                        ++n5;
                    }
                }
                ++n3;
            }
        }
        return arrayList;
    }

    public boolean O() {
        boolean bl2;
        try {
            bl2 = !((String)this.D.func_187225_a(h)).equals("");
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return bl2;
    }

    protected ResourceLocation func_184647_J() {
        return ax_0.c;
    }

    @SideOnly(value=Side.CLIENT)
    public void a(String string, UUID uUID) {
    }

    @SideOnly(value=Side.CLIENT)
    protected abstract <E extends IAnimatable> PlayState a(AnimationEvent<E> var1);

    @SideOnly(value=Side.CLIENT)
    protected void a(String string, boolean bl2, AnimationEvent animationEvent) {
        ILoopType.EDefaultLoopTypes eDefaultLoopTypes;
        try {
            eDefaultLoopTypes = bl2 ? ILoopType.EDefaultLoopTypes.LOOP : ILoopType.EDefaultLoopTypes.HOLD_ON_LAST_FRAME;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        ILoopType.EDefaultLoopTypes eDefaultLoopTypes2 = eDefaultLoopTypes;
        animationEvent.getController().setAnimation(new AnimationBuilder().addAnimation(string, eDefaultLoopTypes2));
        this.e = bl2;
        this.r = string;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
    }

    protected void Q() {
        block8: {
            block7: {
                try {
                    try {
                        if (!this.field_70170_p.field_72995_K || !this.f()) break block7;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bi.b(concurrentModificationException);
                    }
                    this.E = null;
                    at_0.a.sendToServer((IMessage)new R(this.A(), true));
                    break block8;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            try {
                if (!this.field_70170_p.field_72995_K) {
                    R.a.a((EntityPlayerMP)this.field_70170_p.func_152378_a(this.r()));
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
    }

    public static bi b(@Nonnull UUID uUID) {
        try {
            for (bi bi2 : A) {
                if (!uUID.equals(bi2.r())) continue;
                return bi2;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        return null;
    }

    @Nullable
    public static bi e(@Nonnull UUID uUID) {
        try {
            for (bi bi2 : A) {
                if (!uUID.equals(bi2.r())) continue;
                return bi2;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        return null;
    }

    public static bi a(@Nonnull EntityPlayer entityPlayer) {
        return bi.e(entityPlayer.getPersistentID());
    }

    @SideOnly(value=Side.CLIENT)
    public void y() {
    }

    public void x() {
        try {
            this.E = null;
            this.func_189654_d(false);
            this.b((bj_0)null);
            if (this.field_70170_p.field_72995_K) {
                this.g();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    protected void g() {
        try {
            if (this.f()) {
                bE.a(true);
                Minecraft.func_71410_x().field_71439_g.func_82142_c(false);
                at_0.a.sendToServer((IMessage)new R(this.A()));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    public static void h(UUID uUID) {
        try {
            for (bi bi2 : bi.J()) {
                UUID uUID2 = bi2.r();
                try {
                    if (uUID2 == null) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                try {
                    if (!uUID2.equals(uUID)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                bj_0 bj_02 = bi2.c(bi2.D());
                if (bj_02 == null) {
                    return;
                }
                bi2.b(bj_02);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    @SideOnly(value=Side.CLIENT)
    public static void c(UUID uUID) {
        try {
            for (bi bi2 : bi.J()) {
                UUID uUID2 = bi2.r();
                try {
                    if (uUID2 == null) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                try {
                    if (!uUID2.equals(uUID)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                bj_0 bj_02 = bi2.a(bi2.D());
                if (bj_02 == null) {
                    return;
                }
                bi2.b(bj_02);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }

    public void c() {
        this.I();
        at_0.a.sendToServer((IMessage)new ac(this.A()));
    }

    @SideOnly(value=Side.CLIENT)
    public void I() {
        this.g.tickOffset = 0.0;
    }

    @SideOnly(value=Side.CLIENT)
    @Nullable
    protected abstract bj_0 c(bj_0 var1);

    @SideOnly(value=Side.CLIENT)
    protected abstract bj_0 a(bj_0 var1);

    public NetworkRegistry.TargetPoint R() {
        return new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0);
    }

    protected void a(double d2, double d3, double d4, float f2, float f3) {
        try {
            if (this.r() == null) {
                System.out.println("couldnt move camera because the player isn't set");
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (this.E == null) {
                this.E = entityPlayer.func_174791_d();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        Vec3d vec3d = this.E;
        vec3d = vec3d.func_72441_c(-Math.sin((double)(this.y + 90.0f) * (Math.PI / 180)) * d2, 0.0, Math.cos((double)(this.y + 90.0f) * (Math.PI / 180)) * d2);
        vec3d = vec3d.func_72441_c(0.0, d3, 0.0);
        vec3d = vec3d.func_72441_c(-Math.sin((double)this.y * (Math.PI / 180)) * d4, 0.0, Math.cos((double)this.y * (Math.PI / 180)) * d4);
        try {
            if (this.field_70170_p.field_72995_K) {
                at_0.a.sendToServer((IMessage)new b0(entityPlayer.getPersistentID().toString(), vec3d, this.y + f2, f3));
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        entityPlayer.func_70080_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, this.y + f2, f3);
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
    }

    @SideOnly(value=Side.CLIENT)
    protected boolean f() {
        boolean bl2;
        block8: {
            block7: {
                try {
                    if (!this.field_70170_p.field_72995_K) {
                        return false;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
                try {
                    try {
                        if (!entityPlayerSP.getPersistentID().equals(this.r()) && !entityPlayerSP.func_110124_au().equals(this.r())) break block7;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bi.b(concurrentModificationException);
                    }
                    bl2 = true;
                    break block8;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    protected void t() {
    }

    public abstract String P();

    public abstract float s();

    @SideOnly(value=Side.CLIENT)
    public boolean G() {
        return true;
    }

    public void a(String string) {
        block6: {
            block5: {
                try {
                    if (this.field_70170_p.field_72995_K) break block5;
                    at_0.a.sendToAllAround((IMessage)new aw("<" + this.P() + "> " + string, this.field_71093_bK, this.A()), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 40.0));
                    break block6;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            try {
                if (this.f()) {
                    at_0.a.sendToServer((IMessage)new aw("<" + this.P() + "> " + string, this.field_71093_bK, this.A()));
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
    }

    protected void a(String string, boolean bl2) {
        try {
            if (!bl2) {
                this.a(string);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (!this.field_70170_p.field_72995_K) {
                at_0.a.sendToAllAround((IMessage)new aw(string, this.field_71093_bK, this.A()), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 40.0));
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (this.f()) {
                at_0.a.sendToServer((IMessage)new aw(string, this.field_71093_bK, this.A()));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    protected void c(String string) {
        try {
            if (this.field_70170_p.field_72995_K) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString("<" + this.P() + "> " + string));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    protected void a(UUID uUID, String string) {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                System.out.println("Player with UUID " + uUID.toString() + " not found");
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentString("<" + entityPlayer.func_70005_c_() + "> " + string));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    public void a(SoundEvent soundEvent, float f2, float f3) {
        this.field_70170_p.func_184134_a((double)this.func_180425_c().func_177958_n(), (double)this.func_180425_c().func_177956_o(), (double)this.func_180425_c().func_177952_p(), soundEvent, SoundCategory.NEUTRAL, f2, f3, false);
    }

    public void a(SoundEvent soundEvent) {
        this.a(soundEvent, 1.0f, 1.0f);
    }

    public void a(SoundEvent[] soundEventArray, int ... nArray) {
        try {
            if (nArray.length == 0) {
                this.a(soundEventArray[this.func_70681_au().nextInt(soundEventArray.length)]);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        this.a(soundEventArray[nArray[this.func_70681_au().nextInt(nArray.length)]], 1.0f, 1.0f);
    }

    public void a(SoundEvent[] soundEventArray, float f2) {
        this.a(soundEventArray[this.func_70681_au().nextInt(soundEventArray.length)], f2, 1.0f);
    }

    public void a(SoundEvent soundEvent, float f2) {
        this.a(soundEvent, f2, 1.0f);
    }

    public static boolean a(Entity entity) {
        boolean bl2;
        try {
            if (entity == null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (!(entity instanceof bi)) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            bl2 = !(entity instanceof bg);
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return bl2;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean u() {
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 50.0);
        try {
            if (entityPlayer == null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return entityPlayer.getPersistentID().equals(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    public Vec3d B() {
        return this.a(1.0);
    }

    public Vec3d a(double d2) {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        float f2 = entityPlayer.field_70177_z;
        return entityPlayer.func_174791_d().func_72441_c(-Math.sin((double)f2 * (Math.PI / 180)) * d2, 0.0, Math.cos((double)f2 * (Math.PI / 180)) * d2);
    }

    public static void a(EnumParticleTypes enumParticleTypes, bi bi2) {
        double d2 = com.schnurritv.sexmod.f.a.nextGaussian() * 0.02;
        double d3 = com.schnurritv.sexmod.f.a.nextGaussian() * 0.02;
        double d4 = com.schnurritv.sexmod.f.a.nextGaussian() * 0.02;
        bi2.field_70170_p.func_175688_a(enumParticleTypes, bi2.field_70165_t + (double)(com.schnurritv.sexmod.f.a.nextFloat() * bi2.field_70130_N * 2.0f) - (double)bi2.field_70130_N, bi2.field_70163_u + 0.5 + (double)(com.schnurritv.sexmod.f.a.nextFloat() * bi2.field_70131_O), bi2.field_70161_v + (double)(com.schnurritv.sexmod.f.a.nextFloat() * bi2.field_70130_N * 2.0f) - (double)bi2.field_70130_N, d2, d3, d4, new int[0]);
    }

    public static void a(EnumParticleTypes enumParticleTypes, bi bi2, int n) {
        try {
            for (int j = 0; j < n; ++j) {
                bi.a(enumParticleTypes, bi2);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
    }

    @Override
    public AnimationFactory getFactory() {
        return this.q;
    }

    public boolean func_70104_M() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    protected SoundEvent func_184639_G() {
        block6: {
            block7: {
                try {
                    try {
                        try {
                            if (this.func_70681_au().nextInt(10000) != 0) break block6;
                            if (!this.field_70170_p.field_72995_K) break block7;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bi.b(concurrentModificationException);
                        }
                        if (!(Minecraft.func_71410_x().field_71439_g.func_174791_d().func_72438_d(this.func_174791_d()) < 10.0)) break block7;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bi.b(concurrentModificationException);
                    }
                    this.c("whopa");
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            return az_0.a(az_0.MISC_FART);
        }
        return null;
    }

    public float F() {
        return 0.0f;
    }

    public float i() {
        return 0.0f;
    }

    @SideOnly(value=Side.CLIENT)
    public Vec3d d(String string) {
        return this.b(string, false, 0.0f);
    }

    @SideOnly(value=Side.CLIENT)
    public MatrixStack a(String string, boolean bl2, float f2) {
        Object object;
        ArrayList<GeoBone> arrayList;
        GeoBone geoBone;
        block11: {
            block10: {
                AnimationProcessor<?> animationProcessor = this.N();
                IBone iBone = animationProcessor.getBone(string);
                try {
                    if (iBone == null) {
                        return new MatrixStack();
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                geoBone = (GeoBone)iBone;
                arrayList = new ArrayList<GeoBone>();
                object = geoBone;
                while (((GeoBone)object).parent != null) {
                    GeoBone geoBone2 = ((GeoBone)object).parent;
                    arrayList.add(geoBone2);
                    object = geoBone2;
                }
                Collections.reverse(arrayList);
                object = new MatrixStack();
                try {
                    if (!this.j()) break block10;
                    ((MatrixStack)object).rotateY((float)(-Math.toRadians(this.d().floatValue())));
                    break block11;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
            }
            try {
                if (bl2) {
                    ((MatrixStack)object).rotateY((float)(-Math.toRadians(f2)));
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        for (GeoBone geoBone3 : arrayList) {
            ((MatrixStack)object).translate(geoBone3);
            ((MatrixStack)object).moveToPivot(geoBone3);
            ((MatrixStack)object).rotate(geoBone3);
            ((MatrixStack)object).scale(geoBone3);
            ((MatrixStack)object).moveBackFromPivot(geoBone3);
        }
        ((MatrixStack)object).translate(geoBone);
        ((MatrixStack)object).moveToPivot(geoBone);
        ((MatrixStack)object).rotate(geoBone);
        ((MatrixStack)object).scale(geoBone);
        object = this.a((MatrixStack)object);
        return object;
    }

    protected MatrixStack a(MatrixStack matrixStack) {
        return matrixStack;
    }

    @SideOnly(value=Side.CLIENT)
    public Vec3d b(String string, boolean bl2, float f2) {
        MatrixStack matrixStack = this.a(string, bl2, f2);
        Matrix4f matrix4f = matrixStack.getModelMatrix();
        return new Vec3d((double)(-matrix4f.m03), (double)matrix4f.m13, (double)(-matrix4f.m23));
    }

    @SideOnly(value=Side.CLIENT)
    public Vec3d b(String string) {
        return this.d(string).func_178787_e(this.func_174791_d());
    }

    @SideOnly(value=Side.CLIENT)
    public float H() {
        AnimationProcessor<?> animationProcessor = this.N();
        IBone iBone = animationProcessor.getBone("girlCam");
        try {
            if (iBone == null) {
                return 0.0f;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        float f2 = iBone.getPivotY();
        f2 = this.a(f2);
        return f2 / 16.0f;
    }

    protected float a(float f2) {
        return f2;
    }

    public AnimatedGeoModel<? extends bi> v() {
        Minecraft minecraft = Minecraft.func_71410_x();
        Render render = minecraft.func_175598_ae().func_78713_a((Entity)this);
        try {
            if (render == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (!(render instanceof bw_0)) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        GeoEntityRenderer geoEntityRenderer = (GeoEntityRenderer)render;
        GeoModelProvider geoModelProvider = geoEntityRenderer.getGeoModelProvider();
        try {
            if (geoModelProvider == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (!(geoModelProvider instanceof AnimatedGeoModel)) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return (AnimatedGeoModel)geoModelProvider;
    }

    public AnimationProcessor<?> N() {
        return this.v().getAnimationProcessor();
    }

    public boolean b(int n) {
        boolean bl2;
        ArrayList<Integer> arrayList = this.S();
        try {
            if (arrayList.size() - 1 < n) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            bl2 = (Integer)arrayList.get(n) == 101;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return bl2;
    }

    public am_0 c(int n) {
        return am_0.a;
    }

    public void c(List<Integer> list) {
        block5: {
            try {
                try {
                    if (this instanceof cC || this instanceof cj) break block5;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int n : list) {
            cC.c(stringBuilder, n);
        }
        this.D.func_187227_b(cC.K, (Object)stringBuilder.toString());
    }

    public String k() {
        block4: {
            try {
                try {
                    if (!(this instanceof cC) && !(this instanceof cj)) break block4;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                return (String)this.D.func_187225_a(cC.K);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        return "";
    }

    public static String b(List<Integer> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int n : list) {
            stringBuilder.append(n);
            stringBuilder.append("-");
        }
        return stringBuilder.toString();
    }

    public static List<Integer> e(String string) {
        String[] stringArray;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (String string2 : stringArray = string.split("-")) {
            arrayList.add(Integer.parseInt(string2));
        }
        return arrayList;
    }

    public static List<Integer> k(UUID uUID) {
        ArrayList<Integer> arrayList;
        block6: {
            bi bi2;
            try {
                bi2 = Main.proxy instanceof ClientProxy ? bi.f(uUID) : bi.d(uUID);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            bi bi3 = bi2;
            arrayList = new ArrayList<Integer>(bi3.T());
            try {
                try {
                    if (!(bi3 instanceof cC) && !(bi3 instanceof cj)) break block6;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bi.b(concurrentModificationException);
                }
                arrayList.addAll(bi.e((String)bi3.func_184212_Q().func_187225_a(cC.K)));
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
        }
        return arrayList;
    }

    public ArrayList<Integer> T() {
        return new ArrayList<Integer>();
    }

    public List<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> a(UUID uUID) {
        try {
            if (this.w != null) {
                return this.w;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        ArrayList<Integer> arrayList = this.S();
        try {
            if (arrayList.isEmpty()) {
                this.w = new ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>>();
                return this.w;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> arrayList2 = new ArrayList<Map.Entry<bQ, Map.Entry<List<String>, Integer>>>();
        List<Integer> list = bi.k(uUID);
        try {
            for (int j = 0; j < arrayList.size(); ++j) {
                arrayList2.add(new AbstractMap.SimpleEntry<bQ, AbstractMap.SimpleEntry<List<String>, Integer>>(bQ.GIRL_SPECIFIC, new AbstractMap.SimpleEntry<List<String>, Integer>(this.e((Integer)arrayList.get(j)), list.get(j))));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        this.w = arrayList2;
        return arrayList2;
    }

    public void a(List<Map.Entry<bQ, Map.Entry<List<String>, Integer>>> list) {
        this.w = list;
    }

    public void a(int n, int n2) {
        try {
            if (this.w == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (this.w.size() - 1 < n) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        Map.Entry<bQ, Map.Entry<List<String>, Integer>> entry = this.w.get(n);
        entry.getValue().setValue(n2);
        this.w.set(n, entry);
    }

    private List<String> e(int n) {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            for (int j = 0; j < n; ++j) {
                arrayList.add("");
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        return arrayList;
    }

    public ArrayList<Integer> S() {
        return new ArrayList<Integer>();
    }

    public List<Integer> U() {
        return new ArrayList<Integer>();
    }

    public void f(String string) {
        this.D.func_187227_b(c, (Object)string);
    }

    public String M() {
        return (String)this.D.func_187225_a(c);
    }

    public static String a(HashSet<String> hashSet) {
        try {
            if (hashSet == null) {
                return "";
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        try {
            if (hashSet.isEmpty()) {
                return "";
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bi.b(concurrentModificationException);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : hashSet) {
            stringBuilder.append(string);
            stringBuilder.append("#");
        }
        return stringBuilder.toString();
    }

    public HashSet<String> K() {
        String string = this.M();
        String[] stringArray = string.split("#");
        HashSet<String> hashSet = new HashSet<String>();
        for (String string2 : stringArray) {
            try {
                if ("".equals(string2)) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            try {
                if ("cross".equals(string2)) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bi.b(concurrentModificationException);
            }
            hashSet.add(string2);
        }
        return hashSet;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean C() {
        return true;
    }

    private static ConcurrentModificationException b(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }

    public static enum a {
        WALK,
        FAST_WALK,
        RUN;

    }
}

