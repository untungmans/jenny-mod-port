/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  javax.annotation.Nullable
 *  javax.vecmath.Vector4d
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.item.EntityFallingBlock
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.tileentity.TileEntityChest
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemStackHandler
 */
package com.schnurritv.sexmod;

import com.google.common.base.Optional;
import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.Main;
import com.schnurritv.sexmod.aK;
import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.a_;
import com.schnurritv.sexmod.a_0;
import com.schnurritv.sexmod.ac;
import com.schnurritv.sexmod.af_0;
import com.schnurritv.sexmod.al_0;
import com.schnurritv.sexmod.am_0;
import com.schnurritv.sexmod.aq_0;
import com.schnurritv.sexmod.as_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.az_0;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.b5;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bf;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bk_0;
import com.schnurritv.sexmod.c0;
import com.schnurritv.sexmod.cC;
import com.schnurritv.sexmod.cd_0;
import com.schnurritv.sexmod.f;
import com.schnurritv.sexmod.g_0;
import com.schnurritv.sexmod.h_0;
import com.schnurritv.sexmod.m_0;
import com.schnurritv.sexmod.s_0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.vecmath.Vector4d;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockLog;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Renamed from com.schnurritv.sexmod.cA
 */
public class ca_0
extends cC
implements aK,
IInventory,
aq_0 {
    public static final EyeAndKoboldColor ag = EyeAndKoboldColor.PURPLE;
    public static final float aW = 0.25f;
    static final int an = 20;
    static final int aF = 2;
    static final int aI = 30;
    static final int aK = 84;
    static final int ax = 32;
    static final int ab = 5;
    static final float S = 1.5f;
    static final float am = 20.0f;
    static final double Q = 10.0;
    static final double P = 2.0;
    static final double ac = 3.0;
    static final int aS = 300;
    static final int at = 5;
    static final int aO = 100;
    static final int aZ = 100;
    static final int a0 = 2;
    static final float aX = 2.0f;
    static final int aD = 300;
    static final float aB = 0.2f;
    static final int aY = 5;
    static final double as = 0.7;
    static final int aJ = 142;
    public static final DataParameter<Float> ar = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187193_c).func_187156_b().func_187161_a(122);
    public static final DataParameter<String> N = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(123);
    public static final DataParameter<Boolean> az = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(124);
    public static final DataParameter<Boolean> ak = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(125);
    public static final DataParameter<String> a1 = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187194_d).func_187156_b().func_187161_a(126);
    public static final DataParameter<Boolean> ai = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(127);
    public static final DataParameter<Boolean> aN = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(128);
    public static final DataParameter<Optional<UUID>> ae = EntityDataManager.func_187226_a(ca_0.class, (DataSerializer)DataSerializers.field_187203_m).func_187156_b().func_187161_a(129);
    public static double aC = 69.0;
    public static List<Vector4d> aM = new ArrayList<Vector4d>();
    ItemStackHandler aG = new ItemStackHandler(27);
    public String U = null;
    boolean al = false;
    int aH = 0;
    int aV = 0;
    boolean ay = false;
    int aP = 0;
    int aA = 0;
    float ad = Float.MAX_VALUE;
    static long aw = Long.MIN_VALUE;
    String[] au = new String[]{"What the fuck did you just fucking say about me, you little bitch? I'll have you know I graduated top of my class in the Navy Seals, and I've been involved in numerous secret raids on Al-Quaeda, and I have over 300 confirmed kills. I am trained in gorilla warfare and I'm the top sniper in the entire US armed forces. You are nothing to me but just another target. I will wipe you the fuck out with precision the likes of which has never been seen before on this Earth, mark my fucking words. You think you can get away with saying that shit to me over the Internet? Think again, fucker. As we speak I am contacting my secret network of spies across the USA and your IP is being traced right now so you better prepare for the storm, maggot. The storm that wipes out the pathetic little thing you call your life. You're fucking dead, kid. I can be anywhere, anytime, and I can kill you in over seven hundred ways, and that's just with my bare hands. Not only am I extensively trained in unarmed combat, but I have access to the entire arsenal of the United States Marine Corps and I will use it to its full extent to wipe your miserable ass off the face of the continent, you little shit. If only you could have known what unholy retribution your little \"clever\" comment was about to bring down upon you, maybe you would have held your fucking tongue. But you couldn't, you didn't, and now you're paying the price, you goddamn idiot. I will shit fury all over you and you will drown in it. You're fucking dead, kiddo.", "suck my iron cock you worthless piece of shit!", "you'll die a fucking virgin!", "not even Johnny sins would wanna stick his cock up ur ass", "fuck you with ur borderline illegal fetishes!", "ur cum tastes terrible!", "I've always faked my orgasms when having sex with you!", "Not even Jenny would fuck you for 6 diamonds!", "U look like u'd use a shovel to mine diamonds, fucking idiot!", "Why tf does ur cock smell like my asshole???", "do all of us a favor and hit [ALT]+[F4]!", "I'm about to say the N word!", "you are under attack retard", "Eat my ass!", "my tongue is longer than ur fucking dick bitch!", "Ligma titties!", "touch some grass bitch!"};
    IBlockState aU = null;
    IBlockState V = null;
    BlockPos W = null;
    boolean ah = true;
    Vec3d aq = Vec3d.field_186680_a;
    BlockPos aL = null;
    BlockPos X = null;
    int av = 0;
    int aT = 0;
    int aQ = 0;
    int aE = 0;
    boolean ao = false;
    BlockPos Z = null;
    int af = 0;
    int O = 24;
    int T = 0;
    ItemStack aR = null;
    public boolean aa = false;
    int M = -1;
    boolean Y = true;
    boolean R = false;
    public boolean aj = false;
    int ap = 0;

    public ca_0(World world) {
        super(world);
        this.func_70105_a(0.5f, 0.99f);
    }

    ca_0(World world, UUID uUID, float f2) {
        this(world);
        this.D.func_187227_b(ae, (Object)Optional.of((Object)uUID));
        this.D.func_187227_b(ar, (Object)Float.valueOf(f2));
    }

    public static ca_0 a(World world, UUID uUID) {
        float f2 = ca_0.p();
        return ca_0.a(world, uUID, f2);
    }

    public static ca_0 a(World world, UUID uUID, float f2) {
        aC = 10.0 - (double)f2 * 25.0;
        return new ca_0(world, uUID, f2);
    }

    @Override
    protected String a(StringBuilder stringBuilder) {
        ca_0.a(stringBuilder, 8);
        ca_0.a(stringBuilder, 3);
        ca_0.b(stringBuilder);
        ca_0.b(stringBuilder);
        ca_0.b(stringBuilder, 2);
        ca_0.b(stringBuilder, 2);
        ca_0.b(stringBuilder, 1);
        ca_0.b(stringBuilder, 1);
        return stringBuilder.toString();
    }

    @Override
    public ArrayList<Integer> S() {
        return new ArrayList<Integer>(){
            {
                this.add(101);
                this.add(EyeAndKoboldColor.values().length);
                this.add(EyeAndKoboldColor.values().length);
                this.add(8);
                this.add(3);
                this.add(101);
                this.add(101);
                this.add(3);
                this.add(3);
                this.add(4);
                this.add(2);
            }
        };
    }

    @Override
    public ArrayList<Integer> T() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        arrayList.add(Math.round(((Float)this.D.func_187225_a(ar)).floatValue() * 100.0f / 0.25f));
        arrayList.add(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((String)this.D.func_187225_a(G))));
        arrayList.add(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((Vec3i)this.D.func_187225_a(H))));
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void c(List<Integer> var1_1) {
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
    void k() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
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
    public String P() {
        return (String)this.D.func_187225_a(N);
    }

    @Override
    public float s() {
        return 0.2f - (0.25f - ((Float)this.D.func_187225_a(ar)).floatValue());
    }

    public float func_70047_e() {
        return 0.94f;
    }

    public static float p() {
        return (float)(Math.random() * 0.25);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.values()[this.func_70681_au().nextInt(EyeAndKoboldColor.values().length)];
        this.D.func_187214_a(H, (Object)new BlockPos(eyeAndKoboldColor.getMainColor()));
        this.D.func_187214_a(G, (Object)ag.name());
        this.D.func_187214_a(ae, (Object)Optional.absent());
        this.D.func_187214_a(ar, (Object)Float.valueOf(0.0f));
        this.D.func_187214_a(N, (Object)cd_0.values()[this.func_70681_au().nextInt(cd_0.values().length)].toString());
        this.D.func_187214_a(az, (Object)false);
        this.D.func_187214_a(ak, (Object)false);
        this.D.func_187214_a(a1, (Object)"null");
        this.D.func_187214_a(ai, (Object)false);
        this.D.func_187214_a(aN, (Object)false);
    }

    @Override
    protected void func_184651_r() {
        this.u = new a_((EntityLiving)this, EntityPlayer.class, 3.0f, 1.0f);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt((EntityCreature)this, 0.4, false, new HashSet(s)));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new as_0((EntityLiving)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.u);
    }

    protected float func_175134_bD() {
        return 0.45f;
    }

    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(aC);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.5);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(30.0);
    }

    @Override
    public boolean func_70104_M() {
        return true;
    }

    protected boolean func_184645_a(EntityPlayer entityPlayer, EnumHand enumHand) {
        block45: {
            block43: {
                block44: {
                    block42: {
                        ItemStack itemStack;
                        block40: {
                            block41: {
                                block39: {
                                    try {
                                        if (this.r() != null) {
                                            return false;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    ItemStack itemStack2 = entityPlayer.func_184586_b(EnumHand.MAIN_HAND);
                                    if (!itemStack2.func_77973_b().equals(Items.field_151057_cb)) {
                                        itemStack2 = entityPlayer.func_184586_b(EnumHand.OFF_HAND);
                                    }
                                    try {
                                        try {
                                            if (!itemStack2.func_77973_b().equals(Items.field_151057_cb) || !entityPlayer.getPersistentID().toString().equals(this.D.func_187225_a(h))) break block39;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ca_0.b(runtimeException);
                                        }
                                        this.D.func_187227_b(N, (Object)itemStack2.func_82833_r());
                                        itemStack2.func_190918_g(1);
                                        return true;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                }
                                try {
                                    if (((Boolean)this.D.func_187225_a(az)).booleanValue()) {
                                        return false;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                try {
                                    if (this.D() == bj_0.SLEEP) {
                                        return false;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                itemStack = entityPlayer.func_184586_b(EnumHand.MAIN_HAND);
                                if (itemStack.func_77973_b() != m_0.b) {
                                    itemStack = entityPlayer.func_184586_b(EnumHand.OFF_HAND);
                                }
                                try {
                                    try {
                                        try {
                                            if (this.O() || itemStack.func_77973_b() != m_0.b) break block40;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ca_0.b(runtimeException);
                                        }
                                        if (this.field_70170_p.field_72995_K) break block41;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    return true;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            Optional optional = (Optional)this.D.func_187225_a(ae);
                            try {
                                if (!optional.isPresent()) {
                                    return true;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            try {
                                if (!aM.isEmpty()) {
                                    return true;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            this.n((UUID)optional.get());
                            return true;
                        }
                        try {
                            try {
                                try {
                                    if (!this.O() || itemStack.func_77973_b() != m_0.b) break block42;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                if (!((String)this.D.func_187225_a(h)).equals(entityPlayer.getPersistentID().toString())) break block42;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            entityPlayer.openGui((Object)Main.instance, 1, this.field_70170_p, this.func_180425_c().func_177958_n(), this.func_180425_c().func_177956_o(), this.func_180425_c().func_177952_p());
                            return true;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    try {
                        try {
                            try {
                                if (!this.field_70170_p.field_72995_K) break block43;
                                if (!this.O()) break block44;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (!((String)this.D.func_187225_a(h)).equals(entityPlayer.getPersistentID().toString())) break block44;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        this.a(az_0.GIRLS_KOBOLD_MASTER);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                this.b(entityPlayer);
                break block45;
            }
            this.g(entityPlayer.getPersistentID());
            this.func_70661_as().func_75499_g();
            this.b((float)(Math.atan2(this.field_70161_v - entityPlayer.field_70161_v, this.field_70165_t - entityPlayer.field_70165_t) * 57.29577951308232 + 90.0));
            this.a(new Vec3d(this.field_70165_t, Math.floor(this.field_70163_u), this.field_70161_v));
            this.D.func_187227_b(z, (Object)true);
            this.b(bj_0.NULL);
        }
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    void n(UUID uUID) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new h_0(uUID));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean b(EntityPlayer entityPlayer) {
        block7: {
            try {
                try {
                    if (!this.O() || !entityPlayer.getPersistentID().toString().equals(this.D.func_187225_a(h))) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(this, entityPlayer, new String[]{"anal", "oral", "mating"}, null, false));
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        try {
            if (this.func_70660_b(c0.b) != null) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(this, entityPlayer, new String[]{"anal", "oral"}, null, false));
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new a_0(this, entityPlayer, new String[]{"anal", "oral"}, new ItemStack[]{new ItemStack(Items.field_151043_k, 3), new ItemStack(Items.field_151035_b)}, false));
        return true;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void y() {
        try {
            if (this.al) {
                this.al = false;
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.g(null);
        this.a("shouldbeattargetpos", "false");
    }

    @Override
    public void x() {
        this.aj = false;
        super.x();
    }

    protected void a(boolean bl2, UUID uUID) {
        super.a(bl2, true, uUID);
        bE.a(false);
    }

    @Override
    public void a(String string, UUID uUID) {
        try {
            this.al = true;
            if ("oral".equals(string)) {
                this.a("animationFollowUp", bj_0.STARTBLOWJOB.toString());
                this.a(true, uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if ("anal".equals(string)) {
                this.a("animationFollowUp", bj_0.KOBOLD_ANAL_START.toString());
                this.a(true, uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if ("mating".equals(string)) {
                this.a("animationFollowUp", bj_0.MATING_PRESS_START.toString());
                this.a(true, uUID);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    @Override
    public void b() {
        this.ay = true;
        this.D.func_187227_b(z, (Object)false);
    }

    @Override
    protected void d() {
        bf.a();
    }

    boolean B() {
        try {
            if (!this.ay) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        ++this.aP;
        this.field_70145_X = false;
        this.func_189654_d(false);
        if (this.aP > 40) {
            this.ay = false;
            this.aP = 0;
            EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.r());
            this.b(entityPlayer.field_70177_z + 180.0f);
            this.D.func_187227_b(z, (Object)true);
            entityPlayer.field_70145_X = true;
            entityPlayer.func_189654_d(true);
            this.field_70145_X = true;
            this.func_189654_d(true);
            this.func_70661_as().func_75499_g();
            this.t();
            return true;
        }
        this.field_70177_z = this.d().floatValue();
        this.func_189654_d(false);
        Vec3d vec3d = b1.a(this.func_174791_d(), this.o(), 40 - this.aP);
        this.func_70107_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        this.b(bj_0.NULL);
        Optional optional = (Optional)this.D.func_187225_a(ae);
        try {
            if (!optional.isPresent()) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Collection<b5> collection = bk_0.a((UUID)optional.get());
        try {
            if (collection == null) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        for (b5 b52 : collection) {
            b52.a(this);
        }
        return true;
    }

    void b(UUID uUID) {
        try {
            if (this.M == -1) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (++this.M < 132) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            this.M = -1;
            if (this.D() != bj_0.MATING_PRESS_CUM) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        UUID uUID2 = this.r();
        try {
            if (uUID2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID2);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        EyeAndKoboldColor eyeAndKoboldColor = bk_0.i(uUID);
        ItemStack itemStack = new ItemStack((Item)g_0.b, 1, eyeAndKoboldColor.getWoolMeta());
        NBTTagCompound nBTTagCompound = itemStack.func_77978_p();
        if (nBTTagCompound == null) {
            nBTTagCompound = new NBTTagCompound();
        }
        nBTTagCompound.func_74778_a("tribeID", uUID.toString());
        nBTTagCompound.func_74778_a("tribeColor", eyeAndKoboldColor.toString());
        itemStack.func_77982_d(nBTTagCompound);
        entityPlayer.field_71071_by.func_70441_a(itemStack);
    }

    @Override
    public void func_70619_bc() {
        Optional optional;
        block39: {
            Object object;
            block40: {
                block38: {
                    block37: {
                        super.func_70619_bc();
                        this.ao = false;
                        optional = (Optional)this.D.func_187225_a(ae);
                        if (optional.isPresent()) {
                            this.b((UUID)optional.get());
                            bk_0.d((UUID)optional.get());
                            object = this.j();
                            try {
                                if (object != null) {
                                    bk_0.a((UUID)optional.get(), object.getPersistentID());
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                        }
                        try {
                            if (this.B()) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        try {
                            if (this.r() != null) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        try {
                            try {
                                try {
                                    if (((Boolean)this.D.func_187225_a(az)).booleanValue()) break block37;
                                    if (this.func_110143_aJ() == this.func_110138_aP()) break block38;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                if (++this.aA < 100) break block38;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            this.func_70606_j(this.func_110143_aJ() + 2.0f);
                            this.aA = 0;
                            at_0.a.sendToAllTracking((IMessage)new af_0(this.A(), EnumParticleTypes.HEART.func_179346_b()), (Entity)this);
                            break block38;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    this.aA = 0;
                }
                try {
                    if (!((Boolean)this.D.func_187225_a(z)).booleanValue()) {
                        this.func_189654_d(false);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    if (!optional.isPresent()) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    try {
                        --this.aH;
                        if (this.D() != bj_0.ATTACK) break block39;
                        this.func_70661_as().func_75499_g();
                        this.field_70177_z = this.d().floatValue();
                        this.field_70759_as = this.d().floatValue();
                        ++this.aV;
                        if (22 != this.aV) break block40;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    this.o();
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            if (32 == this.aV) {
                object = bk_0.b((UUID)optional.get());
                HashSet<EntityLivingBase> hashSet = new HashSet<EntityLivingBase>();
                Iterator iterator = ((HashSet)object).iterator();
                while (iterator.hasNext()) {
                    EntityLivingBase entityLivingBase = (EntityLivingBase)iterator.next();
                    try {
                        if (entityLivingBase.func_70032_d((Entity)this) > 2.0f) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        entityLivingBase.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 5.0f);
                        if (!entityLivingBase.field_70128_L) continue;
                        hashSet.add(entityLivingBase);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                for (EntityLivingBase entityLivingBase : hashSet) {
                    bk_0.a((UUID)optional.get(), entityLivingBase);
                }
            }
            try {
                if (84 <= this.aV) {
                    this.b(bj_0.NULL);
                    this.D.func_187227_b(z, (Object)false);
                    this.aV = 0;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            return;
        }
        this.D.func_187227_b(az, (Object)this.a((UUID)optional.get(), false));
        this.D.func_187227_b(ak, (Object)bk_0.e((UUID)optional.get(), this));
        this.D.func_187227_b(ai, (Object)bk_0.c((UUID)optional.get()));
        this.h();
        this.r();
        this.u.a = this.s();
    }

    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        this.i();
        this.u();
        this.f();
        this.q();
        this.k();
    }

    void q() {
        float f2;
        block28: {
            try {
                if (!this.field_70170_p.field_72995_K) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (this.field_70170_p.func_82737_E() - 300L < aw) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (!this.O()) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (this.D() != bj_0.NULL) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (!"".equals(this.D.func_187225_a(n))) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (((Boolean)this.D.func_187225_a(ai)).booleanValue()) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            String string = (String)this.D.func_187225_a(h);
            EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0);
            try {
                if (entityPlayer == null) {
                    this.ad = Float.MAX_VALUE;
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (!entityPlayer.getPersistentID().toString().equals(string)) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            f2 = this.func_70032_d((Entity)entityPlayer);
            try {
                try {
                    if (!(f2 < 2.0f) || !(this.ad > 2.0f)) break block28;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.b(az_0.a(az_0.GIRLS_KOBOLD_HEYMASTER));
                this.c("Hey master!");
                aw = this.field_70170_p.func_82737_E();
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        this.ad = f2;
    }

    void f() {
        try {
            if (!this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.D() == bj_0.SLEEP) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (!((Boolean)this.D.func_187225_a(ai)).booleanValue()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (!this.O()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)this.D.func_187225_a(h)));
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.a(entityPlayer);
    }

    void i() {
        try {
            if (((Boolean)this.D.func_187225_a(az)).booleanValue()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.O()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Optional optional = (Optional)this.D.func_187225_a(ae);
        try {
            if (!optional.isPresent()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
            block24: {
                PathNavigate pathNavigate;
                double d2;
                block23: {
                    block22: {
                        double d3 = d2 = entityPlayer.func_174791_d().func_72438_d(this.func_174791_d());
                        if (!this.field_70170_p.field_72995_K) {
                            for (ca_0 ca_02 : bk_0.p((UUID)optional.get())) {
                                double d4 = entityPlayer.func_174791_d().func_72438_d(ca_02.func_174791_d());
                                if (!(d4 < d3)) continue;
                                d3 = d4;
                            }
                        }
                        try {
                            if (d3 > 10.0) {
                                continue;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        try {
                            try {
                                if (entityPlayer.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() == m_0.b || entityPlayer.func_184586_b(EnumHand.OFF_HAND).func_77973_b() == m_0.b) break block22;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    pathNavigate = this.func_70661_as();
                    try {
                        pathNavigate.func_75499_g();
                        if (!this.field_70170_p.field_72995_K) break block23;
                        this.a(entityPlayer);
                        break block24;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                if (d2 > 2.0) {
                    ca_0 ca_02;
                    ca_02 = this.c(entityPlayer.func_180425_c());
                    pathNavigate.func_75492_a((double)ca_02.func_177958_n(), (double)ca_02.func_177956_o(), (double)ca_02.func_177952_p(), (double)0.35f);
                }
            }
            return;
        }
    }

    @Override
    protected void t() {
        String string;
        block27: {
            block29: {
                boolean bl2;
                block24: {
                    block26: {
                        boolean bl3;
                        block23: {
                            block22: {
                                boolean bl4;
                                string = (String)this.D.func_187225_a(bi.n);
                                try {
                                    bl4 = this.func_70660_b(c0.b) != null;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                boolean bl5 = bl4;
                                boolean bl6 = false;
                                if (this.O()) {
                                    bl6 = ((String)this.D.func_187225_a(h)).equals(this.r().toString());
                                }
                                try {
                                    try {
                                        if (bl5 || bl6) break block22;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    bl3 = true;
                                    break block23;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            bl3 = false;
                        }
                        bl2 = bl3;
                        try {
                            block25: {
                                try {
                                    try {
                                        if (!string.equals(bj_0.STARTBLOWJOB.toString())) break block24;
                                        if (!bl2) break block25;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    if (this.D() != bj_0.PAYMENT) break block26;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            this.b(bj_0.STARTBLOWJOB);
                            break block24;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    this.b(bj_0.PAYMENT);
                }
                try {
                    block28: {
                        try {
                            try {
                                if (!string.equals(bj_0.KOBOLD_ANAL_START.toString())) break block27;
                                if (!bl2) break block28;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (this.D() != bj_0.PAYMENT) break block29;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    this.b(bj_0.KOBOLD_ANAL_START);
                    break block27;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            this.b(bj_0.PAYMENT);
        }
        try {
            if (string.equals(bj_0.MATING_PRESS_START.toString())) {
                this.b(bj_0.MATING_PRESS_START);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    void u() {
        try {
            if (!this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        UUID uUID = this.r();
        try {
            if (uUID == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (!((Boolean)this.D.func_187225_a(z)).booleanValue()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.D() != bj_0.NULL) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.a(entityPlayer);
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
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        vec3d2(d3, d2 + (double)f2, entityPlayer.field_70161_v);
        Vec3d vec3d4 = vec3d;
        Vec3d vec3d5 = new Vec3d(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
        double d4 = vec3d5.func_72438_d(vec3d4);
        double d5 = vec3d4.field_72448_b - vec3d5.field_72448_b;
        this.field_70125_A = (float)(-(Math.sin(d5 / d4) * 57.29577951308232));
    }

    void o() {
    }

    boolean s() {
        try {
            if (this.D() != bj_0.NULL) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (Math.abs(this.field_70159_w) + Math.abs(this.field_70179_y) > 0.01) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.a()) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    void h() {
        UUID uUID;
        block23: {
            block21: {
                block22: {
                    Optional optional = (Optional)this.D.func_187225_a(ae);
                    try {
                        if (!optional.isPresent()) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    uUID = (UUID)optional.get();
                    try {
                        try {
                            try {
                                if (((Boolean)this.D.func_187225_a(az)).booleanValue() || !bk_0.c(uUID)) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (this.O()) break block22;
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                EntityPlayer entityPlayer = this.j();
                try {
                    if (entityPlayer == null) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                for (b5 b52 : bk_0.a(uUID)) {
                    try {
                        if (!b52.b(this)) continue;
                        b52.a(this);
                        this.b(bj_0.NULL);
                        this.D.func_187227_b(z, (Object)false);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                this.field_70145_X = false;
                this.func_189654_d(false);
                PathNavigate pathNavigate = this.func_70661_as();
                double d2 = this.func_174791_d().func_72438_d(entityPlayer.func_174791_d());
                try {
                    try {
                        if (!(d2 > 2.0)) return;
                        pathNavigate.func_75497_a((Entity)entityPlayer, this.a(entityPlayer, d2));
                        this.e();
                        if (!(d2 > 15.0)) return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    this.b(entityPlayer);
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                if (!bk_0.e(uUID, this)) break block23;
                this.k(uUID);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        this.d(uUID);
    }

    protected double a(EntityPlayer entityPlayer, double d2) {
        double d3 = entityPlayer.func_70051_ag() ? 0.7 : 0.35;
        double d4 = Math.floor(d2 / 5.0) * 0.3;
        d3 += d4;
        if (this.func_70090_H()) {
            d3 *= 60.0;
        }
        return d3;
    }

    void m(UUID uUID) {
        BlockPos blockPos = bk_0.k(uUID);
        try {
            if (blockPos == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.V != null) {
                this.field_70170_p.func_175656_a(blockPos, this.V);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.aU != null) {
                this.field_70170_p.func_175656_a(blockPos.func_177982_a(0, -1, 0), this.aU);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    /*
     * Exception decompiling
     */
    void k(UUID var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 6[SWITCH]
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

    void l(UUID uUID) {
        Collection<b5> collection = bk_0.a(uUID);
        for (b5 b52 : collection) {
            b52.e();
        }
    }

    void q(UUID uUID) {
        try {
            if (!this.O()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        List<ca_0> list = bk_0.p(uUID);
        for (ca_0 ca_02 : list) {
            try {
                bk_0.a(ca_02);
                if (ca_02.r() != null) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            ca_02.field_70145_X = false;
            ca_02.func_189654_d(false);
            ca_02.func_184212_Q().func_187227_b(z, (Object)false);
            ca_02.b(bj_0.NULL);
        }
    }

    void p(UUID uUID) {
        block5: {
            block4: {
                Collection<b5> collection = bk_0.a(uUID);
                if (collection != null) {
                    for (b5 b52 : collection) {
                        b52.a(this);
                    }
                }
                try {
                    if (!this.O()) break block4;
                    this.i(uUID);
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            this.o(uUID);
        }
    }

    void i(UUID uUID) {
        BlockPos blockPos;
        block27: {
            block29: {
                block28: {
                    BlockPos[] blockPosArray = bk_0.b(this);
                    if (blockPosArray != null) {
                        float f2;
                        ca_0 ca_02;
                        boolean bl2;
                        Vec3d vec3d = new Vec3d((double)((float)blockPosArray[0].func_177958_n() + 0.5f), (double)blockPosArray[0].func_177956_o() + 0.5625, (double)((float)blockPosArray[0].func_177952_p() + 0.5f));
                        Vec3d vec3d2 = new Vec3d((double)((float)blockPosArray[1].func_177958_n() + 0.5f), (double)blockPosArray[1].func_177956_o() + 0.5625, (double)((float)blockPosArray[1].func_177952_p() + 0.5f));
                        try {
                            bl2 = vec3d.func_178788_d((Vec3d)vec3d2).field_72450_a == 0.0;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        boolean bl3 = bl2;
                        Vec3d vec3d3 = b1.a(vec3d, vec3d2, 0.5);
                        try {
                            this.D.func_187227_b(z, (Object)true);
                            this.a(vec3d3);
                            ca_02 = this;
                            f2 = bl3 ? 0.0f : 90.0f;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        ca_02.b(f2);
                        this.field_70145_X = true;
                        this.func_189654_d(true);
                        return;
                    }
                    HashSet<BlockPos> hashSet = bk_0.q(uUID);
                    blockPos = null;
                    try {
                        if (hashSet == null) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    for (BlockPos blockPos2 : hashSet) {
                        IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos2);
                        boolean bl4 = false;
                        for (Map.Entry entry : iBlockState.func_177228_b().entrySet()) {
                            if (!(entry.getKey() instanceof PropertyBool)) continue;
                            bl4 = (Boolean)entry.getValue();
                            break;
                        }
                        try {
                            if (bl4) {
                                continue;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        try {
                            if (bk_0.a(blockPos2)) {
                                continue;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        if (blockPos == null) {
                            blockPos = blockPos2;
                            continue;
                        }
                        if (!(this.func_174818_b(blockPos) > this.func_174818_b(blockPos2))) continue;
                        blockPos = blockPos2;
                    }
                    try {
                        if (blockPos == null) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        try {
                            if (!(blockPos.func_185332_f((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) > 2.0)) break block27;
                            if (Math.abs(blockPos.func_177973_b((Vec3i)this.func_180425_c()).func_177956_o()) <= 4) break block28;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        this.a(blockPos.func_177982_a(0, 1, 0));
                        break block29;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                BlockPos blockPos3 = this.c(blockPos);
                try {
                    this.func_70661_as().func_75492_a((double)blockPos3.func_177958_n(), (double)blockPos3.func_177956_o(), (double)blockPos3.func_177952_p(), (double)0.35f);
                    if (this.func_70661_as().func_75505_d() == null) {
                        this.a(blockPos.func_177982_a(0, 1, 0));
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            return;
        }
        bk_0.a(this, blockPos);
        this.b(bj_0.SLEEP);
    }

    void o(UUID uUID) {
        block12: {
            int n;
            int n2;
            int n3;
            int n4;
            BlockPos blockPos;
            block14: {
                block13: {
                    BlockPos blockPos2;
                    block11: {
                        blockPos2 = bk_0.k(uUID);
                        try {
                            if (blockPos2 != null || !bk_0.e(uUID, this)) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        BlockPos blockPos3 = this.func_180425_c().func_177982_a(1, 0, 0);
                        this.aU = this.field_70170_p.func_180495_p(blockPos3.func_177982_a(0, -1, 0));
                        this.V = this.field_70170_p.func_180495_p(blockPos3);
                        this.field_70170_p.func_175656_a(blockPos3.func_177982_a(0, -1, 0), Blocks.field_150424_aL.func_176223_P());
                        this.field_70170_p.func_175656_a(blockPos3, s_0.a.func_176223_P());
                        bk_0.c(uUID, blockPos3);
                    }
                    try {
                        if (blockPos2 == null) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        try {
                            if (this.W != null) break block12;
                            ca_0 ca_02 = this;
                            blockPos = blockPos2;
                            if (!this.func_70681_au().nextBoolean()) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        n4 = 1;
                        break block14;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                n4 = -1;
            }
            try {
                n3 = n4 * (this.func_70681_au().nextInt(2) + 1);
                n2 = 0;
                n = this.func_70681_au().nextBoolean() ? 1 : -1;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            ca_02.W = blockPos.func_177982_a(n3, n2, n * (this.func_70681_au().nextInt(2) + 1));
        }
        this.func_70661_as().func_75492_a((double)this.W.func_177958_n(), (double)this.W.func_177956_o(), (double)this.W.func_177952_p(), (double)0.35f);
        this.e();
    }

    void u(UUID uUID) {
        block9: {
            Collection<b5> collection;
            block8: {
                try {
                    if (this.O()) {
                        bk_0.c(uUID, null);
                        this.t(uUID);
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                collection = bk_0.a(uUID);
                try {
                    if (collection == null) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    if (!this.ah) break block8;
                    this.aL = null;
                    this.b(uUID, collection);
                    break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            this.c(uUID, collection);
        }
    }

    void b(UUID uUID, Collection<b5> collection) {
        try {
            if (collection.isEmpty()) {
                this.ah = false;
                this.a(uUID);
                this.a("Lets go somewhere else");
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    void c(UUID uUID, Collection<b5> collection) {
        BlockPos blockPos;
        block19: {
            block17: {
                block18: {
                    blockPos = bk_0.k(uUID);
                    try {
                        if (blockPos == null) {
                            this.a(uUID);
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        try {
                            if (this.field_70173_aa % 40 != 0) break block17;
                            if (!this.aq.equals((Object)this.func_174791_d())) break block18;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        this.a(uUID);
                        this.aL = null;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                this.aq = this.func_174791_d();
            }
            try {
                try {
                    if (this.aL != null && !(this.aL.func_185332_f((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 4.0)) break block19;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.aL = this.r(uUID);
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        try {
            this.func_70661_as().func_75492_a((double)this.aL.func_177958_n(), (double)this.aL.func_177956_o(), (double)this.aL.func_177952_p(), (double)0.35f);
            this.e();
            if (Math.sqrt(this.func_180425_c().func_177951_i((Vec3i)blockPos)) > 5.0) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.ah = true;
        this.a("Time to work bitches!");
        int n = bk_0.f(uUID);
        try {
            for (int j = 1; j < n; ++j) {
                this.a(uUID, collection);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        bk_0.c(uUID, null);
    }

    protected void b(EntityPlayer entityPlayer) {
        BlockPos blockPos;
        int n = 0;
        do {
            blockPos = entityPlayer.func_180425_c().func_177982_a(com.schnurritv.sexmod.f.a.nextInt(10), 0, com.schnurritv.sexmod.f.a.nextInt(10));
        } while (++n < 20 && !this.func_184595_k(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()));
        try {
            if (n == 20) {
                this.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
    }

    BlockPos r(UUID uUID) {
        BlockPos blockPos = bk_0.k(uUID);
        try {
            if (blockPos == null) {
                return BlockPos.field_177992_a;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return this.c(blockPos);
    }

    BlockPos c(BlockPos blockPos) {
        double d2;
        double d3;
        int n;
        double d4;
        double d5;
        int n2;
        BlockPos blockPos2 = this.func_180425_c();
        BlockPos blockPos3 = blockPos.func_177973_b((Vec3i)blockPos2);
        try {
            if (Math.abs(blockPos3.func_177958_n()) + Math.abs(blockPos3.func_177952_p()) < 20) {
                return blockPos;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        double d6 = Math.min(Math.abs(blockPos3.func_177958_n()), Math.abs(blockPos3.func_177952_p()));
        double d7 = Math.max(Math.abs(blockPos3.func_177958_n()), Math.abs(blockPos3.func_177952_p()));
        double d8 = d6 / (d7 + d6);
        try {
            n2 = blockPos3.func_177958_n() > 0 ? 1 : -1;
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            d5 = n2 * 20;
            d4 = d6 == (double)Math.abs(blockPos3.func_177958_n()) ? d8 : 1.0 - d8;
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        int n3 = (int)(d5 * d4);
        try {
            n = blockPos3.func_177952_p() > 0 ? 1 : -1;
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            d3 = n * 20;
            d2 = d6 == (double)Math.abs(blockPos3.func_177952_p()) ? d8 : 1.0 - d8;
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        int n4 = (int)(d3 * d2);
        BlockPos blockPos4 = this.func_180425_c().func_177982_a(n3, 0, n4);
        blockPos4 = new BlockPos(blockPos4.func_177958_n(), b1.a(this.field_70170_p, blockPos4.func_177958_n(), blockPos4.func_177952_p()) + 1, blockPos4.func_177952_p());
        return blockPos4;
    }

    /*
     * Exception decompiling
     */
    void a(UUID var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[DOLOOP]], but top level block is 1[TRYBLOCK]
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

    void a(UUID uUID, Collection<b5> collection) {
        List<BlockPos> list = this.a(this.func_180425_c(), BlockLog.class, 30, 4, null);
        BlockPos blockPos = null;
        for (BlockPos blockPos2 : list) {
            Block block = this.field_70170_p.func_180495_p(blockPos2.func_177977_b()).func_177230_c();
            if (block instanceof BlockLog) continue;
            try {
                if (block == Blocks.field_150350_a) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            boolean bl2 = false;
            for (b5 b52 : collection) {
                if (!b52.a(blockPos2)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            blockPos = blockPos2;
            break;
        }
        try {
            if (blockPos == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        b5.a(this.field_70170_p, blockPos, uUID);
        this.a("Someone, go fall this tree!");
    }

    al_0 A() {
        block4: {
            long l2 = this.field_70170_p.func_72820_D();
            try {
                try {
                    if (l2 >= 12300L && l2 <= 23850L) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                return al_0.ACTIVE;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        return al_0.REST;
    }

    boolean s(UUID uUID) {
        return this.a(uUID, true);
    }

    boolean a(UUID uUID, boolean bl2) {
        Iterator<Object> iterator;
        Object object2;
        HashSet<EntityLivingBase> hashSet = bk_0.b(uUID);
        ca_0 ca_02 = bk_0.m(uUID);
        try {
            if (ca_02 == null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        for (Object object2 : this.field_70170_p.func_72872_a(ca_0.class, new AxisAlignedBB(ca_02.field_70165_t - 30.0, ca_02.field_70163_u - 30.0, ca_02.field_70161_v - 30.0, ca_02.field_70165_t + 30.0, ca_02.field_70163_u + 30.0, ca_02.field_70161_v + 30.0))) {
            try {
                if (!this.func_70685_l((Entity)object2)) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                try {
                    if (((bi)object2).O() && this.O()) {
                        continue;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            iterator = (Optional)object2.func_184212_Q().func_187225_a(ae);
            try {
                if (!iterator.isPresent()) {
                    hashSet.add((EntityLivingBase)object2);
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (((UUID)iterator.get()).equals(uUID)) continue;
                hashSet.add((EntityLivingBase)object2);
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        EntityLivingBase entityLivingBase = null;
        object2 = new ArrayList();
        for (EntityLivingBase entityLivingBase2 : hashSet) {
            try {
                if (entityLivingBase2.field_70128_L) {
                    object2.add(entityLivingBase2);
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (ca_02.func_70032_d((Entity)entityLivingBase2) > 30.0f) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (entityLivingBase != null && !(this.func_70032_d((Entity)entityLivingBase) > this.func_70032_d((Entity)entityLivingBase2))) continue;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            entityLivingBase = entityLivingBase2;
        }
        iterator = object2.iterator();
        while (iterator.hasNext()) {
            EntityLivingBase entityLivingBase2;
            entityLivingBase2 = (EntityLivingBase)iterator.next();
            bk_0.a(uUID, entityLivingBase2);
        }
        try {
            if (entityLivingBase == null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.D() != bj_0.ATTACK) {
                this.D.func_187227_b(z, (Object)false);
                this.b(bj_0.NULL);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        iterator = this.c(entityLivingBase.func_180425_c());
        try {
            this.func_70661_as().func_75492_a((double)iterator.func_177958_n(), (double)iterator.func_177956_o(), (double)iterator.func_177952_p(), 0.7);
            this.e();
            if (this.func_70032_d((Entity)entityLivingBase) > 1.5f) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (this.aH > 0) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        float f2 = (float)(Math.atan2(this.field_70161_v - entityLivingBase.field_70161_v, this.field_70165_t - entityLivingBase.field_70165_t) * 57.29577951308232 + 90.0);
        this.b(f2);
        this.b(bj_0.ATTACK);
        this.aH = 84;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void d(UUID uUID) {
        try {
            if (this.s(uUID)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        al_0 al_02 = bk_0.n(uUID);
        try {
            switch (al_02) {
                case REST: {
                    this.p(uUID);
                    return;
                }
                case ACTIVE: {
                    this.W = null;
                    this.e(uUID);
                    return;
                }
                default: {
                    return;
                }
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    void e(UUID uUID) {
        block22: {
            block20: {
                block21: {
                    BlockPos blockPos = bk_0.k(uUID);
                    try {
                        if (blockPos == null) {
                            this.aL = null;
                            this.t(uUID);
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    ca_0 ca_02 = bk_0.m(uUID);
                    try {
                        if (bk_0.e(uUID)) {
                            this.func_70661_as().func_75499_g();
                            this.aL = null;
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        if (ca_02 == null) {
                            System.out.println("leader of tribe " + uUID + " is null");
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        if (ca_02.func_70032_d((Entity)this) > 20.0f) {
                            this.func_70107_b(ca_02.field_70165_t, ca_02.field_70163_u, ca_02.field_70161_v);
                            this.aL = null;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        try {
                            if (this.field_70173_aa % 40 != 0) break block20;
                            if (!this.aq.equals((Object)this.func_174791_d())) break block21;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        this.aL = this.r(uUID);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                this.aq = this.func_174791_d();
            }
            try {
                try {
                    if (this.aL != null && !(this.aL.func_185332_f((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) < 4.0)) break block22;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.aL = this.r(uUID);
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        this.func_70661_as().func_75492_a((double)this.aL.func_177958_n(), (double)this.aL.func_177956_o(), (double)this.aL.func_177952_p(), (double)0.35f);
        this.e();
    }

    void t(UUID uUID) {
        try {
            if (this.r() != null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Collection<b5> collection = bk_0.a(uUID);
        try {
            if (collection == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        b5 b52 = null;
        for (b5 b53 : collection) {
            if (!b53.b(this)) continue;
            b52 = b53;
            break;
        }
        if (b52 == null) {
            for (b5 b53 : collection) {
                try {
                    try {
                        if (this.O() && !this.b(uUID, b53)) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    if (!this.a(b53)) {
                        this.ao = true;
                        continue;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                if (!b53.c(this)) continue;
                b52 = b53;
                try {
                    this.X = null;
                    if (b53.c() == b5.a.FALL_TREE) {
                        this.a("Ima fall this tree owo");
                        break;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.a("Ima go mine uwu");
                this.a(b53.g());
                this.field_70170_p.func_175656_a(b53.g(), Blocks.field_150350_a.func_176223_P());
                break;
            }
        }
        try {
            if (b52 == null) {
                this.f(uUID);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (b52.c() == b5.a.FALL_TREE) {
                this.a(uUID, b52.g(), b52);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (b52.c() == b5.a.MINE) {
                this.c(uUID, b52);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    void a(BlockPos blockPos) {
        at_0.a.sendToAllTracking((IMessage)new af_0(this.A(), EnumParticleTypes.PORTAL.func_179346_b(), 30), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0));
        this.func_70107_b(0.5f + (float)blockPos.func_177958_n(), blockPos.func_177956_o(), 0.5f + (float)blockPos.func_177952_p());
        at_0.a.sendToAllTracking((IMessage)new af_0(this.A(), EnumParticleTypes.PORTAL.func_179346_b(), 30), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0));
    }

    void c(UUID uUID, b5 b52) {
        try {
            if (this.D() != bj_0.MINE) {
                this.a(uUID, b52);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        --this.aT;
        --this.av;
        if (this.av == 0) {
            IBlockState iBlockState;
            IBlockState iBlockState2 = this.field_70170_p.func_180495_p(this.X.func_177984_a());
            if (!(iBlockState2.func_177230_c() instanceof BlockFalling)) {
                b52.b(this.X);
                iBlockState = this.j();
                try {
                    if (iBlockState != null) {
                        at_0.a.sendTo((IMessage)new aR(this.X, false), (EntityPlayerMP)iBlockState);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            iBlockState = this.field_70170_p.func_180495_p(this.X);
            this.b(new ItemStack(iBlockState.func_177230_c().func_180660_a(iBlockState, this.func_70681_au(), 0), 1, iBlockState.func_177230_c().func_180651_a(iBlockState)));
            this.field_70170_p.func_175655_b(this.X, false);
        }
        try {
            if (this.aT <= 0) {
                this.aT = 100;
                this.av = 24;
                this.b(bj_0.NULL);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    void a(UUID uUID, b5 b52) {
        PathNavigate pathNavigate;
        block28: {
            block27: {
                block25: {
                    BlockPos blockPos;
                    block26: {
                        pathNavigate = this.func_70661_as();
                        try {
                            try {
                                if (this.X != null && b52.f().contains(this.X)) break block25;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            this.X = this.a(b52, uUID);
                            if (this.X != null) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        boolean bl2 = b52.f().isEmpty();
                        HashSet<BlockPos> hashSet = bk_0.b(uUID, b52);
                        UUID uUID2 = bk_0.o(uUID);
                        try {
                            if (uUID2 == null) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID2);
                        try {
                            if (entityPlayer == null) {
                                return;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        try {
                            if (!bl2) {
                                entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("<%s> It's impossible to mine here...", this.P())));
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        at_0.a.sendTo((IMessage)new aR(hashSet, false), (EntityPlayerMP)entityPlayer);
                        return;
                    }
                    if (Math.abs(this.func_180425_c().func_177956_o() - b52.g().func_177956_o()) > 3) {
                        blockPos = b52.g().func_177971_a(b52.b().func_176734_d().func_176730_m());
                        this.field_70170_p.func_175656_a(blockPos, Blocks.field_150350_a.func_176223_P());
                        this.a(blockPos);
                    }
                    blockPos = this.X.func_177971_a(b52.b().func_176734_d().func_176730_m());
                    pathNavigate.func_75492_a((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p(), (double)0.35f);
                    return;
                }
                IBlockState iBlockState = this.field_70170_p.func_180495_p(this.X);
                try {
                    if (!this.a(new ItemStack(iBlockState.func_177230_c().func_180660_a(iBlockState, com.schnurritv.sexmod.f.a, 0)))) {
                        this.ao = true;
                        this.c(uUID, true);
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    try {
                        try {
                            try {
                                if (this.field_70159_w != 0.0 || this.field_70179_y != 0.0) break block27;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (!this.field_70122_E) break block27;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        if (this.func_70011_f(this.X.func_177958_n(), this.X.func_177956_o(), this.X.func_177952_p()) > 3.0) break block27;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    if (++this.aQ >= 10) break block28;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            BlockPos blockPos = this.X.func_177971_a(b52.b().func_176734_d().func_176730_m());
            pathNavigate.func_75492_a((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p(), (double)0.35f);
            return;
        }
        pathNavigate.func_75499_g();
        this.aQ = 0;
        this.b(bj_0.MINE);
        this.field_70177_z = this.field_70759_as = (float)(Math.atan2(this.field_70161_v - (double)this.X.func_177952_p(), this.field_70165_t - (double)this.X.func_177958_n()) * 57.29577951308232 + 90.0);
        this.D.func_187227_b(aN, (Object)false);
    }

    @Nullable
    public EntityPlayer j() {
        try {
            if (!this.O()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        UUID uUID = UUID.fromString((String)this.D.func_187225_a(h));
        return this.field_70170_p.func_152378_a(uUID);
    }

    /*
     * Exception decompiling
     */
    BlockPos a(b5 var1_1, UUID var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 23[SWITCH]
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

    @Nullable
    BlockPos a(List<BlockPos> list, int n, EnumFacing enumFacing, BlockPos blockPos) {
        BlockPos blockPos2;
        int n2;
        ArrayList<BlockPos> arrayList;
        ArrayList<BlockPos> arrayList2;
        ArrayList<BlockPos> arrayList3;
        block33: {
            int n3;
            block32: {
                try {
                    if (list.isEmpty()) {
                        return null;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                arrayList3 = new ArrayList<BlockPos>();
                arrayList2 = new ArrayList<BlockPos>();
                arrayList = new ArrayList<BlockPos>();
                try {
                    try {
                        if (enumFacing != EnumFacing.SOUTH && enumFacing != EnumFacing.WEST) break block32;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    n3 = -1;
                    break block33;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            n3 = n2 = 1;
        }
        if (enumFacing.func_176740_k() == EnumFacing.Axis.Z) {
            blockPos2 = new BlockPos(blockPos.func_177958_n(), blockPos.func_177956_o(), list.get(0).func_177952_p());
            arrayList.add(blockPos2);
            arrayList.add(blockPos2.func_177984_a());
            arrayList.add(blockPos2.func_177984_a().func_177984_a());
            arrayList.add(blockPos2.func_177976_e());
            arrayList.add(blockPos2.func_177976_e().func_177984_a());
            arrayList.add(blockPos2.func_177976_e().func_177984_a().func_177984_a());
            arrayList.add(blockPos2.func_177974_f());
            arrayList.add(blockPos2.func_177974_f().func_177984_a());
            arrayList.add(blockPos2.func_177974_f().func_177984_a().func_177984_a());
            if (n == 0) {
                for (BlockPos blockPos3 : arrayList) {
                    arrayList2.add(blockPos3.func_177965_g(2));
                    arrayList2.add(blockPos3.func_177965_g(-2));
                }
                for (BlockPos blockPos3 : list) {
                    try {
                        if (arrayList2.contains(blockPos3)) continue;
                        arrayList3.add(blockPos3);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
            } else {
                for (BlockPos blockPos3 : arrayList) {
                    arrayList2.add(blockPos3.func_177965_g(n2 * 2 * n));
                }
                for (BlockPos blockPos3 : arrayList2) {
                    try {
                        if (!list.contains(blockPos3)) continue;
                        arrayList3.add(blockPos3);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
            }
        }
        if (enumFacing.func_176740_k() == EnumFacing.Axis.X) {
            blockPos2 = new BlockPos(list.get(0).func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
            arrayList.add(blockPos2);
            arrayList.add(blockPos2.func_177984_a());
            arrayList.add(blockPos2.func_177984_a().func_177984_a());
            arrayList.add(blockPos2.func_177978_c());
            arrayList.add(blockPos2.func_177978_c().func_177984_a());
            arrayList.add(blockPos2.func_177978_c().func_177984_a().func_177984_a());
            arrayList.add(blockPos2.func_177968_d());
            arrayList.add(blockPos2.func_177968_d().func_177984_a());
            arrayList.add(blockPos2.func_177968_d().func_177984_a().func_177984_a());
            if (n == 0) {
                for (BlockPos blockPos3 : arrayList) {
                    arrayList2.add(blockPos3.func_177970_e(2));
                    arrayList2.add(blockPos3.func_177970_e(-2));
                }
                for (BlockPos blockPos3 : list) {
                    try {
                        if (arrayList2.contains(blockPos3)) continue;
                        arrayList3.add(blockPos3);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
            } else {
                for (BlockPos blockPos3 : arrayList) {
                    arrayList2.add(blockPos3.func_177970_e(n2 * 2 * n));
                }
                for (BlockPos blockPos3 : arrayList2) {
                    try {
                        if (!list.contains(blockPos3)) continue;
                        arrayList3.add(blockPos3);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
            }
        }
        try {
            if (arrayList3.isEmpty()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return (BlockPos)arrayList3.get(this.func_70681_au().nextInt(arrayList3.size()));
    }

    void f(UUID uUID) {
        try {
            if (this.c(uUID, false)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.z();
    }

    void z() {
        block26: {
            block25: {
                block22: {
                    int n;
                    int n2;
                    block24: {
                        block23: {
                            block20: {
                                EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 15.0);
                                try {
                                    try {
                                        try {
                                            try {
                                                if (!this.O() || entityPlayer == null) break block20;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw ca_0.b(runtimeException);
                                            }
                                            if (!(entityPlayer.func_70032_d((Entity)this) < 2.0f)) break block20;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ca_0.b(runtimeException);
                                        }
                                        if (!((String)this.D.func_187225_a(h)).equals(entityPlayer.getPersistentID().toString())) break block20;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    this.func_70661_as().func_75499_g();
                                    return;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            try {
                                try {
                                    block21: {
                                        try {
                                            try {
                                                if (this.Z == null || this.func_70011_f(this.Z.func_177958_n(), this.Z.func_177956_o(), this.Z.func_177952_p()) > this.l()) break block21;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw ca_0.b(runtimeException);
                                            }
                                            if (this.af <= 100) break block22;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw ca_0.b(runtimeException);
                                        }
                                    }
                                    if (!this.func_70681_au().nextBoolean()) break block23;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                n2 = 1;
                                break block24;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                        }
                        n2 = -1;
                    }
                    int n3 = n2 * this.func_70681_au().nextInt(5);
                    try {
                        n = this.func_70681_au().nextBoolean() ? 1 : -1;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    int n4 = n * this.func_70681_au().nextInt(5);
                    int n5 = b1.a(this.field_70170_p, this.func_180425_c().func_177958_n() + n3, this.func_180425_c().func_177952_p() + n4);
                    this.Z = new BlockPos(this.func_180425_c().func_177958_n() + n3, n5, this.func_180425_c().func_177952_p() + n4);
                    this.af = 0;
                }
                try {
                    if (!(Math.sqrt(this.Z.func_177951_i((Vec3i)this.func_180425_c())) > 2.0)) break block25;
                    this.func_70661_as().func_75492_a((double)this.Z.func_177958_n(), (double)this.Z.func_177956_o(), (double)this.Z.func_177952_p(), (double)0.35f);
                    this.e();
                    break block26;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            ++this.af;
        }
    }

    double l() {
        return Math.sqrt(800.0);
    }

    boolean c(UUID uUID, boolean bl2) {
        block13: {
            try {
                if (this.v()) {
                    return false;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (this.b(uUID, bl2)) {
                    this.aE = 0;
                    return true;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                try {
                    if (--this.aE < 0 && this.ao) break block13;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                return false;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        this.aE = 300;
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)this.D.func_187225_a(h)));
        EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)this.D.func_187225_a(G));
        try {
            if (entityPlayer != null) {
                entityPlayer.func_146105_b((ITextComponent)new TextComponentString(eyeAndKoboldColor.getTextColor() + this.P() + "s " + TextFormatting.WHITE + "inventory is full and there are either no chests to put her items in or said chests are full as well"), false);
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return false;
    }

    boolean b(UUID uUID, boolean bl2) {
        block37: {
            block38: {
                TileEntityChest tileEntityChest;
                BlockPos blockPos3;
                BlockPos blockPos2;
                block35: {
                    block36: {
                        int n;
                        IItemHandler iItemHandler;
                        HashSet<BlockPos> hashSet = bk_0.j(uUID);
                        try {
                            if (hashSet == null) {
                                return false;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        blockPos2 = null;
                        for (BlockPos blockPos3 : hashSet) {
                            TileEntityChest tileEntityChest2 = (TileEntityChest)this.field_70170_p.func_175625_s(blockPos3);
                            iItemHandler = tileEntityChest2.getSingleChestHandler();
                            n = 0;
                            for (int j = 0; j < this.aG.getSlots(); ++j) {
                                ItemStack itemStack = this.aG.getStackInSlot(j);
                                try {
                                    if (itemStack.func_190926_b()) {
                                        continue;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                for (int k = 0; k < iItemHandler.getSlots(); ++k) {
                                    ItemStack itemStack2 = iItemHandler.insertItem(k, itemStack, true);
                                    if (itemStack2.func_190916_E() == itemStack.func_190916_E()) continue;
                                    n = 1;
                                    break;
                                }
                                try {
                                    if (n == 0) continue;
                                    break;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            try {
                                if (n == 0) {
                                    continue;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (blockPos2 == null) {
                                blockPos2 = blockPos3;
                                continue;
                            }
                            if (!(this.func_174818_b(blockPos2) > this.func_174818_b(blockPos3))) continue;
                            blockPos2 = blockPos3;
                        }
                        try {
                            if (blockPos2 == null) {
                                return false;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        if (this.func_70011_f(blockPos2.func_177958_n(), blockPos2.func_177956_o(), blockPos2.func_177952_p()) < 2.0) {
                            tileEntityChest = (TileEntityChest)this.field_70170_p.func_175625_s(blockPos2);
                            blockPos3 = tileEntityChest.getSingleChestHandler();
                            block25: for (int j = 0; j < this.aG.getSlots(); ++j) {
                                iItemHandler = this.aG.getStackInSlot(j);
                                try {
                                    if (iItemHandler.func_190926_b()) {
                                        continue;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                for (n = 0; n < blockPos3.getSlots(); ++n) {
                                    ItemStack itemStack = blockPos3.insertItem(n, (ItemStack)iItemHandler, false);
                                    try {
                                        if (itemStack.func_190916_E() <= 0) {
                                            this.aG.setStackInSlot(j, ItemStack.field_190927_a);
                                            continue block25;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    this.aG.setStackInSlot(j, itemStack);
                                    iItemHandler = itemStack;
                                }
                            }
                            this.field_70170_p.func_184133_a(null, blockPos2, SoundEvents.field_187654_U, SoundCategory.BLOCKS, 1.0f, 1.0f);
                            return true;
                        }
                        try {
                            try {
                                if (Math.abs(blockPos2.func_177956_o() - this.func_180425_c().func_177956_o()) <= 4) break block35;
                                if (!bl2) break block36;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            this.a(blockPos2);
                            break block37;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    return false;
                }
                tileEntityChest = this.func_70661_as();
                blockPos3 = this.c(blockPos2);
                try {
                    try {
                        tileEntityChest.func_75492_a((double)blockPos3.func_177958_n(), (double)blockPos3.func_177956_o(), (double)blockPos3.func_177952_p(), (double)0.35f);
                        if (tileEntityChest.func_75505_d() != null) break block37;
                        if (!bl2) break block38;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    this.a(blockPos2);
                    break block37;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            return false;
        }
        return true;
    }

    boolean b(UUID uUID, b5 b52) {
        List<ca_0> list = bk_0.p(uUID);
        Collection<b5> collection = bk_0.a(uUID);
        ca_0 ca_02 = null;
        Vec3d vec3d = new Vec3d((double)b52.g().func_177958_n(), (double)b52.g().func_177956_o(), (double)b52.g().func_177952_p());
        for (ca_0 ca_03 : list) {
            boolean bl2 = false;
            for (b5 b53 : collection) {
                if (!b53.b(ca_03)) continue;
                bl2 = true;
                break;
            }
            try {
                if (bl2) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (ca_03.r() != null) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            if (ca_02 == null) {
                ca_02 = ca_03;
                continue;
            }
            if (!(ca_02.func_174791_d().func_72438_d(vec3d) > ca_03.func_174791_d().func_72438_d(vec3d))) continue;
            ca_02 = ca_03;
        }
        return this.equals(ca_02);
    }

    /*
     * Exception decompiling
     */
    void a(UUID var1_1, b5 var2_2, BlockPos var3_3) {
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

    void a(UUID uUID, BlockPos blockPos, b5 b52) {
        block52: {
            try {
                if (this.D() != bj_0.MINE) {
                    this.a(blockPos, uUID);
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                --this.T;
                if (this.T > 0) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (this.T == 0) {
                    at_0.a.sendToAllAround((IMessage)new ac(this.A()), this.R());
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                if (this.field_70170_p.func_180495_p(blockPos).func_177230_c() == Blocks.field_150350_a) {
                    this.a(uUID, b52, blockPos);
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            try {
                --this.O;
                if (this.O >= 0) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            this.O = 24;
            this.T = 78;
            HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
            EntityPlayer entityPlayer = this.j();
            for (BlockPos blockPos2 : b52.f()) {
                try {
                    if (this.field_70170_p.func_180495_p(blockPos2).func_177230_c() == Blocks.field_150350_a) {
                        hashSet.add(blockPos2);
                        continue;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    try {
                        if (blockPos2.func_177958_n() == blockPos.func_177958_n() && blockPos2.func_177952_p() == blockPos.func_177952_p()) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                ItemStack itemStack = this.field_70170_p.func_180495_p(blockPos2).func_177230_c().func_185473_a(this.field_70170_p, blockPos, this.field_70170_p.func_180495_p(blockPos));
                try {
                    if (itemStack.func_77973_b() != Items.field_190931_a) {
                        this.b(itemStack);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                try {
                    this.aR = this.b(blockPos2);
                    this.field_70170_p.func_175655_b(blockPos2, false);
                    b52.b(blockPos2);
                    b52.a(hashSet);
                    hashSet.add(blockPos2);
                    if (entityPlayer != null) {
                        at_0.a.sendTo((IMessage)new aR(hashSet, false), (EntityPlayerMP)entityPlayer);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                return;
            }
            ItemStack itemStack = this.field_70170_p.func_180495_p(blockPos).func_177230_c().func_185473_a(this.field_70170_p, blockPos, this.field_70170_p.func_180495_p(blockPos));
            try {
                if (itemStack.func_77973_b() != Items.field_190931_a) {
                    this.b(itemStack);
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            this.aR = this.b(blockPos);
            this.field_70170_p.func_175655_b(blockPos, false);
            int n = 0;
            for (BlockPos blockPos3 : b52.f()) {
                try {
                    if (!(this.field_70170_p.func_180495_p(blockPos3).func_177230_c() instanceof BlockLog)) continue;
                    ++n;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            HashSet hashSet2 = new HashSet();
            try {
                for (int j = 0; j < n; ++j) {
                    hashSet2.add(blockPos.func_177982_a(0, j, 0));
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            HashSet<BlockPos> hashSet3 = new HashSet<BlockPos>();
            for (BlockPos blockPos4 : b52.f()) {
                try {
                    if (hashSet2.contains(blockPos4)) continue;
                    hashSet3.add(blockPos4);
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                try {
                    if (hashSet3.isEmpty() || entityPlayer == null) break block52;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                at_0.a.sendTo((IMessage)new aR(hashSet3, false), (EntityPlayerMP)entityPlayer);
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        int n = 1;
        while (true) {
            BlockPos blockPos4;
            blockPos4 = blockPos.func_177982_a(0, n, 0);
            IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos4);
            if (this.field_70170_p.func_180495_p(blockPos4).func_177230_c() instanceof BlockLog) {
                this.field_70170_p.func_175655_b(blockPos4, false);
                EntityFallingBlock entityFallingBlock = new EntityFallingBlock(this.field_70170_p, (double)blockPos4.func_177958_n() + 0.5, (double)blockPos4.func_177956_o(), (double)blockPos4.func_177952_p() + 0.5, iBlockState);
                entityFallingBlock.field_145812_b = 1;
                this.field_70170_p.func_72838_d((Entity)entityFallingBlock);
            }
            try {
                if (!b52.f().contains(blockPos4)) {
                    break;
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            ++n;
        }
    }

    ItemStack b(BlockPos blockPos) {
        block24: {
            int n;
            int n2;
            block23: {
                block22: {
                    block21: {
                        block20: {
                            ItemStack itemStack = new ItemStack(Item.func_150898_a((Block)this.field_70170_p.func_180495_p(blockPos).func_177230_c()));
                            n2 = ItemBlock.func_150891_b((Item)itemStack.func_77973_b());
                            n = itemStack.func_77973_b().getMetadata(itemStack);
                            try {
                                try {
                                    if (n2 != 17 || n != 1) break block20;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                return new ItemStack(Blocks.field_150345_g, 1, 1);
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                        }
                        try {
                            try {
                                if (n2 != 17 || n != 2) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            return new ItemStack(Blocks.field_150345_g, 1, 2);
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    try {
                        try {
                            if (n2 != 17 || n != 3) break block22;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        return new ItemStack(Blocks.field_150345_g, 1, 3);
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                try {
                    try {
                        if (n2 != 162 || n != 0) break block23;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    return new ItemStack(Blocks.field_150345_g, 1, 4);
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                try {
                    if (n2 != 162 || n != 1) break block24;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                return new ItemStack(Blocks.field_150345_g, 1, 5);
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        return new ItemStack(Blocks.field_150345_g, 1, 0);
    }

    void a(BlockPos blockPos, UUID uUID) {
        BlockPos blockPos2;
        block34: {
            EntityPlayer entityPlayer;
            block35: {
                ArrayList<BlockPos> arrayList;
                block33: {
                    block32: {
                        block31: {
                            block30: {
                                blockPos2 = null;
                                arrayList = new ArrayList<BlockPos>();
                                try {
                                    try {
                                        if (!this.field_70170_p.func_180495_p(blockPos.func_177978_c().func_177977_b()).func_185917_h() || this.field_70170_p.func_180495_p(blockPos.func_177978_c()).func_185913_b()) break block30;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw ca_0.b(runtimeException);
                                    }
                                    arrayList.add(blockPos.func_177978_c());
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                            }
                            try {
                                try {
                                    if (!this.field_70170_p.func_180495_p(blockPos.func_177974_f().func_177977_b()).func_185917_h() || this.field_70170_p.func_180495_p(blockPos.func_177974_f()).func_185913_b()) break block31;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                arrayList.add(blockPos.func_177974_f());
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                        }
                        try {
                            try {
                                if (!this.field_70170_p.func_180495_p(blockPos.func_177968_d().func_177977_b()).func_185917_h() || this.field_70170_p.func_180495_p(blockPos.func_177968_d()).func_185913_b()) break block32;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            arrayList.add(blockPos.func_177968_d());
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    try {
                        try {
                            if (!this.field_70170_p.func_180495_p(blockPos.func_177976_e().func_177977_b()).func_185917_h() || this.field_70170_p.func_180495_p(blockPos.func_177976_e()).func_185913_b()) break block33;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        arrayList.add(blockPos.func_177976_e());
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                for (BlockPos blockPos3 : arrayList) {
                    if (blockPos2 == null) {
                        blockPos2 = blockPos3;
                        continue;
                    }
                    double d2 = new Vec3d((double)((float)blockPos2.func_177958_n() + 0.5f), (double)blockPos2.func_177956_o(), (double)((float)blockPos2.func_177952_p() + 0.5f)).func_72438_d(this.func_174791_d());
                    double d3 = new Vec3d((double)((float)blockPos3.func_177958_n() + 0.5f), (double)blockPos3.func_177956_o(), (double)((float)blockPos3.func_177952_p() + 0.5f)).func_72438_d(this.func_174791_d());
                    if (!(d3 < d2)) continue;
                    blockPos2 = blockPos3;
                }
                if (blockPos2 == null) {
                    bk_0.c(uUID, this);
                    entityPlayer = this.j();
                    try {
                        if (entityPlayer == null) {
                            return;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    entityPlayer.func_146105_b((ITextComponent)new TextComponentString("Your kobolds cannot fall this tree because it starts underground"), true);
                    return;
                }
                try {
                    try {
                        if (!(this.func_180425_c().func_185332_f(blockPos2.func_177958_n(), blockPos2.func_177956_o(), blockPos2.func_177952_p()) > 1.0)) break block34;
                        if (Math.abs(this.func_180425_c().func_177956_o() - blockPos2.func_177956_o()) <= 4) break block35;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    this.a(blockPos2);
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            entityPlayer = this.c(blockPos2);
            this.func_70661_as().func_75492_a((double)entityPlayer.func_177958_n() + 0.5, (double)entityPlayer.func_177956_o(), (double)entityPlayer.func_177952_p() + 0.5, 0.35);
            this.e();
            return;
        }
        float f2 = 0.0f;
        if (blockPos2.func_177973_b((Vec3i)blockPos).equals((Object)new BlockPos(0, 0, -1))) {
            f2 = 0.0f;
        }
        if (blockPos2.func_177973_b((Vec3i)blockPos).equals((Object)new BlockPos(1, 0, 0))) {
            f2 = 90.0f;
        }
        if (blockPos2.func_177973_b((Vec3i)blockPos).equals((Object)new BlockPos(0, 0, 1))) {
            f2 = 180.0f;
        }
        if (blockPos2.func_177973_b((Vec3i)blockPos).equals((Object)new BlockPos(-1, 0, 0))) {
            f2 = -90.0f;
        }
        this.a(new Vec3d((double)blockPos2.func_177958_n() + 0.5, (double)blockPos2.func_177956_o(), (double)blockPos2.func_177952_p() + 0.5));
        this.b(f2);
        this.D.func_187227_b(z, (Object)true);
        this.D.func_187227_b(aN, (Object)true);
        this.b(bj_0.MINE);
        this.field_70170_p.func_175655_b(blockPos2.func_177984_a(), false);
    }

    void r() {
        try {
            if (this.aa) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Optional optional = (Optional)this.D.func_187225_a(ae);
        try {
            if (!optional.isPresent()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        this.D.func_187227_b(G, (Object)bk_0.i((UUID)optional.get()).toString());
    }

    @Override
    public void b(bj_0 bj_02) {
        block25: {
            block23: {
                block21: {
                    try {
                        block22: {
                            try {
                                try {
                                    if (this.D() != bj_0.MATING_PRESS_CUM) break block21;
                                    if (bj_02 == bj_0.MATING_PRESS_SOFT) break block22;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw ca_0.b(runtimeException);
                                }
                                if (bj_02 != bj_0.MATING_PRESS_HARD) break block21;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                        }
                        return;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                try {
                    block24: {
                        try {
                            try {
                                if (this.D() != bj_0.KOBOLD_ANAL_CUM) break block23;
                                if (bj_02 == bj_0.KOBOLD_ANAL_SLOW) break block24;
                            }
                            catch (RuntimeException runtimeException) {
                                throw ca_0.b(runtimeException);
                            }
                            if (bj_02 != bj_0.KOBOLD_ANAL_FAST) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                block26: {
                    try {
                        try {
                            if (this.D() != bj_0.CUMBLOWJOB) break block25;
                            if (bj_02 == bj_0.SUCKBLOWJOB) break block26;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        if (bj_02 != bj_0.THRUSTBLOWJOB) break block25;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        try {
            if (bj_02 == bj_0.MATING_PRESS_CUM) {
                this.M = 0;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        super.b(bj_02);
    }

    public void func_70645_a(DamageSource damageSource) {
        try {
            super.func_70645_a(damageSource);
            if (this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Optional optional = (Optional)this.D.func_187225_a(ae);
        try {
            if (!optional.isPresent()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        UUID uUID = (UUID)optional.get();
        bk_0.a(uUID, this);
        if (this.O()) {
            EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)this.func_184212_Q().func_187225_a(h)));
            try {
                if (entityPlayer != null) {
                    entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("%s%s%s has perished %suwu", TextFormatting.RED, this.P(), TextFormatting.WHITE, TextFormatting.RED)));
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
    }

    @Override
    protected bj_0 c(bj_0 bj_02) {
        try {
            if (bj_02 == bj_0.SUCKBLOWJOB_BLINK) {
                return bj_0.THRUSTBLOWJOB;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (bj_02 == bj_0.KOBOLD_ANAL_SLOW) {
                return bj_0.KOBOLD_ANAL_FAST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return null;
    }

    @Override
    protected bj_0 a(bj_0 bj_02) {
        block14: {
            block13: {
                block12: {
                    try {
                        try {
                            if (bj_02 != bj_0.THRUSTBLOWJOB && bj_02 != bj_0.SUCKBLOWJOB_BLINK) break block12;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        return bj_0.CUMBLOWJOB;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                try {
                    try {
                        if (bj_02 != bj_0.KOBOLD_ANAL_SLOW && bj_02 != bj_0.KOBOLD_ANAL_FAST) break block13;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    return bj_0.KOBOLD_ANAL_CUM;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                try {
                    if (bj_02 != bj_0.MATING_PRESS_HARD && bj_02 != bj_0.MATING_PRESS_SOFT) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                return bj_0.MATING_PRESS_CUM;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        return null;
    }

    @Override
    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        super.func_70014_b(nBTTagCompound);
        nBTTagCompound.func_74776_a("body_size", ((Float)this.D.func_187225_a(ar)).floatValue());
        nBTTagCompound.func_74768_a("eyeColorX", ((BlockPos)this.D.func_187225_a(H)).func_177958_n());
        nBTTagCompound.func_74768_a("eyeColorY", ((BlockPos)this.D.func_187225_a(H)).func_177956_o());
        nBTTagCompound.func_74768_a("eyeColorZ", ((BlockPos)this.D.func_187225_a(H)).func_177952_p());
        nBTTagCompound.func_74778_a("model", (String)this.D.func_187225_a(K));
        nBTTagCompound.func_74778_a("name", (String)this.D.func_187225_a(N));
        nBTTagCompound.func_74778_a("master", (String)this.D.func_187225_a(h));
        nBTTagCompound.func_74782_a("inventory", (NBTBase)this.aG.serializeNBT());
        nBTTagCompound.func_74778_a("bodyColor", (String)this.D.func_187225_a(G));
        nBTTagCompound.func_74757_a("editedColorManually", this.aa);
        Optional optional = (Optional)this.D.func_187225_a(ae);
        try {
            if (optional.isPresent()) {
                nBTTagCompound.func_186854_a("tribeId", (UUID)optional.get());
                nBTTagCompound.func_74757_a("isLeader", bk_0.e((UUID)optional.get(), this));
                nBTTagCompound.func_74778_a("tribeName", (String)this.D.func_187225_a(a1));
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
    }

    @Override
    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        block18: {
            UUID uUID;
            block19: {
                super.func_70037_a(nBTTagCompound);
                String string = nBTTagCompound.func_74779_i("model");
                try {
                    if (!"".equals(string)) {
                        this.D.func_187227_b(K, (Object)string);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                BlockPos blockPos = new BlockPos(nBTTagCompound.func_74762_e("eyeColorX"), nBTTagCompound.func_74762_e("eyeColorY"), nBTTagCompound.func_74762_e("eyeColorZ"));
                try {
                    if (!BlockPos.field_177992_a.equals((Object)blockPos)) {
                        this.D.func_187227_b(H, (Object)blockPos);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.D.func_187227_b(ar, (Object)Float.valueOf(nBTTagCompound.func_74760_g("body_size")));
                this.D.func_187227_b(N, (Object)nBTTagCompound.func_74779_i("name"));
                this.D.func_187227_b(h, (Object)nBTTagCompound.func_74779_i("master"));
                this.aG.deserializeNBT(nBTTagCompound.func_74775_l("inventory"));
                String string2 = nBTTagCompound.func_74779_i("bodyColor");
                try {
                    if (!"".equals(string2)) {
                        this.D.func_187227_b(G, (Object)nBTTagCompound.func_74779_i("bodyColor"));
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
                this.aa = nBTTagCompound.func_74767_n("editedColorManually");
                uUID = nBTTagCompound.func_186857_a("tribeId");
                try {
                    try {
                        try {
                            if (uUID == null || this.field_70128_L) break block18;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        this.D.func_187227_b(ae, (Object)Optional.of((Object)uUID));
                        if (bk_0.h(uUID)) break block19;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    bk_0.a(uUID, EyeAndKoboldColor.valueOf((String)this.D.func_187225_a(G)));
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            try {
                bk_0.d(uUID, this);
                if (nBTTagCompound.func_74767_n("isLeader")) {
                    bk_0.b(uUID, this);
                }
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
            this.D.func_187227_b(a1, (Object)nBTTagCompound.func_74779_i("tribeName"));
        }
    }

    @Override
    public boolean a() {
        boolean bl2;
        try {
            if (this.j) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        Block block = this.field_70170_p.func_180495_p(this.func_180425_c().func_177982_a(0, 1, 0)).func_177230_c();
        try {
            bl2 = !block.func_176205_b((IBlockAccess)this.field_70170_p, this.func_180425_c().func_177982_a(0, 1, 0));
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return bl2;
    }

    boolean v() {
        int n = 0;
        while (true) {
            block5: {
                try {
                    try {
                        if (n >= this.aG.getSlots()) break;
                        if (this.aG.getStackInSlot(n).func_190926_b()) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    return false;
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            ++n;
        }
        return true;
    }

    boolean a(b5 b52) {
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
        for (BlockPos blockPos : b52.f()) {
            IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos);
            ItemStack itemStack = iBlockState.func_177230_c().func_185473_a(this.field_70170_p, blockPos, iBlockState);
            arrayList.add(itemStack);
        }
        return this.a((List<ItemStack>)arrayList);
    }

    boolean a(ItemStack itemStack) {
        return this.a(this.aG, itemStack, true, false);
    }

    boolean a(List<ItemStack> list) {
        ItemStackHandler itemStackHandler = new ItemStackHandler(this.aG.getSlots());
        try {
            for (int j = 0; j < itemStackHandler.getSlots(); ++j) {
                itemStackHandler.setStackInSlot(j, this.aG.getStackInSlot(j));
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        for (ItemStack itemStack : list) {
            try {
                if (this.a(itemStackHandler, itemStack, true, false)) continue;
                return false;
            }
            catch (RuntimeException runtimeException) {
                throw ca_0.b(runtimeException);
            }
        }
        return true;
    }

    boolean b(ItemStack itemStack) {
        return this.a(this.aG, itemStack, false, true);
    }

    boolean a(ItemStackHandler itemStackHandler, ItemStack itemStack, boolean bl2, boolean bl3) {
        ItemStack itemStack2;
        int n;
        for (n = 0; n < itemStackHandler.getSlots(); ++n) {
            int n2;
            block22: {
                block23: {
                    itemStack2 = itemStackHandler.getStackInSlot(n);
                    try {
                        if (itemStack2.func_77973_b() != itemStack.func_77973_b()) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    try {
                        if (itemStack2.func_77960_j() != itemStack.func_77960_j()) {
                            continue;
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    n2 = itemStack2.func_77976_d();
                    try {
                        try {
                            if (n2 <= itemStack.func_190916_E() + itemStack2.func_190916_E()) break block22;
                            if (bl2) break block23;
                        }
                        catch (RuntimeException runtimeException) {
                            throw ca_0.b(runtimeException);
                        }
                        itemStack2.func_190920_e(itemStack2.func_190916_E() + itemStack.func_190916_E());
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                }
                return true;
            }
            int n3 = n2 - itemStack2.func_190916_E();
            itemStack2.func_190920_e(n2);
            itemStack.func_190920_e(itemStack.func_190916_E() - n3);
        }
        for (n = 0; n < itemStackHandler.getSlots(); ++n) {
            block24: {
                itemStack2 = itemStackHandler.getStackInSlot(n);
                try {
                    try {
                        if (itemStack2.func_77973_b() != Items.field_190931_a) continue;
                        if (bl2) break block24;
                    }
                    catch (RuntimeException runtimeException) {
                        throw ca_0.b(runtimeException);
                    }
                    itemStackHandler.setStackInSlot(n, itemStack);
                }
                catch (RuntimeException runtimeException) {
                    throw ca_0.b(runtimeException);
                }
            }
            return true;
        }
        try {
            if (bl2) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        try {
            if (!bl3) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        EntityItem entityItem = new EntityItem(this.field_70170_p);
        entityItem.func_92058_a(itemStack);
        entityItem.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70170_p.func_72838_d((Entity)entityItem);
        return false;
    }

    void b(SoundEvent soundEvent, float f2) {
        float f3 = 0.25f - ((Float)this.D.func_187225_a(ar)).floatValue();
        double d2 = f3 / 0.25f;
        float f4 = (float)b1.a((double)0.9f, (double)1.1f, d2);
        this.a(soundEvent, f2, f4);
    }

    void b(SoundEvent soundEvent) {
        this.b(soundEvent, 1.0f);
    }

    void a(SoundEvent[] soundEventArray) {
        this.b(soundEventArray, 1.0f);
    }

    void b(SoundEvent[] soundEventArray, float f2) {
        this.b(soundEventArray[this.func_70681_au().nextInt(soundEventArray.length)], f2);
    }

    /*
     * Exception decompiling
     */
    @Override
    protected <E extends IAnimatable> PlayState a(AnimationEvent<E> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 18[SWITCH]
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
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        AnimationController.ISoundListener iSoundListener = var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 33[SWITCH]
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
        this.b.transitionLengthTicks = 10.0;
        this.g.registerSoundListener(iSoundListener);
        animationData.addAnimationController(this.g);
        animationData.addAnimationController(this.b);
        animationData.addAnimationController(this.B);
    }

    public int func_70302_i_() {
        return 27;
    }

    public boolean func_191420_l() {
        return false;
    }

    public ItemStack func_70301_a(int n) {
        try {
            if (n >= this.aG.getSlots()) {
                return ItemStack.field_190927_a;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ca_0.b(runtimeException);
        }
        return this.aG.getStackInSlot(n);
    }

    public ItemStack func_70298_a(int n, int n2) {
        return this.aG.extractItem(n, n2, false);
    }

    public ItemStack func_70304_b(int n) {
        return this.aG.extractItem(n, this.aG.getStackInSlot(n).func_190916_E(), false);
    }

    public void func_70299_a(int n, ItemStack itemStack) {
        this.aG.setStackInSlot(n, itemStack);
    }

    public int func_70297_j_() {
        return 64;
    }

    public void func_70296_d() {
    }

    public boolean func_70300_a(EntityPlayer entityPlayer) {
        return true;
    }

    public void func_174889_b(EntityPlayer entityPlayer) {
    }

    public void func_174886_c(EntityPlayer entityPlayer) {
    }

    public boolean func_94041_b(int n, ItemStack itemStack) {
        return true;
    }

    public int func_174887_a_(int n) {
        return n;
    }

    public void func_174885_b(int n, int n2) {
    }

    public int func_174890_g() {
        return 0;
    }

    public void func_174888_l() {
    }

    private static RuntimeException b(RuntimeException runtimeException) {
        return runtimeException;
    }
}

