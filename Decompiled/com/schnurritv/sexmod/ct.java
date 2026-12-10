/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  javax.vecmath.Vector2f
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.item.EntityItem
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
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$KeyInputEvent
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  org.apache.logging.log4j.Level
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ClientProxy;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.R;
import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.a6;
import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.am_0;
import com.schnurritv.sexmod.as_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.ba_0;
import com.schnurritv.sexmod.bc;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bg_0;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.c6;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.w_0;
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
import javax.vecmath.Vector2f;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.item.EntityItem;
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
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Level;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ct
extends cC {
    public static final bc aN = bc.DARK_GREEN;
    public static final Vec3i ad = new Vec3i(11, 6, 11);
    public static final Vec3d V = new Vec3d(5.0, 1.0, 9.0);
    public static final Vec3d aJ = new Vec3d(3.0, -1.0, 6.0);
    public static final Vec3d aj = new Vec3d(1.0, 1.0, 5.0);
    public static final Vec3d an = new Vec3d(-6.0, -1.0, 3.0);
    public static final Vec3d Z = new Vec3d(5.0, 1.0, 1.0);
    public static final Vec3d aP = new Vec3d(-3.0, -1.0, -6.0);
    public static final Vec3d ao = new Vec3d(9.0, 1.0, 5.0);
    public static final Vec3d P = new Vec3d(0.0, -1.0, -4.0);
    public static final Vec3d aI = new Vec3d(1.0, -1.0, -3.0);
    public static final Vec3d ae = new Vec3d(-1.0, -1.0, -3.0);
    public static final Vec3d af = new Vec3d(6.0, -1.0, -3.0);
    public static final int ax = 39;
    public static final int av = 15;
    public static final int aC = 8400;
    static final int Y = 45;
    static final int R = 32000;
    static final int ay = 26;
    static final int ai = 205;
    static final int O = 100;
    static final int aM = 1200;
    static final int aG = 30;
    static final int ap = 37;
    static final float ar = 2.0f;
    static final int U = 5;
    static final int aK = 100;
    static final int aU = 20;
    static final float T = 0.825f;
    static final Vector2f aE = new Vector2f(0.5f, 0.99f);
    static final HashSet<Item> au = new HashSet<Item>(Arrays.asList(Items.field_151013_M, Items.field_151136_bY, Items.field_151043_k, Items.field_151153_ao, Items.field_151006_E, Items.field_151011_C, Items.field_151005_D, Items.field_151010_B, Items.field_151150_bK, Items.field_151169_ag, Items.field_151151_aj, Items.field_151171_ah, Items.field_151149_ai, Items.field_151043_k, Items.field_151074_bl, Item.func_150898_a((Block)Blocks.field_150340_R), Item.func_150898_a((Block)Blocks.field_150352_o)));
    public static final DataParameter<String> az = EntityDataManager.func_187226_a(ct.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(122);
    public static final DataParameter<String> ag = EntityDataManager.func_187226_a(ct.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(123);
    public static final DataParameter<ItemStack> aa = EntityDataManager.func_187226_a(ct.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(124);
    public static final DataParameter<Boolean> as = EntityDataManager.func_187226_a(ct.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(125);
    public static final DataParameter<Boolean> aH = EntityDataManager.func_187226_a(ct.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(126);
    public boolean aB = false;
    public boolean aw = false;
    public float M = 0.0f;
    public long X = -1L;
    public Vec3d aT = Vec3d.field_186680_a;
    List<UUID> al = new ArrayList<UUID>();
    int aF = 31520;
    int am = -1;
    public int aQ = -1;
    boolean aW = false;
    BlockPos aV = null;
    int aX = 0;
    int aq = 0;
    int N = 0;
    int ab = -1;
    int ah = 0;
    long aS = 0L;
    List<ct> ac = new ArrayList<ct>();
    int aR = -1;
    int aA = -1;
    bj_0 aD = null;
    public float Q = 1.0f;
    int S = -1;
    boolean ak = true;
    boolean aL = true;
    boolean W = false;
    String aO = "";
    boolean at = false;

    public ct(World world) {
        super(world);
        this.func_70105_a(ct.aE.x, ct.aE.y);
    }

    public ct(World world, @Nonnull String string, int n) {
        this(world);
        this.D.func_187227_b(ag, (Object)string);
        this.D.func_187227_b(K, (Object)this.a(new StringBuilder(), n));
    }

    public ct(World world, boolean bl2, float f2, Vec3d vec3d) {
        this(world);
        if (!bl2) {
            return;
        }
        this.D.func_187227_b(K, (Object)this.b(new StringBuilder()));
        this.M = f2;
        this.aT = vec3d;
        this.aw = true;
        this.a(vec3d);
        this.b(f2);
        this.b(bj_0.SIT);
        this.a(true);
        this.func_70107_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    @Override
    public void w() {
        super.w();
        this.d((UUID)null);
        this.field_70145_X = false;
        this.func_189654_d(false);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        w_0 w_02 = w_0.values()[this.func_70681_au().nextInt(w_0.values().length)];
        this.D.func_187214_a(H, (Object)new BlockPos(w_02.a()));
        this.D.func_187214_a(G, (Object)aN.name());
        this.D.func_187214_a(az, (Object)"");
        this.D.func_187214_a(ag, (Object)"");
        this.D.func_187214_a(aa, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(as, (Object)false);
        this.D.func_187214_a(aH, (Object)false);
    }

    @Override
    protected void d() {
        bg_0.a();
    }

    public void func_70106_y() {
        try {
            super.func_70106_y();
            this.d((UUID)null);
            if (this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        ItemStack itemStack = (ItemStack)this.D.func_187225_a(aa);
        try {
            if (itemStack == ItemStack.field_190927_a) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityItem entityItem = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, itemStack);
        this.field_70170_p.func_72838_d((Entity)entityItem);
    }

    @Override
    public void a(String string, UUID uUID) {
        try {
            if ("take ur stuff back".equals(string)) {
                this.b(bj_0.START_THROWING);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if ("use her".equals(string)) {
                this.b(uUID);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    public void b(UUID uUID) {
        this.aR = 0;
        ba_0.b();
        bE.a(false);
        this.g(uUID);
    }

    public void a(UUID uUID) {
        this.aA = 0;
        ba_0.b();
        bE.a(false);
        this.g(uUID);
    }

    @Override
    public String P() {
        return "Goblin";
    }

    public float func_70047_e() {
        return 0.75f;
    }

    @Override
    public float s() {
        return 0.1f;
    }

    public void d(UUID uUID) {
        try {
            if (uUID == null) {
                this.D.func_187227_b(az, (Object)"");
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.D.func_187227_b(az, (Object)uUID.toString());
    }

    @Nullable
    public UUID a() {
        String string = (String)this.D.func_187225_a(az);
        try {
            if ("".equals(string)) {
                return null;
            }
        }
        catch (Exception exception) {
            throw ct.a(exception);
        }
        try {
            return UUID.fromString((String)this.D.func_187225_a(az));
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    protected String b(StringBuilder stringBuilder) {
        ct.b(stringBuilder, 3);
        ct.b(stringBuilder, 2);
        ct.b(stringBuilder, 2);
        ct.c(stringBuilder, 7);
        ct.c(stringBuilder, 7);
        ct.b(stringBuilder, 5);
        ct.b(stringBuilder, c6.values().length - 1);
        ct.b(stringBuilder, bc.values().length - 1);
        ct.b(stringBuilder, w_0.values().length - 1);
        ct.c(stringBuilder, 1);
        return stringBuilder.toString();
    }

    @Override
    protected String a(StringBuilder stringBuilder) {
        ct.b(stringBuilder, 3);
        ct.b(stringBuilder, 2);
        ct.b(stringBuilder, 2);
        ct.b(stringBuilder, 8);
        ct.b(stringBuilder, 8);
        ct.b(stringBuilder, 5);
        ct.b(stringBuilder, c6.values().length - 1);
        ct.b(stringBuilder, bc.values().length - 1);
        ct.b(stringBuilder, w_0.values().length - 1);
        ct.c(stringBuilder, 0);
        return stringBuilder.toString();
    }

    @Override
    public ArrayList<Integer> S() {
        return new ArrayList<Integer>(){
            {
                this.add(4);
                this.add(3);
                this.add(3);
                this.add(16);
                this.add(16);
                this.add(6);
                this.add(c6.values().length);
                this.add(bc.values().length);
                this.add(w_0.values().length);
            }
        };
    }

    @Override
    public List<Integer> U() {
        return Collections.singletonList(2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public am_0 c(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    public void c(List<Integer> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int n : list) {
            ct.c(stringBuilder, n);
        }
        try {
            ct.c(stringBuilder, Integer.parseInt(ct.a(this)[9]));
            this.D.func_187227_b(K, (Object)stringBuilder.toString());
            if (Main.proxy instanceof ClientProxy) {
                bg_0.a();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    void f() {
        try {
            if (this.w == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : this.w) {
            int n = (Integer)((Map.Entry)entry.getValue()).getValue();
            ct.c(stringBuilder, n);
        }
        ct.c(stringBuilder, Integer.parseInt(ct.a(this)[9]));
        this.D.func_187227_b(K, (Object)stringBuilder.toString());
        bg_0.a();
    }

    protected String a(StringBuilder stringBuilder, int n) {
        ct.b(stringBuilder, 3);
        ct.b(stringBuilder, 2);
        ct.b(stringBuilder, 2);
        ct.b(stringBuilder, 7);
        ct.b(stringBuilder, 7);
        ct.b(stringBuilder, 5);
        ct.b(stringBuilder, c6.values().length - 1);
        ct.c(stringBuilder, n);
        ct.b(stringBuilder, w_0.values().length - 1);
        ct.c(stringBuilder, 0);
        return stringBuilder.toString();
    }

    @Override
    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        try {
            super.func_70014_b(nBTTagCompound);
            nBTTagCompound.func_74778_a("bodyColor", (String)this.D.func_187225_a(G));
            nBTTagCompound.func_74768_a("eyeColorX", ((BlockPos)this.D.func_187225_a(H)).func_177958_n());
            nBTTagCompound.func_74768_a("eyeColorY", ((BlockPos)this.D.func_187225_a(H)).func_177956_o());
            nBTTagCompound.func_74768_a("eyeColorZ", ((BlockPos)this.D.func_187225_a(H)).func_177952_p());
            nBTTagCompound.func_74778_a("model", (String)this.D.func_187225_a(K));
            nBTTagCompound.func_74778_a("girlID", (String)this.D.func_187225_a(v));
            nBTTagCompound.func_74778_a("queen", (String)this.D.func_187225_a(ag));
            nBTTagCompound.func_74757_a("isQueen", this.aw);
            nBTTagCompound.func_74757_a("isTamed", ((Boolean)this.D.func_187225_a(as)).booleanValue());
            nBTTagCompound.func_74768_a("robTicks", this.aF);
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        nBTTagCompound.func_74757_a("preggo", ((Boolean)this.D.func_187225_a(aH)).booleanValue());
        nBTTagCompound.func_74776_a("throneRot", this.M);
        nBTTagCompound.func_74780_a("thronePosX", this.aT.field_72450_a);
        nBTTagCompound.func_74780_a("thronePosY", this.aT.field_72448_b);
        nBTTagCompound.func_74780_a("thronePosZ", this.aT.field_72449_c);
        nBTTagCompound.func_74772_a("impregnationTick", this.X);
        try {
            for (int j = 0; j < this.al.size(); ++j) {
                nBTTagCompound.func_74778_a("guard" + j, this.al.get(j).toString());
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    @Override
    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        block10: {
            super.func_70037_a(nBTTagCompound);
            this.aw = nBTTagCompound.func_74767_n("isQueen");
            this.D.func_187227_b(K, (Object)nBTTagCompound.func_74779_i("model"));
            this.D.func_187227_b(G, (Object)nBTTagCompound.func_74779_i("bodyColor"));
            String[] stringArray = ct.a(this);
            try {
                try {
                    if (Integer.parseInt(stringArray[3]) <= 7 && Integer.parseInt(stringArray[4]) <= 7) break block10;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                this.D.func_187227_b(K, (Object)this.a(new StringBuilder(), this.h()));
                Main.LOGGER.log(Level.INFO, "updated an old Goblin");
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        try {
            this.D.func_187227_b(H, (Object)new BlockPos(nBTTagCompound.func_74762_e("eyeColorX"), nBTTagCompound.func_74762_e("eyeColorY"), nBTTagCompound.func_74762_e("eyeColorZ")));
            this.D.func_187227_b(v, (Object)nBTTagCompound.func_74779_i("girlID"));
            this.D.func_187227_b(ag, (Object)nBTTagCompound.func_74779_i("queen"));
            this.D.func_187227_b(as, (Object)nBTTagCompound.func_74767_n("isTamed"));
            this.aF = nBTTagCompound.func_74762_e("robTicks");
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.M = nBTTagCompound.func_74760_g("throneRot");
        this.aT = new Vec3d(nBTTagCompound.func_74769_h("thronePosX"), nBTTagCompound.func_74769_h("thronePosY"), nBTTagCompound.func_74769_h("thronePosZ"));
        int n = 0;
        try {
            while (!"".equals(nBTTagCompound.func_74779_i("guard" + n))) {
                this.al.add(UUID.fromString(nBTTagCompound.func_74779_i("guard" + n)));
                ++n;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.D.func_187227_b(aH, (Object)nBTTagCompound.func_74767_n("preggo"));
        this.X = nBTTagCompound.func_74763_f("impregnationTick");
    }

    protected boolean func_184645_a(EntityPlayer entityPlayer, EnumHand enumHand) {
        block16: {
            block15: {
                block12: {
                    block14: {
                        block13: {
                            try {
                                if (this.field_70170_p.field_72995_K) {
                                    return true;
                                }
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                            try {
                                if (this.aw) {
                                    return true;
                                }
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                            try {
                                try {
                                    if (this.D() != bj_0.RUN) break block12;
                                    if (!((double)this.func_70032_d((Entity)entityPlayer) > 3.5)) break block13;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                entityPlayer.func_146105_b((ITextComponent)new TextComponentString("get a bit closer..."), true);
                                break block14;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                        }
                        this.a(entityPlayer.func_174791_d());
                        this.b(entityPlayer.field_70177_z);
                        this.b(bj_0.CATCH);
                        this.D.func_187227_b(n, (Object)"bj");
                        this.d(entityPlayer.getPersistentID());
                        this.g(entityPlayer.getPersistentID());
                        this.func_70661_as().func_75499_g();
                        this.field_70159_w = 0.0;
                        this.field_70181_x = 0.0;
                        this.field_70179_y = 0.0;
                    }
                    return true;
                }
                try {
                    if (!this.e(entityPlayer.getPersistentID())) break block15;
                    entityPlayer.func_146105_b((ITextComponent)new TextComponentString("you are already carrying a Goblin"), true);
                    break block16;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
            }
            this.d(entityPlayer.getPersistentID());
            this.b(bj_0.PICK_UP);
            this.am = 45;
            this.a(false);
            this.D.func_187227_b(as, (Object)true);
            this.func_70661_as().func_75499_g();
        }
        return true;
    }

    boolean e(UUID uUID) {
        try {
            if (uUID == null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            for (bi bi2 : bi.J()) {
                try {
                    if (!(bi2 instanceof ct)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                try {
                    if (bi2.field_70170_p.field_72995_K) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                try {
                    if (bi2.field_70128_L) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                if (!uUID.equals(((ct)bi2).a())) continue;
                return true;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        return false;
    }

    @Override
    protected void func_184651_r() {
        this.u = new a_((EntityLiving)this, EntityPlayer.class, 2.0f, 1.0f);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new as_0((EntityLiving)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.u);
    }

    @Override
    public void func_70619_bc() {
        super.func_70619_bc();
        this.k();
        this.A();
        this.i();
        this.z();
        this.o();
        this.L();
        this.K();
        this.T();
        this.N();
        this.G();
        this.R();
        this.u();
        this.p();
        this.D();
    }

    public boolean func_70067_L() {
        bj_0 bj_02 = this.D();
        try {
            if (bj_02 == bj_0.THROWN) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (bj_02 == bj_0.RUN) {
                return super.func_70067_L();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (bj_02 == bj_0.AWAIT_PICK_UP) {
                return super.func_70067_L();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.a() != null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (bj_02 != bj_0.NULL) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return super.func_70067_L();
    }

    void a(EntityPlayer entityPlayer) {
        float f2;
        double d2;
        double d3;
        Vec3d vec3d;
        Vec3d vec3d2;
        bg bg2 = bg.e(entityPlayer.getPersistentID());
        try {
            Vec3d vec3d3;
            vec3d2 = vec3d3;
            vec3d = vec3d3;
            d3 = entityPlayer.field_70165_t;
            d2 = entityPlayer.field_70163_u;
            f2 = bg2 == null ? entityPlayer.eyeHeight : bg2.func_70047_e();
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        vec3d2(d3, d2 + (double)f2, entityPlayer.field_70161_v);
        Vec3d vec3d4 = vec3d;
        Vec3d vec3d5 = new Vec3d(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
        double d4 = vec3d5.func_72438_d(vec3d4);
        double d5 = vec3d4.field_72448_b - vec3d5.field_72448_b;
        this.field_70125_A = (float)(-(Math.sin(d5 / d4) * 57.29577951308232));
    }

    void D() {
        block31: {
            block30: {
                block27: {
                    int n;
                    int n2;
                    block29: {
                        block28: {
                            block25: {
                                try {
                                    if (!((Boolean)this.D.func_187225_a(as)).booleanValue()) {
                                        return;
                                    }
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                try {
                                    if (this.r() != null) {
                                        return;
                                    }
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                try {
                                    if (this.D() != bj_0.NULL) {
                                        return;
                                    }
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 15.0);
                                try {
                                    try {
                                        if (entityPlayer == null || !(entityPlayer.func_70032_d((Entity)this) < 2.0f)) break block25;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw ct.a(concurrentModificationException);
                                    }
                                    this.a(entityPlayer);
                                    this.func_70661_as().func_75499_g();
                                    return;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                            }
                            try {
                                try {
                                    block26: {
                                        try {
                                            try {
                                                if (this.aV == null || this.func_70011_f(this.aV.func_177958_n(), this.aV.func_177956_o(), this.aV.func_177952_p()) > this.Q()) break block26;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw ct.a(concurrentModificationException);
                                            }
                                            if (this.aX <= 100) break block27;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw ct.a(concurrentModificationException);
                                        }
                                    }
                                    if (!this.func_70681_au().nextBoolean()) break block28;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                n2 = 1;
                                break block29;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                        }
                        n2 = -1;
                    }
                    int n3 = n2 * this.func_70681_au().nextInt(5);
                    try {
                        n = this.func_70681_au().nextBoolean() ? 1 : -1;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ct.a(concurrentModificationException);
                    }
                    int n4 = n * this.func_70681_au().nextInt(5);
                    int n5 = b1.a(this.field_70170_p, this.func_180425_c().func_177958_n() + n3, this.func_180425_c().func_177952_p() + n4);
                    this.aV = new BlockPos(this.func_180425_c().func_177958_n() + n3, n5, this.func_180425_c().func_177952_p() + n4);
                    this.aX = 0;
                }
                try {
                    if (!(Math.sqrt(this.aV.func_177951_i((Vec3i)this.func_180425_c())) > 2.0)) break block30;
                    this.func_70661_as().func_75492_a((double)this.aV.func_177958_n(), (double)this.aV.func_177956_o(), (double)this.aV.func_177952_p(), (double)0.3f);
                    this.e();
                    break block31;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
            }
            ++this.aX;
        }
    }

    double Q() {
        return Math.sqrt(800.0);
    }

    void p() {
        try {
            if (this.D() != bj_0.STAND_UP) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.aq < 37) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.aq = 0;
        this.b(bj_0.NULL);
    }

    void u() {
        try {
            if (this.D() != bj_0.THROWN) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (!this.field_70122_E) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.N < 30) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.N = 0;
        this.b(bj_0.STAND_UP);
    }

    void R() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (!((Boolean)this.D.func_187225_a(aH)).booleanValue()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.X + 8400L < this.field_70170_p.func_82737_E()) {
                this.D.func_187227_b(aH, (Object)false);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    void G() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.ac.isEmpty()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        boolean bl2 = false;
        for (ct ct2 : this.ac) {
            if (!((Boolean)ct2.func_184212_Q().func_187225_a(as)).booleanValue()) continue;
            bl2 = true;
        }
        try {
            if (!bl2) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.a("Farewell my knight. You are welcome once I am breedable again.");
        for (ct ct2 : this.ac) {
            try {
                if (((Boolean)ct2.func_184212_Q().func_187225_a(as)).booleanValue()) continue;
                ct2.b(bj_0.VANISH);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        this.ac.clear();
        this.g(null);
    }

    void N() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.S == -1) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.S < 100) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.S = -1;
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                this.x();
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                this.x();
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.g(null);
        for (ct ct2 : this.ac) {
            ct2.g(null);
        }
        List<ct> list = this.g();
        float f2 = this.M + 180.0f;
        Vec3d vec3d = this.aT.func_178787_e(ct.a(aI, f2));
        Vec3d vec3d2 = this.aT.func_178787_e(ct.a(ae, f2));
        Vec3d vec3d3 = this.aT.func_178787_e(ct.a(P, f2));
        ct ct3 = (ct)list.get(0);
        ct ct4 = (ct)list.get(1);
        ct3.a(vec3d);
        ct4.a(vec3d2);
        ct3.b(0.0f);
        ct4.b(0.0f);
        ct3.a(true);
        ct4.a(true);
        ct3.b(bj_0.AWAIT_PICK_UP);
        ct4.b(bj_0.AWAIT_PICK_UP);
        ct3.func_189654_d(false);
        ct4.func_189654_d(false);
        entityPlayer.func_189654_d(false);
        ct3.field_70145_X = false;
        ct4.field_70145_X = false;
        entityPlayer.field_70145_X = false;
        entityPlayer.field_70177_z = f2;
        entityPlayer.field_70125_A = 30.0f;
        entityPlayer.func_70634_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
        at_0.a.sendTo((IMessage)new a5(true), (EntityPlayerMP)entityPlayer);
        this.a("Thanks to you, my clan is soon going to get a few new members! In return I will bear of one of my guards to serve as your personal Onahole. Choose wisely~");
    }

    void T() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.ab == -1) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.ab < 205) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.ab = -1;
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        Vec3d vec3d = ct.a(new Vec3d(0.0, 0.15625 - (double)entityPlayer.func_70047_e(), -0.8859375), this.M - 180.0f);
        vec3d = vec3d.func_178787_e(this.o());
        entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }

    public static Vec3d a(Vec3d vec3d, float f2) {
        return ct.a(vec3d, 0.0f, f2);
    }

    public static Vec3d a(Vec3d vec3d, float f2, float f3) {
        Vec3d vec3d2 = new Vec3d(vec3d.field_72450_a, vec3d.field_72448_b * Math.cos((double)f2 * (Math.PI / 180)) - vec3d.field_72449_c * Math.sin((double)f2 * (Math.PI / 180)), vec3d.field_72448_b * Math.sin((double)f2 * (Math.PI / 180)) + vec3d.field_72449_c * Math.cos((double)f2 * (Math.PI / 180)));
        Vec3d vec3d3 = new Vec3d(-Math.sin((double)(f3 + 90.0f) * (Math.PI / 180)) * vec3d2.field_72450_a - Math.sin((double)f3 * (Math.PI / 180)) * vec3d2.field_72449_c, vec3d2.field_72448_b, Math.cos((double)(f3 + 90.0f) * (Math.PI / 180)) * vec3d2.field_72450_a + Math.cos((double)f3 * (Math.PI / 180)) * vec3d2.field_72449_c);
        return vec3d3;
    }

    void K() {
        ct ct2;
        Vec3d vec3d;
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.D() != bj_0.JUMP_0) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.ah < 26) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.ah = 0;
        switch ((int)this.M) {
            case 90: {
                vec3d = this.aT.func_178787_e(an);
                break;
            }
            case 180: {
                vec3d = this.aT.func_178787_e(aP);
                break;
            }
            case -90: {
                vec3d = this.aT.func_178787_e(af);
                break;
            }
            default: {
                vec3d = this.aT.func_178787_e(aJ);
            }
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.a(vec3d);
        this.b(this.M);
        this.b(bj_0.BREEDING_INTRO_0);
        this.field_70145_X = true;
        this.func_189654_d(true);
        Vec3d vec3d2 = ct.a(new Vec3d(0.0, 0.44375 - (double)entityPlayer.eyeHeight, -0.7875), this.M - 180.0f);
        entityPlayer.field_70145_X = true;
        entityPlayer.func_189654_d(true);
        entityPlayer.func_70634_a(vec3d2.field_72450_a + vec3d.field_72450_a, vec3d2.field_72448_b + vec3d.field_72448_b, vec3d2.field_72449_c + vec3d.field_72449_c);
        List<ct> list = this.g();
        if (list.size() >= 1) {
            ct2 = list.get(0);
            ct2.a(vec3d);
            ct2.b(this.M);
            ct2.b(bj_0.BREEDING_INTRO_1);
            ct2.field_70145_X = true;
            ct2.func_189654_d(true);
        }
        if (list.size() >= 2) {
            ct2 = list.get(1);
            ct2.a(vec3d);
            ct2.b(this.M);
            ct2.b(bj_0.BREEDING_INTRO_2);
            ct2.field_70145_X = true;
            ct2.func_189654_d(true);
        }
        this.ab = 0;
    }

    AxisAlignedBB a(Vec3d vec3d, Vec3d vec3d2) {
        return new AxisAlignedBB(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
    }

    void L() {
        EntityPlayer entityPlayer;
        block27: {
            block28: {
                try {
                    if (!this.aw) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                try {
                    if (this.r() != null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                Vec3d vec3d = null;
                switch ((int)this.M) {
                    case 0: {
                        vec3d = Z;
                        break;
                    }
                    case 90: {
                        vec3d = ao;
                        break;
                    }
                    case 180: {
                        vec3d = V;
                        break;
                    }
                    case -90: {
                        vec3d = aj;
                    }
                }
                try {
                    if (vec3d == null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                Vec3d vec3d2 = this.aT.func_178786_a(0.5, 0.0, 0.5).func_178788_d(vec3d);
                AxisAlignedBB axisAlignedBB = this.a(vec3d2, vec3d2.func_72441_c((double)ad.func_177958_n(), (double)ad.func_177956_o(), (double)ad.func_177952_p()));
                List list = this.field_70170_p.func_72872_a(EntityPlayer.class, axisAlignedBB);
                try {
                    if (list.isEmpty()) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                entityPlayer = (EntityPlayer)list.get(0);
                try {
                    if (!entityPlayer.field_70122_E) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                try {
                    try {
                        if (!((Boolean)this.D.func_187225_a(aH)).booleanValue()) break block27;
                        if (this.aS + 1200L >= this.field_70170_p.func_82737_E()) break block28;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ct.a(concurrentModificationException);
                    }
                    entityPlayer.func_146105_b((ITextComponent)new TextComponentString("The Queen is still pregnant - so no breeding for you uwu"), true);
                    this.aS = this.field_70170_p.func_82737_E();
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
            }
            return;
        }
        UUID uUID = entityPlayer.getPersistentID();
        Vec3d vec3d = entityPlayer.func_174791_d();
        float f2 = entityPlayer.field_70177_z + 180.0f;
        at_0.a.sendTo((IMessage)new a5(false), (EntityPlayerMP)entityPlayer);
        this.g(uUID);
        this.b(bj_0.JUMP_0);
        this.a(vec3d);
        this.b(f2);
        this.a(true);
        List<ct> list = this.g();
        if (list.size() > 0) {
            ct ct2 = list.get(0);
            ct2.g(uUID);
            ct2.b(bj_0.JUMP_1);
            ct2.a(vec3d);
            ct2.b(f2);
            ct2.a(true);
            if (list.size() > 1) {
                ct ct3 = list.get(1);
                ct3.g(uUID);
                ct3.b(bj_0.JUMP_2);
                ct3.a(vec3d);
                ct3.b(f2);
                ct3.a(true);
            }
        }
    }

    List<ct> g() {
        ct ct22;
        try {
            if (this.ac.size() > 1) {
                return this.ac;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        for (ct ct22 : this.ac) {
            this.field_70170_p.func_72900_e((Entity)ct22);
        }
        this.ac.clear();
        ct ct3 = new ct(this.field_70170_p, this.A().toString(), this.h());
        ct3.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70170_p.func_72838_d((Entity)ct3);
        this.ac.add(ct3);
        ct22 = new ct(this.field_70170_p, this.A().toString(), this.h());
        ct22.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70170_p.func_72838_d((Entity)ct22);
        this.ac.add(ct22);
        return this.ac;
    }

    void k() {
        block11: {
            try {
                if (this.aW) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                try {
                    try {
                        try {
                            this.field_70145_X = false;
                            this.func_189654_d(false);
                            if (this.aw || ((Boolean)this.D.func_187225_a(as)).booleanValue()) break block11;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ct.a(concurrentModificationException);
                        }
                        if (((String)this.D.func_187225_a(ag)).equals("")) break block11;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ct.a(concurrentModificationException);
                    }
                    if (this.D() != bj_0.NULL) break block11;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                this.field_70170_p.func_72900_e((Entity)this);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        this.aW = true;
    }

    void H() {
        try {
            if (this.aQ == -1) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        ++this.aQ;
        if (this.aQ == 15) {
            Vec3d vec3d = this.r();
            float f2 = this.q();
            float f3 = this.j();
            this.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
            Vec3d vec3d2 = ct.a(new Vec3d(0.0, 0.0, 1.5), f2, f3);
            try {
                this.field_70159_w = vec3d2.field_72450_a;
                this.field_70181_x = vec3d2.field_72448_b;
                this.field_70179_y = vec3d2.field_72449_c;
                if (!this.field_70170_p.field_72995_K) {
                    this.b(f3);
                    this.field_70145_X = false;
                    this.func_189654_d(false);
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        try {
            if (this.aQ == 39) {
                this.aQ = -1;
                this.b(bj_0.THROWN);
                this.g(null);
                this.d((UUID)null);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    Vec3d r() {
        UUID uUID = this.a();
        try {
            if (uUID == null) {
                return this.func_174791_d();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return this.func_174791_d();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return entityPlayer.func_174791_d().func_72441_c(0.0, (double)entityPlayer.func_70047_e(), 0.0).func_178787_e(ct.a(new Vec3d((double)0.4f, 0.0, 0.0), this.q(), this.j()));
    }

    float j() {
        UUID uUID = this.a();
        try {
            if (uUID == null) {
                return 0.0f;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return 0.0f;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return entityPlayer.field_70759_as;
    }

    float q() {
        UUID uUID = this.a();
        try {
            if (uUID == null) {
                return 0.0f;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return 0.0f;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return entityPlayer.field_70125_A;
    }

    void o() {
        boolean bl2;
        try {
            if (!this.field_70122_E) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.D() != bj_0.RUN) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 100.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        double d2 = 20.0;
        do {
            int n;
            Vec3d vec3d;
            Vec3d vec3d2;
            Vec3d vec3d3;
            if (d2 <= 0.0) {
                return;
            }
            Vec3d vec3d4 = this.func_174791_d().func_178788_d(entityPlayer.func_174791_d());
            Vec3d vec3d5 = new Vec3d(Math.abs(vec3d4.field_72450_a), Math.abs(vec3d4.field_72448_b), Math.abs(vec3d4.field_72449_c));
            double d3 = vec3d5.field_72450_a / (vec3d5.field_72450_a + vec3d5.field_72449_c);
            double d4 = vec3d5.field_72449_c / (vec3d5.field_72450_a + vec3d5.field_72449_c);
            try {
                Vec3d vec3d6;
                vec3d3 = this.func_174791_d();
                vec3d2 = vec3d6;
                vec3d = vec3d6;
                n = vec3d4.field_72450_a > 0.0 ? 1 : -1;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            vec3d2((double)n * d3 * d2, 0.0, (double)(vec3d4.field_72449_c > 0.0 ? 1 : -1) * d4 * d2);
            Vec3d vec3d7 = vec3d3.func_178787_e(vec3d);
            PathNavigate pathNavigate = this.func_70661_as();
            pathNavigate.func_75499_g();
            bl2 = pathNavigate.func_75492_a(vec3d7.field_72450_a, vec3d7.field_72448_b, vec3d7.field_72449_c, (double)0.825f);
            d2 -= 1.0;
        } while (!bl2);
    }

    protected void func_70664_aZ() {
        block4: {
            try {
                try {
                    if (this.D() != bj_0.RUN || this.t()) break block4;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        super.func_70664_aZ();
    }

    boolean t() {
        boolean bl2;
        int n;
        Path path;
        block9: {
            PathNavigate pathNavigate = this.func_70661_as();
            path = pathNavigate.func_75505_d();
            try {
                if (path == null) {
                    return true;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            n = path.func_75873_e();
            int n2 = path.func_75874_d();
            try {
                try {
                    if (n2 != n && n2 - 1 != n) break block9;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                return true;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        PathPoint pathPoint = path.func_75877_a(n);
        PathPoint pathPoint2 = path.func_75877_a(n + 1);
        try {
            bl2 = pathPoint2.field_75837_b - pathPoint.field_75837_b == 1;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return bl2;
    }

    void z() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (((Boolean)this.D.func_187225_a(as)).booleanValue()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (((Boolean)this.D.func_187225_a(aH)).booleanValue()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.D() != bj_0.SIT) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.aF < 32000) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 3000.0);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (!entityPlayer.field_70122_E) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (entityPlayer.field_70160_al) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        Integer n = this.b(entityPlayer);
        try {
            if (n == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        Vec3d vec3d = entityPlayer.func_174791_d();
        Vec3d vec3d2 = this.func_174791_d();
        Vec3d vec3d3 = vec3d.func_178788_d(vec3d2);
        double d2 = Math.sqrt(vec3d3.field_72450_a * vec3d3.field_72450_a + vec3d3.field_72449_c * vec3d3.field_72449_c);
        try {
            if (d2 > 100.0) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        ItemStack itemStack = entityPlayer.field_71071_by.func_70301_a(n.intValue()).func_77946_l();
        ct ct2 = new ct(this.field_70170_p, this.A().toString(), this.h());
        Vec3d vec3d4 = ct.a(new Vec3d(0.0, 0.0, (double)-0.2f), entityPlayer.field_70759_as);
        ct2.func_70107_b(entityPlayer.field_70165_t + vec3d4.field_72450_a, entityPlayer.field_70163_u, entityPlayer.field_70161_v + vec3d4.field_72449_c);
        ct2.b(bj_0.RUN);
        this.field_70170_p.func_72838_d((Entity)ct2);
        ct2.D.func_187227_b(aa, (Object)itemStack);
        entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("<%s> I got your %s hehe~", ct2.P(), itemStack.func_82833_r())));
        entityPlayer.field_71071_by.func_70304_b(n.intValue());
        this.aF = 0;
    }

    int h() {
        return Integer.parseInt(ct.a(this)[7]);
    }

    @Nullable
    Integer b(EntityPlayer entityPlayer) {
        NonNullList nonNullList = entityPlayer.field_71071_by.field_70462_a;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int j = 0; j < nonNullList.size(); ++j) {
            ItemStack itemStack = (ItemStack)nonNullList.get(j);
            try {
                if (itemStack == ItemStack.field_190927_a) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                if (!au.contains(itemStack.func_77973_b())) continue;
                arrayList.add(j);
                continue;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        try {
            if (arrayList.isEmpty()) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return (Integer)arrayList.get(this.func_70681_au().nextInt(arrayList.size()));
    }

    void i() {
        try {
            if (!this.aw) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.r() != null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.a(this.aT);
        this.b(this.M);
        this.a(true);
        this.func_189654_d(true);
        this.b(bj_0.SIT);
    }

    @Override
    public void func_70071_h_() {
        block4: {
            try {
                try {
                    this.f();
                    this.O();
                    this.H();
                    super.func_70071_h_();
                    this.B();
                    this.C();
                    this.b();
                    if (!this.field_70170_p.field_72995_K) break block4;
                    this.s();
                    this.v();
                    if (this.a() == null) break block4;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                this.field_70145_X = true;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
    }

    void O() {
        bj_0 bj_02;
        block4: {
            bj_02 = this.D();
            try {
                try {
                    if (this.aD == bj_0.START_THROWING || bj_02 != bj_0.START_THROWING) break block4;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                this.aQ = 0;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        this.aD = bj_02;
    }

    public void func_70015_d(int n) {
        try {
            if (this.a() == null) {
                super.func_70015_d(n);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    void b() {
        try {
            if (this.D() != bj_0.VANISH) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            this.Q -= 0.05f;
            if (this.Q > 0.0f) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.field_70170_p.func_72900_e((Entity)this);
    }

    void C() {
        block16: {
            try {
                if (((Boolean)this.D.func_187225_a(as)).booleanValue()) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                if (this.D() != bj_0.THROWN) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                try {
                    if (this.field_70122_E || this.func_70090_H()) break block16;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        try {
            this.Q = (float)((double)this.Q - 0.05);
            if (this.Q > 0.0f) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.b(bj_0.NULL);
        this.g(null);
        this.d((UUID)null);
        this.field_70170_p.func_72900_e((Entity)this);
    }

    @SideOnly(value=Side.CLIENT)
    void s() {
        try {
            if (this.aR == -1) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.aR != 15) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.aR = -1;
        this.b(bj_0.PAIZURI_START);
        Minecraft.func_71410_x().field_71439_g.func_71053_j();
    }

    @SideOnly(value=Side.CLIENT)
    void v() {
        try {
            if (this.aA == -1) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (++this.aA != 15) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.aA = -1;
        this.b(bj_0.NELSON_INTRO);
        Minecraft minecraft = Minecraft.func_71410_x();
        minecraft.field_71439_g.func_71053_j();
        minecraft.field_71474_y.field_74320_O = 2;
    }

    @Override
    public void b(bj_0 bj_02) {
        block59: {
            bj_0 bj_03;
            block58: {
                block57: {
                    block56: {
                        block55: {
                            block53: {
                                block51: {
                                    block49: {
                                        bj_03 = this.D();
                                        try {
                                            block50: {
                                                try {
                                                    try {
                                                        if (bj_03 != bj_0.PAIZURI_CUM) break block49;
                                                        if (bj_02 == bj_0.PAIZURI_SLOW) break block50;
                                                    }
                                                    catch (ConcurrentModificationException concurrentModificationException) {
                                                        throw ct.a(concurrentModificationException);
                                                    }
                                                    if (bj_02 != bj_0.PAIZURI_FAST) break block49;
                                                }
                                                catch (ConcurrentModificationException concurrentModificationException) {
                                                    throw ct.a(concurrentModificationException);
                                                }
                                            }
                                            return;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw ct.a(concurrentModificationException);
                                        }
                                    }
                                    try {
                                        block52: {
                                            try {
                                                try {
                                                    if (bj_03 != bj_0.NELSON_CUM) break block51;
                                                    if (bj_02 == bj_0.NELSON_SLOW) break block52;
                                                }
                                                catch (ConcurrentModificationException concurrentModificationException) {
                                                    throw ct.a(concurrentModificationException);
                                                }
                                                if (bj_02 != bj_0.NELSON_FAST) break block51;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw ct.a(concurrentModificationException);
                                            }
                                        }
                                        return;
                                    }
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw ct.a(concurrentModificationException);
                                    }
                                }
                                try {
                                    block54: {
                                        try {
                                            try {
                                                if (bj_03 != bj_0.BREEDING_CUM_0) break block53;
                                                if (bj_02 == bj_0.BREEDING_SLOW_0) break block54;
                                            }
                                            catch (ConcurrentModificationException concurrentModificationException) {
                                                throw ct.a(concurrentModificationException);
                                            }
                                            if (bj_02 != bj_0.BREEDING_FAST_0) break block53;
                                        }
                                        catch (ConcurrentModificationException concurrentModificationException) {
                                            throw ct.a(concurrentModificationException);
                                        }
                                    }
                                    return;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                            }
                            try {
                                try {
                                    if (bj_02 != bj_0.START_THROWING || this.field_70170_p.field_72995_K) break block55;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw ct.a(concurrentModificationException);
                                }
                                this.g(this.a());
                                this.P();
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                        }
                        try {
                            try {
                                if (bj_02 != bj_0.PAIZURI_START || this.field_70170_p.field_72995_K) break block56;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw ct.a(concurrentModificationException);
                            }
                            this.J();
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ct.a(concurrentModificationException);
                        }
                    }
                    try {
                        try {
                            if (bj_02 != bj_0.NELSON_INTRO || this.field_70170_p.field_72995_K) break block57;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ct.a(concurrentModificationException);
                        }
                        this.F();
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ct.a(concurrentModificationException);
                    }
                }
                try {
                    try {
                        try {
                            if (this.D() != bj_0.PAIZURI_CUM || bj_02 != bj_0.NULL) break block58;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw ct.a(concurrentModificationException);
                        }
                        if (this.field_70170_p.field_72995_K) break block58;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw ct.a(concurrentModificationException);
                    }
                    this.M();
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
            }
            try {
                if (bj_02 == bj_0.BREEDING_CUM_0) {
                    this.D.func_187227_b(aH, (Object)true);
                    this.X = this.field_70170_p.func_82737_E();
                    this.aS = this.field_70170_p.func_82737_E();
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                if (bj_02 == bj_0.BREEDING_CUM_0) {
                    this.S = 0;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                if (bj_02 == bj_0.NELSON_CUM) {
                    this.D.func_187227_b(aH, (Object)true);
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                try {
                    if (bj_03 != bj_0.NELSON_CUM || bj_02 == bj_0.NELSON_CUM) break block59;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                this.D.func_187227_b(aH, (Object)false);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        super.b(bj_02);
    }

    void M() {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer != null) {
                R.a.a((EntityPlayerMP)entityPlayer);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            this.g(null);
            this.a(false);
            this.field_70145_X = false;
            this.func_189654_d(false);
            this.D.func_187227_b(aa, (Object)ItemStack.field_190927_a);
            if (!((Boolean)this.D.func_187225_a(as)).booleanValue()) {
                this.func_70634_a(this.d.field_72450_a, this.d.field_72448_b, this.d.field_72449_c);
                this.field_70170_p.func_72900_e((Entity)this);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
    }

    void F() {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.d((UUID)null);
        this.a(entityPlayer.func_174791_d());
        this.b(entityPlayer.field_70177_z);
        this.a(true);
        this.field_70145_X = true;
        this.func_189654_d(true);
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        this.g(entityPlayer.getPersistentID());
    }

    void J() {
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.d((UUID)null);
        this.a(entityPlayer.func_174791_d());
        this.b(entityPlayer.field_70177_z + 180.0f);
        this.a(true);
        this.field_70145_X = true;
        this.func_189654_d(true);
        entityPlayer.func_189654_d(true);
        entityPlayer.field_70145_X = true;
        this.g(entityPlayer.getPersistentID());
        entityPlayer.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u - 0.5, entityPlayer.field_70161_v);
        entityPlayer.field_70125_A = 70.0f;
        entityPlayer.field_70127_C = 70.0f;
    }

    void P() {
        ItemStack itemStack = (ItemStack)this.D.func_187225_a(aa);
        try {
            if (itemStack == ItemStack.field_190927_a) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        entityPlayer.field_71071_by.func_70441_a(itemStack.func_77946_l());
        this.D.func_187227_b(aa, (Object)ItemStack.field_190927_a);
    }

    void A() {
        try {
            if (this.D() != bj_0.PICK_UP) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        UUID uUID = this.a();
        try {
            if (uUID == null) {
                this.am = -1;
                this.b(bj_0.NULL);
                this.d((UUID)null);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                this.am = -1;
                this.b(bj_0.NULL);
                this.d((UUID)null);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            this.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v);
            if (this.func_174791_d().func_72438_d(entityPlayer.func_174791_d()) > 10.0) {
                this.am = -1;
                this.b(bj_0.NULL);
                this.d((UUID)null);
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        try {
            if (this.am-- != 0) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.b(bj_0.SHOULDER_IDLE);
        this.field_70145_X = true;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean G() {
        boolean bl2;
        block12: {
            try {
                if (this.D() != bj_0.NULL) {
                    return false;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                if (this.a() != null) {
                    return false;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
            try {
                try {
                    if (((Boolean)this.D.func_187225_a(as)).booleanValue() || Minecraft.func_71410_x().field_71439_g.func_70685_l((Entity)this)) break block12;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                return false;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        try {
            bl2 = this.a() == null;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return bl2;
    }

    void B() {
        try {
            if (this.D() != bj_0.SHOULDER_IDLE) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        UUID uUID = this.a();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        this.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v);
        this.field_70145_X = true;
        this.func_189654_d(true);
    }

    /*
     * Exception decompiling
     */
    @Override
    protected bj_0 c(bj_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    @Override
    protected bj_0 a(bj_0 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    public boolean S() {
        boolean bl2;
        Block block = this.field_70170_p.func_180495_p(this.func_180425_c().func_177982_a(0, 1, 0)).func_177230_c();
        try {
            bl2 = !block.func_176205_b((IBlockAccess)this.field_70170_p, this.func_180425_c().func_177982_a(0, 1, 0));
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        return bl2;
    }

    public void func_180430_e(float f2, float f3) {
        block4: {
            bj_0 bj_02 = this.D();
            try {
                try {
                    if (bj_02 != bj_0.THROWN && bj_02 != bj_0.START_THROWING) break block4;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw ct.a(concurrentModificationException);
                }
                return;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw ct.a(concurrentModificationException);
            }
        }
        super.func_180430_e(f2, f3);
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 19[SWITCH]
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
    @SideOnly(value=Side.CLIENT)
    public void registerControllers(AnimationData animationData) {
        try {
            super.registerControllers(animationData);
            if (this.g == null) {
                this.E();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw ct.a(concurrentModificationException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 34[SWITCH]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        };
        this.g.registerSoundListener(iSoundListener);
        this.b.transitionLengthTicks = 10.0;
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    public static class a {
        static Minecraft a = null;

        @SubscribeEvent
        public void a(LivingAttackEvent livingAttackEvent) {
            try {
                if (livingAttackEvent.getSource() == DamageSource.field_76380_i) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            EntityLivingBase entityLivingBase = livingAttackEvent.getEntityLiving();
            try {
                if (!(entityLivingBase instanceof ct)) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            ct ct2 = (ct)entityLivingBase;
            try {
                if (ct2.a() != null) {
                    livingAttackEvent.setCanceled(true);
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
        }

        @SubscribeEvent
        @SideOnly(value=Side.CLIENT)
        public void a(InputEvent.KeyInputEvent keyInputEvent) {
            try {
                if (a == null) {
                    a = Minecraft.func_71410_x();
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            try {
                if (com.schnurritv.sexmod.ct$a.a.field_71462_r instanceof a6) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            try {
                if (!ClientProxy.keyBindings[0].func_151468_f()) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            bi bi2 = null;
            UUID uUID = Minecraft.func_71410_x().field_71439_g.getPersistentID();
            try {
                for (bi bi3 : bi.J()) {
                    if (!bi3.field_70170_p.field_72995_K) continue;
                    try {
                        if (!(bi3 instanceof ct)) {
                            continue;
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
                    }
                    ct ct2 = (ct)bi3;
                    if (!uUID.equals(ct2.a())) continue;
                    bi2 = ct2;
                    break;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                // empty catch block
            }
            try {
                if (bi2 == null) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            try {
                if (bi2.D() != bj_0.SHOULDER_IDLE) {
                    return;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw com.schnurritv.sexmod.ct$a.a(concurrentModificationException);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new a6((ct)bi2));
        }

        private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
            return concurrentModificationException;
        }
    }
}

