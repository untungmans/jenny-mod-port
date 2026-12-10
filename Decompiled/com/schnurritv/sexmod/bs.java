/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.ItemStackHandler
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.N;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b9;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.cY;
import com.schnurritv.sexmod.f;
import com.schnurritv.sexmod.w;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public abstract class bs
extends bi {
    public int L = 1;
    public int M;
    public int R = 0;
    public int I;
    public Vec3d O = Vec3d.field_186680_a;
    public boolean P;
    public ItemStackHandler H = new ItemStackHandler(7);
    public static final DataParameter<ItemStack> K = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(117);
    public static final DataParameter<ItemStack> N = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(116);
    public static final DataParameter<ItemStack> G = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(115);
    public static final DataParameter<ItemStack> T = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(114);
    public static final DataParameter<ItemStack> Q = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(113);
    public static final DataParameter<ItemStack> S = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187196_f).func_187156_b().func_187161_a(112);
    public static final DataParameter<Integer> J = EntityDataManager.func_187226_a(bs.class, (DataSerializer)DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);

    protected bs(World world) {
        super(world);
        if (this.H.getStackInSlot(0) == ItemStack.field_190927_a) {
            this.H.setStackInSlot(0, new ItemStack(Items.field_151040_l));
        }
        try {
            if (this.H.getStackInSlot(1) == ItemStack.field_190927_a) {
                this.H.setStackInSlot(1, new ItemStack((Item)Items.field_151031_f));
            }
        }
        catch (RuntimeException runtimeException) {
            throw bs.b(runtimeException);
        }
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.D.func_187214_a(J, (Object)0);
        this.D.func_187214_a(K, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(N, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(G, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(T, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(Q, (Object)ItemStack.field_190927_a);
        this.D.func_187214_a(S, (Object)ItemStack.field_190927_a);
    }

    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new w(this));
    }

    public void d() {
    }

    @Override
    public void func_70619_bc() {
        block14: {
            block12: {
                int n;
                block13: {
                    try {
                        try {
                            try {
                                super.func_70619_bc();
                                if (this.field_70173_aa % 80 != 0 || this.func_110143_aJ() == this.func_110138_aP()) break block12;
                            }
                            catch (RuntimeException runtimeException) {
                                throw bs.b(runtimeException);
                            }
                            if (this.O()) break block13;
                        }
                        catch (RuntimeException runtimeException) {
                            throw bs.b(runtimeException);
                        }
                        this.func_70691_i(1.0f);
                        break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bs.b(runtimeException);
                    }
                }
                List list = this.field_70170_p.func_72872_a(EntityMob.class, new AxisAlignedBB(new BlockPos(this.field_70165_t - 7.0, this.field_70163_u - 1.0, this.field_70161_v - 7.0), new BlockPos(this.field_70165_t + 7.0, this.field_70163_u + 1.0, this.field_70161_v + 7.0)));
                try {
                    n = list.isEmpty() ? 4 : 1;
                }
                catch (RuntimeException runtimeException) {
                    throw bs.b(runtimeException);
                }
                int n2 = n;
                this.func_70691_i(n2);
                ((WorldServer)this.field_70170_p).func_180505_a(EnumParticleTypes.HEART, false, this.field_70165_t, this.field_70163_u + 1.0 + com.schnurritv.sexmod.f.a.nextDouble(), this.field_70161_v, n2, 1.0, 1.0, 1.0, com.schnurritv.sexmod.f.a.nextGaussian(), new int[0]);
            }
            try {
                try {
                    if (!this.P || this.O()) break block14;
                }
                catch (RuntimeException runtimeException) {
                    throw bs.b(runtimeException);
                }
                this.P = false;
            }
            catch (RuntimeException runtimeException) {
                throw bs.b(runtimeException);
            }
        }
        this.D.func_187227_b(field_184621_as, (Object)Byte.valueOf("1"));
        this.D.func_187227_b(K, (Object)this.H.getStackInSlot(0));
        this.D.func_187227_b(N, (Object)this.H.getStackInSlot(1));
        this.D.func_187227_b(G, (Object)this.H.getStackInSlot(2));
        this.D.func_187227_b(T, (Object)this.H.getStackInSlot(3));
        this.D.func_187227_b(Q, (Object)this.H.getStackInSlot(4));
        this.D.func_187227_b(S, (Object)this.H.getStackInSlot(5));
    }

    @Override
    @SideOnly(value=Side.CLIENT)
    public void a(String string, UUID uUID) {
        block12: {
            block13: {
                block11: {
                    try {
                        if (!"action.names.followme".equals(string)) break block11;
                        this.a("master", uUID.toString());
                        break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bs.b(runtimeException);
                    }
                }
                try {
                    if (!"action.names.stopfollowme".equals(string)) break block13;
                    this.m();
                    break block12;
                }
                catch (RuntimeException runtimeException) {
                    throw bs.b(runtimeException);
                }
            }
            if ("action.names.equipment".equals(string)) {
                EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
                at_0.a.sendToServer((IMessage)new cY(this.A(), entityPlayerSP.getPersistentID()));
            } else {
                block14: {
                    try {
                        if (!"action.names.gohome".equals(string)) break block14;
                        this.m();
                        at_0.a.sendToServer((IMessage)new N(this.A()));
                        break block12;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bs.b(runtimeException);
                    }
                }
                try {
                    if ("action.names.setnewhome".equals(string)) {
                        this.d();
                        at_0.a.sendToServer((IMessage)new b9(this.A(), new Vec3d((Vec3i)this.func_180425_c())));
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bs.b(runtimeException);
                }
            }
        }
    }

    @Override
    public void func_70014_b(NBTTagCompound nBTTagCompound) {
        nBTTagCompound.func_74782_a("inventory", (NBTBase)this.H.serializeNBT());
        super.func_70014_b(nBTTagCompound);
    }

    @Override
    public void func_70037_a(NBTTagCompound nBTTagCompound) {
        super.func_70037_a(nBTTagCompound);
        this.H.deserializeNBT(nBTTagCompound.func_74775_l("inventory"));
    }

    public boolean hasCapability(Capability<?> capability, EnumFacing enumFacing) {
        boolean bl2;
        block5: {
            block4: {
                try {
                    try {
                        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && !super.hasCapability(capability, enumFacing)) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw bs.b(runtimeException);
                    }
                    bl2 = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw bs.b(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public <T> T getCapability(Capability<T> capability, EnumFacing enumFacing) {
        Object object;
        try {
            object = capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? this.H : super.getCapability(capability, enumFacing);
        }
        catch (RuntimeException runtimeException) {
            throw bs.b(runtimeException);
        }
        return (T)object;
    }

    private static RuntimeException b(RuntimeException runtimeException) {
        return runtimeException;
    }
}

