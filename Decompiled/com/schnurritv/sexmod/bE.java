/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.MovementInput
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.client.event.InputUpdateEvent
 *  net.minecraftforge.client.event.MouseEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.aT;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovementInput;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class bE {
    private static boolean a = true;
    public static boolean b = false;
    public static boolean c = false;

    @SubscribeEvent
    public void a(InputUpdateEvent inputUpdateEvent) {
        block13: {
            MovementInput movementInput = inputUpdateEvent.getMovementInput();
            try {
                b = movementInput.field_78899_d;
                c = movementInput.field_78901_c;
                if (a) {
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bE.a(runtimeException);
            }
            try {
                if (movementInput.field_78901_c) {
                    bg.j();
                }
            }
            catch (RuntimeException runtimeException) {
                throw bE.a(runtimeException);
            }
            try {
                if (movementInput.field_78899_d) {
                    bi.h(Minecraft.func_71410_x().field_71439_g.getPersistentID());
                }
            }
            catch (RuntimeException runtimeException) {
                throw bE.a(runtimeException);
            }
            try {
                try {
                    if (!movementInput.field_78901_c || !(aT.e >= 1.0)) break block13;
                }
                catch (RuntimeException runtimeException) {
                    throw bE.a(runtimeException);
                }
                bi.c(Minecraft.func_71410_x().field_71439_g.getPersistentID());
            }
            catch (RuntimeException runtimeException) {
                throw bE.a(runtimeException);
            }
        }
        movementInput.field_187256_d = false;
        movementInput.field_187255_c = false;
        movementInput.field_187257_e = false;
        movementInput.field_187258_f = false;
        movementInput.field_78899_d = false;
        movementInput.field_78901_c = false;
        movementInput.field_192832_b = 0.0f;
        movementInput.field_78902_a = 0.0f;
        Minecraft.func_71410_x().field_71439_g.func_70016_h(0.0, 0.0, 0.0);
    }

    public static boolean b() {
        return a;
    }

    public static void a(boolean bl2) {
        try {
            a = bl2;
            if (!bl2) {
                bE.a();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bE.a(runtimeException);
        }
    }

    @SideOnly(value=Side.CLIENT)
    static void a() {
        EntityPlayerSP entityPlayerSP = Minecraft.func_71410_x().field_71439_g;
        try {
            if (!bg.e((EntityPlayer)entityPlayerSP)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bE.a(runtimeException);
        }
        entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString("Jump to get out of the animation"), true);
    }

    @SubscribeEvent
    public void a(MouseEvent mouseEvent) {
        block4: {
            try {
                try {
                    if (a || !mouseEvent.isButtonstate()) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw bE.a(runtimeException);
                }
                mouseEvent.setCanceled(true);
            }
            catch (RuntimeException runtimeException) {
                throw bE.a(runtimeException);
            }
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

