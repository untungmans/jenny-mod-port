/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.world.World
 *  net.minecraftforge.items.ItemStackHandler
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.world.World;
import net.minecraftforge.items.ItemStackHandler;

/*
 * Renamed from com.schnurritv.sexmod.cc
 */
public abstract class cc_0
extends bi
implements IInventory {
    public static final DataParameter<Boolean> H = EntityDataManager.func_187226_a(bi.class, (DataSerializer)DataSerializers.field_187198_h).func_187156_b().func_187161_a(111);
    public ItemStackHandler G = new ItemStackHandler(27);

    protected cc_0(World world) {
        super(world);
    }

    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.D.func_187214_a(H, (Object)false);
    }

    public int func_70302_i_() {
        return 27;
    }

    public boolean func_191420_l() {
        return false;
    }

    public ItemStack func_70301_a(int n) {
        try {
            if (n >= this.G.getSlots()) {
                return ItemStack.field_190927_a;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cc_0.a(runtimeException);
        }
        return this.G.getStackInSlot(n);
    }

    public ItemStack func_70298_a(int n, int n2) {
        return this.G.extractItem(n, n2, false);
    }

    public ItemStack func_70304_b(int n) {
        return this.G.extractItem(n, this.G.getStackInSlot(n).func_190916_E(), false);
    }

    public void func_70299_a(int n, ItemStack itemStack) {
        this.G.setStackInSlot(n, itemStack);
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

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

