/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ap {
    static final int a = 3;

    @SubscribeEvent
    public void a(BlockEvent.BreakEvent breakEvent) {
        Block block = breakEvent.getState().func_177230_c();
        try {
            if (block != Blocks.field_150324_C) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ap.a(runtimeException);
        }
        BlockPos blockPos = breakEvent.getPos();
        AxisAlignedBB axisAlignedBB = new AxisAlignedBB((double)(blockPos.func_177958_n() - 3), (double)(blockPos.func_177956_o() - 3), (double)(blockPos.func_177952_p() - 3), (double)(blockPos.func_177958_n() + 3), (double)(blockPos.func_177956_o() + 3), (double)(blockPos.func_177952_p() + 3));
        List list = breakEvent.getWorld().func_72872_a(bi.class, axisAlignedBB);
        boolean bl2 = false;
        for (bi bi2 : list) {
            try {
                if (bi2.field_70128_L || !((Boolean)bi2.func_184212_Q().func_187225_a(bi.z)).booleanValue()) continue;
            }
            catch (RuntimeException runtimeException) {
                throw ap.a(runtimeException);
            }
            bl2 = true;
            break;
        }
        try {
            if (!bl2) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ap.a(runtimeException);
        }
        breakEvent.getPlayer().func_146105_b((ITextComponent)new TextComponentString("this bed is currently used by a girl.. pls don't disturb okay? ... you are kinda mean rn"), true);
        breakEvent.setCanceled(true);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

