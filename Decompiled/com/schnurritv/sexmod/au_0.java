/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItemFrame
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.ab_0;
import com.schnurritv.sexmod.e_0;
import com.schnurritv.sexmod.f;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/*
 * Renamed from com.schnurritv.sexmod.au
 */
public class au_0
extends ab_0 {
    public au_0(String string) {
        super(string);
    }

    @Override
    public boolean func_180709_b(World world, Random random, BlockPos blockPos) {
        try {
            this.a(world, blockPos);
            if (f.a.nextInt(5) != 0) {
                return true;
            }
        }
        catch (RuntimeException runtimeException) {
            throw au_0.a(runtimeException);
        }
        EntityItemFrame entityItemFrame = new EntityItemFrame(world, blockPos.func_177982_a(2, 2, 6), EnumFacing.EAST);
        ItemStack itemStack = e_0.a(world, blockPos.func_177958_n(), blockPos.func_177952_p(), (byte)0, false, false);
        world.func_72838_d((Entity)entityItemFrame);
        entityItemFrame.func_82334_a(itemStack);
        return true;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

