/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  com.schnurritv.sexmod.n$a
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.google.common.base.Optional;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.n;
import com.schnurritv.sexmod.n_0;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/*
 * Renamed from com.schnurritv.sexmod.n
 */
public class n_0
extends Entity {
    public static final int i = 15;
    private static final DataParameter<Integer> b = EntityDataManager.func_187226_a(n_0.class, (DataSerializer)DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);
    private static final DataParameter<Optional<UUID>> c = EntityDataManager.func_187226_a(n_0.class, (DataSerializer)DataSerializers.field_187203_m).func_187156_b().func_187161_a(110);
    private boolean n;
    private int f;
    private int k;
    public int d;
    private int m;
    private int a;
    private float o;
    public Entity h;
    private a_0 e = n.a.FLYING;
    private int j;
    private int g;
    public static c9 l = null;

    public n_0(World world, c9 c92, double d2) {
        super(world);
        this.a(c92);
        this.a(d2);
    }

    public n_0(World world) {
        super(world);
    }

    private void a(c9 c92) {
        this.func_70105_a(0.25f, 0.25f);
        this.field_70158_ak = true;
        c92.W = this;
    }

    protected void func_70088_a() {
        this.func_184212_Q().func_187214_a(b, (Object)0);
        this.func_184212_Q().func_187214_a(c, (Object)Optional.of((Object)l.A()));
    }

    public AxisAlignedBB func_184177_bl() {
        return this.func_174813_aQ().func_186662_g(10.0);
    }

    c9 g() {
        Optional optional = (Optional)this.field_70180_af.func_187225_a(c);
        try {
            if (!optional.isPresent()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        bi bi2 = bi.d((UUID)optional.get());
        try {
            if (bi2 == null) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        try {
            if (!(bi2 instanceof c9)) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        return (c9)bi2;
    }

    c9 c() {
        Optional optional = (Optional)this.field_70180_af.func_187225_a(c);
        try {
            if (!optional.isPresent()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        bi bi2 = bi.f((UUID)optional.get());
        try {
            if (!(bi2 instanceof c9)) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        return (c9)bi2;
    }

    public void b(int n2) {
        this.g = n2;
    }

    public void a(int n2) {
        this.j = n2;
    }

    public void func_70030_z() {
        block9: {
            try {
                super.func_70030_z();
                if (this.field_70170_p.field_72995_K) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
            try {
                try {
                    try {
                        if (this.h == null && !this.field_70122_E) break block9;
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                    if (this.d != 0) break block9;
                }
                catch (RuntimeException runtimeException) {
                    throw n_0.a(runtimeException);
                }
                System.out.println("get it back owo");
                this.g().q();
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
        }
    }

    public void a(double d2) {
        c9 c92 = this.g();
        try {
            if (c92 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        BlockPos blockPos = c92.at;
        float f2 = (float)Math.sqrt(c92.func_174791_d().func_186679_c((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p()));
        float f3 = -22.5f + 45.0f * (f2 / 7.0f);
        float f4 = c92.d().floatValue();
        float f5 = MathHelper.func_76134_b((float)(-f4 * ((float)Math.PI / 180) - (float)Math.PI));
        float f6 = MathHelper.func_76126_a((float)(-f4 * ((float)Math.PI / 180) - (float)Math.PI));
        float f7 = -MathHelper.func_76134_b((float)(-f3 * ((float)Math.PI / 180)));
        float f8 = MathHelper.func_76126_a((float)(-f3 * ((float)Math.PI / 180)));
        double d3 = c92.field_70169_q + (c92.field_70165_t - c92.field_70169_q) - (double)f6 * 0.3;
        double d4 = c92.field_70167_r + (c92.field_70163_u - c92.field_70167_r) + (double)c92.func_70047_e();
        double d5 = c92.field_70166_s + (c92.field_70161_v - c92.field_70166_s) - (double)f5 * 0.3;
        this.func_70012_b(d3, d4, d5, f4, f3);
        this.field_70159_w = d2 * (double)(-f6);
        this.field_70181_x = d2 * (double)MathHelper.func_76131_a((float)(-(f8 / f7)), (float)-5.0f, (float)5.0f);
        this.field_70179_y = d2 * (double)(-f5);
        float f9 = MathHelper.func_76133_a((double)(this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y));
        this.field_70159_w *= 0.6 / (double)f9 + 0.5 + this.field_70146_Z.nextGaussian() * 0.0045;
        this.field_70181_x *= 0.6 / (double)f9 + 0.5 + this.field_70146_Z.nextGaussian() * 0.0045;
        this.field_70179_y *= 0.6 / (double)f9 + 0.5 + this.field_70146_Z.nextGaussian() * 0.0045;
        float f10 = MathHelper.func_76133_a((double)(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y));
        this.field_70177_z = (float)(MathHelper.func_181159_b((double)this.field_70159_w, (double)this.field_70179_y) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b((double)this.field_70181_x, (double)f10) * 57.29577951308232);
        this.field_70126_B = this.field_70177_z;
        this.field_70127_C = this.field_70125_A;
    }

    public void func_184206_a(DataParameter<?> dataParameter) {
        if (b.equals(dataParameter)) {
            Entity entity;
            int n2 = (Integer)this.func_184212_Q().func_187225_a(b);
            try {
                n_0 n_02 = this;
                entity = n2 > 0 ? this.field_70170_p.func_73045_a(n2 - 1) : null;
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
            n_02.h = entity;
        }
        super.func_184206_a(dataParameter);
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_70112_a(double d2) {
        boolean bl2;
        double d3 = 64.0;
        try {
            bl2 = d2 < 4096.0;
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        return bl2;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_180426_a(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
    }

    public void func_70071_h_() {
        block43: {
            double d2;
            IBlockState iBlockState;
            block48: {
                BlockPos blockPos;
                float f2;
                block49: {
                    block50: {
                        block51: {
                            block45: {
                                block47: {
                                    block46: {
                                        block44: {
                                            block42: {
                                                try {
                                                    super.func_70071_h_();
                                                    if (this.g() != null) break block42;
                                                    this.func_70106_y();
                                                    break block43;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw n_0.a(runtimeException);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (!this.field_70170_p.field_72995_K && this.f()) break block43;
                                                        }
                                                        catch (RuntimeException runtimeException) {
                                                            throw n_0.a(runtimeException);
                                                        }
                                                        if (!this.n) break block44;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw n_0.a(runtimeException);
                                                    }
                                                    ++this.f;
                                                    if (this.f < 1200) break block44;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw n_0.a(runtimeException);
                                                }
                                                this.func_70106_y();
                                                return;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw n_0.a(runtimeException);
                                            }
                                        }
                                        f2 = 0.0f;
                                        blockPos = new BlockPos((Entity)this);
                                        iBlockState = this.field_70170_p.func_180495_p(blockPos);
                                        if (iBlockState.func_185904_a() == Material.field_151586_h) {
                                            f2 = BlockLiquid.func_190973_f((IBlockState)iBlockState, (IBlockAccess)this.field_70170_p, (BlockPos)blockPos);
                                        }
                                        try {
                                            try {
                                                if (this.e != n.a.FLYING) break block45;
                                                if (this.h == null) break block46;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw n_0.a(runtimeException);
                                            }
                                            this.field_70159_w = 0.0;
                                            this.field_70181_x = 0.0;
                                            this.field_70179_y = 0.0;
                                            this.e = n.a.HOOKED_IN_ENTITY;
                                            return;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw n_0.a(runtimeException);
                                        }
                                    }
                                    try {
                                        if (f2 > 0.0f) {
                                            this.field_70159_w *= 0.3;
                                            this.field_70181_x *= 0.2;
                                            this.field_70179_y *= 0.3;
                                            this.e = n.a.BOBBING;
                                            return;
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                    try {
                                        if (!this.field_70170_p.field_72995_K) {
                                            this.a();
                                        }
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                    try {
                                        try {
                                            try {
                                                if (this.n || this.field_70122_E) break block47;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw n_0.a(runtimeException);
                                            }
                                            if (this.field_70123_F) break block47;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw n_0.a(runtimeException);
                                        }
                                        ++this.k;
                                        break block48;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                }
                                this.k = 0;
                                this.field_70159_w = 0.0;
                                this.field_70181_x = 0.0;
                                this.field_70179_y = 0.0;
                                break block48;
                            }
                            try {
                                try {
                                    try {
                                        if (this.e != n.a.HOOKED_IN_ENTITY) break block49;
                                        if (this.h == null) break block50;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                    if (!this.h.field_70128_L) break block51;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw n_0.a(runtimeException);
                                }
                                this.h = null;
                                this.e = n.a.FLYING;
                                break block50;
                            }
                            catch (RuntimeException runtimeException) {
                                throw n_0.a(runtimeException);
                            }
                        }
                        this.field_70165_t = this.h.field_70165_t;
                        double d3 = this.h.field_70131_O;
                        this.field_70163_u = this.h.func_174813_aQ().field_72338_b + d3 * 0.8;
                        this.field_70161_v = this.h.field_70161_v;
                        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                    }
                    return;
                }
                if (this.e == n.a.BOBBING) {
                    this.field_70159_w *= 0.9;
                    this.field_70179_y *= 0.9;
                    d2 = this.field_70163_u + this.field_70181_x - (double)blockPos.func_177956_o() - (double)f2;
                    if (Math.abs(d2) < 0.01) {
                        d2 += Math.signum(d2) * 0.1;
                    }
                    try {
                        try {
                            this.field_70181_x -= d2 * (double)this.field_70146_Z.nextFloat() * 0.2;
                            if (this.field_70170_p.field_72995_K || !(f2 > 0.0f)) break block48;
                        }
                        catch (RuntimeException runtimeException) {
                            throw n_0.a(runtimeException);
                        }
                        this.a(blockPos);
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                }
            }
            try {
                if (iBlockState.func_185904_a() != Material.field_151586_h) {
                    this.field_70181_x -= 0.03;
                }
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.b();
            d2 = 0.92;
            this.field_70159_w *= 0.92;
            this.field_70181_x *= 0.92;
            this.field_70179_y *= 0.92;
            this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        }
    }

    private boolean f() {
        return false;
    }

    private void b() {
        float f2 = MathHelper.func_76133_a((double)(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y));
        this.field_70177_z = (float)(MathHelper.func_181159_b((double)this.field_70159_w, (double)this.field_70179_y) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b((double)this.field_70181_x, (double)f2) * 57.29577951308232);
        try {
            while (this.field_70125_A - this.field_70127_C < -180.0f) {
                this.field_70127_C -= 360.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        try {
            while (this.field_70125_A - this.field_70127_C >= 180.0f) {
                this.field_70127_C += 360.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        try {
            while (this.field_70177_z - this.field_70126_B < -180.0f) {
                this.field_70126_B -= 360.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        try {
            while (this.field_70177_z - this.field_70126_B >= 180.0f) {
                this.field_70126_B += 360.0f;
            }
        }
        catch (RuntimeException runtimeException) {
            throw n_0.a(runtimeException);
        }
        this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
        this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
    }

    private void a() {
        block16: {
            block17: {
                Vec3d vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                Vec3d vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
                RayTraceResult rayTraceResult = this.field_70170_p.func_147447_a(vec3d, vec3d2, false, true, false);
                vec3d = new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                vec3d2 = new Vec3d(this.field_70165_t + this.field_70159_w, this.field_70163_u + this.field_70181_x, this.field_70161_v + this.field_70179_y);
                if (rayTraceResult != null) {
                    vec3d2 = new Vec3d(rayTraceResult.field_72307_f.field_72450_a, rayTraceResult.field_72307_f.field_72448_b, rayTraceResult.field_72307_f.field_72449_c);
                }
                Entity entity = null;
                List list = this.field_70170_p.func_72839_b((Entity)this, this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0));
                double d2 = 0.0;
                for (Entity entity2 : list) {
                    AxisAlignedBB axisAlignedBB;
                    RayTraceResult rayTraceResult2;
                    block15: {
                        try {
                            try {
                                if (!this.a(entity2)) continue;
                                if (entity2 != this.g()) break block15;
                            }
                            catch (RuntimeException runtimeException) {
                                throw n_0.a(runtimeException);
                            }
                            if (this.k < 5) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw n_0.a(runtimeException);
                        }
                    }
                    if ((rayTraceResult2 = (axisAlignedBB = entity2.func_174813_aQ().func_186662_g((double)0.3f)).func_72327_a(vec3d, vec3d2)) == null) continue;
                    double d3 = vec3d.func_72436_e(rayTraceResult2.field_72307_f);
                    try {
                        if (!(d3 < d2) && d2 != 0.0) continue;
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                    entity = entity2;
                    d2 = d3;
                }
                if (entity != null) {
                    rayTraceResult = new RayTraceResult(entity);
                }
                try {
                    try {
                        try {
                            if (rayTraceResult == null || rayTraceResult.field_72313_a == RayTraceResult.Type.MISS) break block16;
                        }
                        catch (RuntimeException runtimeException) {
                            throw n_0.a(runtimeException);
                        }
                        if (rayTraceResult.field_72313_a != RayTraceResult.Type.ENTITY) break block17;
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                    this.h = rayTraceResult.field_72308_g;
                    this.e();
                    break block16;
                }
                catch (RuntimeException runtimeException) {
                    throw n_0.a(runtimeException);
                }
            }
            this.n = true;
        }
    }

    private void e() {
        this.func_184212_Q().func_187227_b(b, (Object)(this.h.func_145782_y() + 1));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(BlockPos blockPos) {
        int n2;
        WorldServer worldServer;
        block34: {
            block35: {
                double d2;
                double d3;
                double d4;
                float f2;
                float f3;
                block36: {
                    block32: {
                        block33: {
                            block31: {
                                BlockPos blockPos2;
                                block30: {
                                    worldServer = (WorldServer)this.field_70170_p;
                                    n2 = 1;
                                    blockPos2 = blockPos.func_177984_a();
                                    try {
                                        try {
                                            if (!(this.field_70146_Z.nextFloat() < 0.25f) || !this.field_70170_p.func_175727_C(blockPos2)) break block30;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw n_0.a(runtimeException);
                                        }
                                        ++n2;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                }
                                try {
                                    try {
                                        if (!(this.field_70146_Z.nextFloat() < 0.5f) || this.field_70170_p.func_175678_i(blockPos2)) break block31;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw n_0.a(runtimeException);
                                    }
                                    --n2;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw n_0.a(runtimeException);
                                }
                            }
                            try {
                                try {
                                    if (this.d <= 0) break block32;
                                    --this.d;
                                    if (this.d > 0) break block33;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw n_0.a(runtimeException);
                                }
                                this.m = 0;
                                this.a = 0;
                                return;
                            }
                            catch (RuntimeException runtimeException) {
                                throw n_0.a(runtimeException);
                            }
                        }
                        this.field_70181_x -= 0.2 * (double)this.field_70146_Z.nextFloat() * (double)this.field_70146_Z.nextFloat();
                        return;
                    }
                    try {
                        if (this.a <= 0) break block34;
                        this.a -= n2;
                        if (this.a <= 0) break block35;
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                    this.o = (float)((double)this.o + this.field_70146_Z.nextGaussian() * 4.0);
                    float f4 = this.o * ((float)Math.PI / 180);
                    f3 = MathHelper.func_76126_a((float)f4);
                    f2 = MathHelper.func_76134_b((float)f4);
                    d4 = this.field_70165_t + (double)(f3 * (float)this.a * 0.1f);
                    d3 = (float)MathHelper.func_76128_c((double)this.func_174813_aQ().field_72338_b) + 1.0f;
                    d2 = this.field_70161_v + (double)(f2 * (float)this.a * 0.1f);
                    IBlockState iBlockState = worldServer.func_180495_p(new BlockPos(d4, d3 - 1.0, d2));
                    try {
                        try {
                            if (iBlockState.func_185904_a() != Material.field_151586_h) return;
                            if (!(this.field_70146_Z.nextFloat() < 0.15f)) break block36;
                        }
                        catch (RuntimeException runtimeException) {
                            throw n_0.a(runtimeException);
                        }
                        worldServer.func_175739_a(EnumParticleTypes.WATER_BUBBLE, d4, d3 - (double)0.1f, d2, 1, (double)f3, 0.1, (double)f2, 0.0, new int[0]);
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                }
                float f5 = f3 * 0.04f;
                float f6 = f2 * 0.04f;
                worldServer.func_175739_a(EnumParticleTypes.WATER_WAKE, d4, d3, d2, 0, (double)f6, 0.01, (double)(-f5), 1.0, new int[0]);
                worldServer.func_175739_a(EnumParticleTypes.WATER_WAKE, d4, d3, d2, 0, (double)(-f6), 0.01, (double)f5, 1.0, new int[0]);
                return;
            }
            this.field_70181_x = -0.4f * MathHelper.func_151240_a((Random)this.field_70146_Z, (float)0.6f, (float)1.0f);
            this.func_184185_a(SoundEvents.field_187609_F, 0.25f, 1.0f + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.4f);
            double d5 = this.func_174813_aQ().field_72338_b + 0.5;
            worldServer.func_175739_a(EnumParticleTypes.WATER_BUBBLE, this.field_70165_t, d5, this.field_70161_v, (int)(1.0f + this.field_70130_N * 20.0f), (double)this.field_70130_N, 0.0, (double)this.field_70130_N, (double)0.2f, new int[0]);
            worldServer.func_175739_a(EnumParticleTypes.WATER_WAKE, this.field_70165_t, d5, this.field_70161_v, (int)(1.0f + this.field_70130_N * 20.0f), (double)this.field_70130_N, 0.0, (double)this.field_70130_N, (double)0.2f, new int[0]);
            this.d = MathHelper.func_76136_a((Random)this.field_70146_Z, (int)20, (int)40);
            return;
        }
        if (this.m > 0) {
            this.m -= n2;
            float f7 = 0.15f;
            if (this.m < 20) {
                f7 = (float)((double)f7 + (double)(20 - this.m) * 0.05);
            } else if (this.m < 40) {
                f7 = (float)((double)f7 + (double)(40 - this.m) * 0.02);
            } else if (this.m < 60) {
                f7 = (float)((double)f7 + (double)(60 - this.m) * 0.01);
            }
            if (this.field_70146_Z.nextFloat() < f7) {
                float f8 = MathHelper.func_151240_a((Random)this.field_70146_Z, (float)0.0f, (float)360.0f) * ((float)Math.PI / 180);
                float f9 = MathHelper.func_151240_a((Random)this.field_70146_Z, (float)25.0f, (float)60.0f);
                double d6 = this.field_70165_t + (double)(MathHelper.func_76126_a((float)f8) * f9 * 0.1f);
                double d7 = (float)MathHelper.func_76128_c((double)this.func_174813_aQ().field_72338_b) + 1.0f;
                double d8 = this.field_70161_v + (double)(MathHelper.func_76134_b((float)f8) * f9 * 0.1f);
                IBlockState iBlockState = worldServer.func_180495_p(new BlockPos((int)d6, (int)d7 - 1, (int)d8));
                try {
                    if (iBlockState.func_185904_a() == Material.field_151586_h) {
                        worldServer.func_175739_a(EnumParticleTypes.WATER_SPLASH, d6, d7, d8, 2 + this.field_70146_Z.nextInt(2), (double)0.1f, 0.0, (double)0.1f, 0.0, new int[0]);
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw n_0.a(runtimeException);
                }
            }
            try {
                if (this.m > 0) return;
                this.o = MathHelper.func_151240_a((Random)this.field_70146_Z, (float)0.0f, (float)360.0f);
                this.a = MathHelper.func_76136_a((Random)this.field_70146_Z, (int)20, (int)80);
                return;
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
        }
        this.m = MathHelper.func_76136_a((Random)this.field_70146_Z, (int)100, (int)600);
        this.m -= this.g * 20 * 5;
    }

    protected boolean a(Entity entity) {
        boolean bl2;
        block5: {
            block4: {
                try {
                    try {
                        if (!entity.func_70067_L() && !(entity instanceof EntityItem)) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw n_0.a(runtimeException);
                    }
                    bl2 = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw n_0.a(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public void func_70014_b(NBTTagCompound nBTTagCompound) {
    }

    public void func_70037_a(NBTTagCompound nBTTagCompound) {
    }

    public int d() {
        block11: {
            int n2;
            Object var2_2;
            int n3;
            block15: {
                block12: {
                    int n4;
                    block14: {
                        block13: {
                            try {
                                if (this.field_70170_p.field_72995_K || this.g() == null) break block11;
                            }
                            catch (RuntimeException runtimeException) {
                                throw n_0.a(runtimeException);
                            }
                            n3 = 0;
                            var2_2 = null;
                            try {
                                try {
                                    if (this.h == null) break block12;
                                    this.h();
                                    this.field_70170_p.func_72960_a((Entity)this, (byte)31);
                                    if (!(this.h instanceof EntityItem)) break block13;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw n_0.a(runtimeException);
                                }
                                n4 = 3;
                                break block14;
                            }
                            catch (RuntimeException runtimeException) {
                                throw n_0.a(runtimeException);
                            }
                        }
                        n4 = 5;
                    }
                    n3 = n4;
                    break block15;
                }
                if (this.d > 0) {
                    LootContext.Builder builder = new LootContext.Builder((WorldServer)this.field_70170_p);
                    List list = this.field_70170_p.func_184146_ak().func_186521_a(LootTableList.field_186387_al).func_186462_a(this.field_70146_Z, builder.func_186471_a());
                    for (ItemStack itemStack : list) {
                        c9 c92 = this.g();
                        c92.b(itemStack);
                    }
                    this.d = 9999;
                    n3 = 1;
                }
            }
            if (this.n) {
                n3 = 2;
            }
            try {
                n2 = var2_2 == null ? n3 : var2_2.getRodDamage();
            }
            catch (RuntimeException runtimeException) {
                throw n_0.a(runtimeException);
            }
            return n2;
        }
        return 0;
    }

    protected void h() {
        c9 c92 = this.g();
        if (c92 != null) {
            double d2 = c92.field_70165_t - this.field_70165_t;
            double d3 = c92.field_70163_u - this.field_70163_u;
            double d4 = c92.field_70161_v - this.field_70161_v;
            double d5 = 0.1;
            this.h.field_70159_w += d2 * 0.1;
            this.h.field_70181_x += d3 * 0.1;
            this.h.field_70179_y += d4 * 0.1;
        }
    }

    protected boolean func_70041_e_() {
        return false;
    }

    public void func_70020_e(NBTTagCompound nBTTagCompound) {
    }

    public NBTTagCompound func_189511_e(NBTTagCompound nBTTagCompound) {
        return null;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

