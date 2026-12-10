/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  javax.vecmath.Vector2f
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemElytra
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.google.common.base.Optional;
import com.schnurritv.sexmod.R;
import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b3;
import com.schnurritv.sexmod.bE;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.cF;
import com.schnurritv.sexmod.cS;
import com.schnurritv.sexmod.k_0;
import com.schnurritv.sexmod.p;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.vecmath.Vector2f;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemElytra;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class bg
extends bs {
    public static final String ag = "sexmod:CustomModel";
    public static final String ae = "sexmod:GirlSpecific";
    public static final float aj = 0.0f;
    public static final int af = 100;
    public static final int ad = 65;
    public static boolean ak = true;
    public Vector2f U = new Vector2f(0.0f, 0.0f);
    public boolean ab = false;
    public boolean Z = false;
    public boolean V = false;
    public boolean ac = true;
    public boolean ah = false;
    protected static final DataParameter<Optional<UUID>> aa = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187203_m).func_187156_b().func_187161_a(118);
    public static Hashtable<UUID, bg> W = new Hashtable();
    public static List<bg> X = new ArrayList<bg>();
    int Y = -1;
    public boolean ai = true;

    protected bg(World world) {
        super(world);
        this.func_70105_a(0.1f, 0.1f);
        X.add(this);
    }

    protected bg(World world, UUID uUID) {
        this(world);
        this.D.func_187227_b(aa, (Object)Optional.of((Object)uUID));
    }

    @Nullable
    public static bg e(UUID uUID) {
        return W.get(uUID);
    }

    @Nullable
    public static bg c(@Nonnull EntityPlayer entityPlayer) {
        return W.get(entityPlayer.getPersistentID());
    }

    @Nullable
    public static bg b(UUID uUID) {
        try {
            for (bi bi2 : bg.J()) {
                try {
                    if (bi2.field_70170_p.field_72995_K) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
                try {
                    if (!(bi2 instanceof bg)) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
                bg bg2 = (bg)bi2;
                if (!uUID.equals(bg2.q())) continue;
                return bg2;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        return null;
    }

    @Override
    public NetworkRegistry.TargetPoint R() {
        return new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u - 0.0, this.field_70161_v, 50.0);
    }

    public void a(int n, bj_0 bj_02) {
        at_0.a.sendToAllTracking((IMessage)new cS(this.q(), n, bj_02), this.R());
    }

    public boolean func_70067_L() {
        return false;
    }

    public boolean i() {
        return true;
    }

    public boolean b() {
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public void o() {
    }

    public boolean k() {
        return true;
    }

    public boolean a(String string) {
        return false;
    }

    public boolean s() {
        return false;
    }

    @Override
    public String P() {
        if (((Optional)this.D.func_187225_a(aa)).isPresent()) {
            EntityPlayer entityPlayer = this.field_70170_p.func_152378_a((UUID)((Optional)this.D.func_187225_a(aa)).get());
            try {
                if (entityPlayer != null) {
                    return entityPlayer.func_70005_c_();
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
        }
        return "anonymous horny girl";
    }

    public void r() {
    }

    public abstract void b(String var1, UUID var2);

    public abstract p b(int var1);

    public abstract String c(int var1);

    public Vec3i a(int n) {
        return new Vec3i(255, 255, 255);
    }

    @Override
    public boolean func_70104_M() {
        return false;
    }

    public boolean func_70058_J() {
        return true;
    }

    public boolean n() {
        return false;
    }

    public void z() {
        this.D.func_187227_b(field_184621_as, (Object)Byte.valueOf("1"));
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.D.func_187214_a(aa, (Object)Optional.absent());
    }

    @SideOnly(value=Side.CLIENT)
    public static void j() {
        bg bg2 = bg.e(Minecraft.func_71410_x().field_71439_g.getPersistentID());
        try {
            if (bg2 == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        bg2.x();
    }

    @Override
    public void x() {
        try {
            this.E = null;
            this.func_189654_d(false);
            if (this.field_70170_p.field_72995_K) {
                this.g();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    protected void g() {
        block2: {
            try {
                if (!this.f() && !this.m()) break block2;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
            bE.a(true);
            EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
            entityPlayerSP.func_82142_c(false);
            entityPlayerSP.func_189654_d(false);
            entityPlayerSP.field_70145_X = false;
            this.D.func_187227_b(z, (Object)false);
            at_0.a.sendToServer((IMessage)new R(this.A()));
        }
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean C() {
        boolean bl2;
        block5: {
            block4: {
                Minecraft minecraft = Minecraft.func_71410_x();
                try {
                    try {
                        if (this.m() && minecraft.field_71474_y.field_74320_O == 0) break block4;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bg.a(concurrentModificationException);
                    }
                    bl2 = true;
                    break block5;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    protected void b(boolean bl2) {
        try {
            if (!ak) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            if (this.q() == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(this.q());
        try {
            if (entityPlayer == null) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            entityPlayer.field_71075_bZ.field_75101_c = bl2;
            if (!bl2) {
                entityPlayer.field_71075_bZ.field_75100_b = false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        entityPlayer.func_71016_p();
    }

    public static boolean c(UUID uUID) {
        bg.h();
        for (Map.Entry<UUID, bg> entry : W.entrySet()) {
            UUID uUID2 = entry.getKey();
            try {
                if (!uUID.equals(uUID2)) continue;
                return true;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
        }
        return false;
    }

    public static boolean e(EntityPlayer entityPlayer) {
        return bg.c(entityPlayer.getPersistentID());
    }

    protected EntityPlayer l() {
        List list = this.field_70170_p.field_73010_i;
        EntityPlayer entityPlayer = null;
        for (EntityPlayer entityPlayer2 : list) {
            try {
                if (entityPlayer2.getPersistentID().equals(((Optional)this.D.func_187225_a(aa)).get())) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
            if (entityPlayer == null) {
                entityPlayer = entityPlayer2;
                continue;
            }
            double d2 = entityPlayer.func_70092_e(this.t().field_72450_a, this.t().field_72448_b, this.t().field_72449_c);
            double d3 = entityPlayer2.func_70092_e(this.t().field_72450_a, this.t().field_72448_b, this.t().field_72449_c);
            if (!(d3 < d2)) continue;
            entityPlayer = entityPlayer2;
        }
        return entityPlayer;
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public boolean u() {
        EntityPlayer entityPlayer = this.l();
        try {
            if (entityPlayer == null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        return entityPlayer.getPersistentID().equals(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    public Vec3d t() {
        return new Vec3d(this.field_70165_t, this.field_70163_u - 0.0, this.field_70161_v);
    }

    protected void a(UUID uUID) {
        EntityPlayerMP entityPlayerMP = (EntityPlayerMP)this.field_70170_p.func_152378_a(uUID);
        EntityPlayerMP entityPlayerMP2 = (EntityPlayerMP)this.field_70170_p.func_152378_a((UUID)((Optional)this.D.func_187225_a(aa)).get());
        at_0.a.sendTo((IMessage)new a5(false), entityPlayerMP);
        at_0.a.sendTo((IMessage)new a5(false), entityPlayerMP2);
        this.g(uUID);
        this.field_70177_z = 0.0f;
        this.field_70759_as = 0.0f;
        entityPlayerMP.field_70177_z = 180.0f;
        entityPlayerMP.field_70759_as = 180.0f;
        entityPlayerMP.func_189654_d(true);
        entityPlayerMP.field_70145_X = true;
        Vec3d vec3d = this.func_174791_d();
        entityPlayerMP.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c + 1.0);
        entityPlayerMP.field_71075_bZ.field_75100_b = true;
        entityPlayerMP2.field_71075_bZ.field_75100_b = true;
        this.j(uUID);
        this.D.func_187227_b(z, (Object)true);
        this.a(vec3d);
        this.b(0.0f);
    }

    protected void func_180429_a(BlockPos blockPos, Block block) {
        super.func_180429_a(blockPos, block);
    }

    public AxisAlignedBB a(EntityPlayer entityPlayer) {
        return entityPlayer.func_174813_aQ();
    }

    public void func_70071_h_() {
        try {
            this.field_70145_X = true;
            this.func_189654_d(true);
            super.func_70071_h_();
            this.B();
            if (!this.field_70170_p.field_72995_K) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            if (this.m()) {
                b3.b.a();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    void v() {
        Minecraft.func_71410_x().field_71439_g.eyeHeight = this.func_70047_e();
    }

    @SideOnly(value=Side.CLIENT)
    public boolean m() {
        try {
            if (!((Optional)this.D.func_187225_a(aa)).isPresent()) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        return ((UUID)((Optional)this.D.func_187225_a(aa)).get()).equals(Minecraft.func_71410_x().field_71439_g.getPersistentID());
    }

    void b(EntityPlayer entityPlayer) {
        NBTTagCompound nBTTagCompound = entityPlayer.getEntityData();
        String string = nBTTagCompound.func_74779_i(ag + (Object)((Object)k_0.a((Entity)this)));
        this.f(string);
    }

    @Override
    public void func_70619_bc() {
        block17: {
            Object object;
            EntityPlayer entityPlayer;
            block16: {
                bg.h();
                this.l();
                this.n();
                UUID uUID = this.q();
                try {
                    if (uUID == null) {
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
                entityPlayer = this.field_70170_p.func_152378_a(uUID);
                try {
                    if (entityPlayer == null) {
                        this.func_70634_a(this.field_70165_t, 0.0, this.field_70161_v);
                        return;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
                this.b(entityPlayer);
                if (this.j()) {
                    object = this.o();
                    this.func_70634_a(object.field_72450_a, object.field_72448_b, object.field_72449_c);
                } else {
                    this.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u + 0.0, entityPlayer.field_70161_v);
                }
                object = this.D();
                try {
                    try {
                        if (object != bj_0.NULL || !entityPlayer.field_82175_bq) break block16;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bg.a(concurrentModificationException);
                    }
                    this.b(bj_0.ATTACK);
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
            }
            try {
                try {
                    if (object != bj_0.ATTACK || entityPlayer.field_82175_bq) break block17;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
                this.b(bj_0.NULL);
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
        }
    }

    void B() {
        block18: {
            int n;
            bg bg2;
            block20: {
                block19: {
                    try {
                        if (this.Y == -1) {
                            return;
                        }
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bg.a(concurrentModificationException);
                    }
                    try {
                        try {
                            try {
                                ++this.Y;
                                if (this.field_70170_p.field_72995_K || this.Y != 65) break block18;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bg.a(concurrentModificationException);
                            }
                            bg2 = this;
                            if (this.L() != 0) break block19;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bg.a(concurrentModificationException);
                        }
                        n = 1;
                        break block20;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bg.a(concurrentModificationException);
                    }
                }
                n = 0;
            }
            bg2.d(n);
        }
        try {
            if (this.Y < 100) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            if (this.D() != bj_0.STRIP) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            if (this.field_70170_p.field_72995_K) {
                this.p();
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        this.b(bj_0.NULL);
    }

    @SideOnly(value=Side.CLIENT)
    void p() {
        if (this.m()) {
            Minecraft minecraft = Minecraft.func_71410_x();
            minecraft.field_71474_y.field_74320_O = 0;
            minecraft.field_71460_t.func_175066_a(minecraft.func_175606_aa());
            bE.a(true);
        }
    }

    @Override
    public void b(bj_0 bj_02) {
        block11: {
            int n;
            block13: {
                block12: {
                    block10: {
                        try {
                            try {
                                try {
                                    if (this.field_70170_p.field_72995_K || bj_02 != bj_0.NULL) break block10;
                                }
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw bg.a(concurrentModificationException);
                                }
                                if (!this.j()) break block10;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bg.a(concurrentModificationException);
                            }
                            System.out.println("prevented a potential animation break");
                            return;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bg.a(concurrentModificationException);
                        }
                    }
                    try {
                        try {
                            if (bj_02 != bj_0.STRIP) break block11;
                            bg bg2 = this;
                            if (!this.field_70170_p.field_72995_K) break block12;
                        }
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bg.a(concurrentModificationException);
                        }
                        n = 5;
                        break block13;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bg.a(concurrentModificationException);
                    }
                }
                n = 0;
            }
            bg2.Y = n;
        }
        super.b(bj_02);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void d(EntityPlayer entityPlayer) {
        this.D.func_187227_b(G, (Object)ItemStack.field_190927_a);
        this.D.func_187227_b(T, (Object)ItemStack.field_190927_a);
        this.D.func_187227_b(Q, (Object)ItemStack.field_190927_a);
        this.D.func_187227_b(S, (Object)ItemStack.field_190927_a);
        Iterator iterator = entityPlayer.func_184193_aE().iterator();
        block12: while (iterator.hasNext()) {
            ItemStack itemStack = (ItemStack)iterator.next();
            try {
                if (itemStack.func_77973_b() instanceof ItemElytra) {
                    this.D.func_187227_b(T, (Object)itemStack);
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
            try {
                if (!(itemStack.func_77973_b() instanceof ItemArmor)) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
            ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
            try {
                switch (itemArmor.func_185083_B_()) {
                    case HEAD: {
                        this.D.func_187227_b(G, (Object)itemStack);
                        continue block12;
                    }
                    case CHEST: {
                        this.D.func_187227_b(T, (Object)itemStack);
                        continue block12;
                    }
                    case LEGS: {
                        this.D.func_187227_b(Q, (Object)itemStack);
                        continue block12;
                    }
                    case FEET: {
                        this.D.func_187227_b(S, (Object)itemStack);
                        continue block12;
                    }
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
        }
        return;
    }

    public UUID q() {
        try {
            if (((Optional)this.D.func_187225_a(aa)).isPresent()) {
                return (UUID)((Optional)this.D.func_187225_a(aa)).get();
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        return null;
    }

    @Nullable
    public EntityPlayer w() {
        UUID uUID = this.q();
        try {
            if (uUID == null) {
                return null;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        return this.field_70170_p.func_152378_a(uUID);
    }

    public void a(Optional<UUID> optional) {
        this.D.func_187227_b(aa, optional);
    }

    public void u() {
    }

    public void A() {
    }

    /*
     * Exception decompiling
     */
    public static void h() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    static void f() {
        ArrayList<UUID> arrayList = new ArrayList<UUID>();
        for (Map.Entry<UUID, bg> object : W.entrySet()) {
            try {
                if (!object.getValue().field_70128_L) continue;
                arrayList.add(object.getKey());
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw bg.a(concurrentModificationException);
            }
        }
        for (UUID uUID : arrayList) {
            W.remove(uUID);
        }
    }

    protected boolean d(UUID uUID) {
        boolean bl2;
        try {
            if (uUID == null) {
                return false;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        bg bg2 = bg.e(uUID);
        try {
            bl2 = bg2 != null;
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        return bl2;
    }

    @Override
    public void a(String string, UUID uUID) {
        try {
            if (this.a(string)) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        try {
            if (!((Optional)this.D.func_187225_a(aa)).isPresent()) {
                return;
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw bg.a(concurrentModificationException);
        }
        at_0.a.sendToServer((IMessage)new cF(string, uUID, (UUID)((Optional)this.D.func_187225_a(aa)).get(), this.ai));
        this.ai = true;
    }

    @Override
    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        super.func_70014_b(nBTTagCompound);
        nBTTagCompound.func_74778_a("owner", ((UUID)((Optional)this.D.func_187225_a(aa)).get()).toString());
    }

    @Override
    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        super.func_70037_a(nBTTagCompound);
        this.D.func_187227_b(aa, (Object)Optional.of((Object)UUID.fromString(nBTTagCompound.func_74779_i("owner"))));
        X.add(this);
    }

    @Override
    public void a(SoundEvent soundEvent, float f2, float f3) {
        block3: {
            Vec3d vec3d;
            block2: {
                vec3d = this.t();
                try {
                    if (!this.field_70170_p.field_72995_K) break block2;
                    this.field_70170_p.func_184134_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, soundEvent, SoundCategory.NEUTRAL, f2, f3, false);
                    break block3;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw bg.a(concurrentModificationException);
                }
            }
            this.field_70170_p.func_184133_a(null, new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c), soundEvent, SoundCategory.PLAYERS, f2, f3);
        }
    }

    @Override
    public void a(SoundEvent soundEvent) {
        this.a(soundEvent, 1.0f, 1.0f);
    }

    public void a(SoundEvent[] soundEventArray) {
        this.a(soundEventArray[this.func_70681_au().nextInt(soundEventArray.length)], 1.0f, 1.0f);
    }

    @Override
    public void a(SoundEvent soundEvent, float f2) {
        this.a(soundEvent, f2, 1.0f);
    }

    @Override
    protected void t() {
    }

    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }
}

