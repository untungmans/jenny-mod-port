/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.x_0;
import javax.swing.JFrame;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class cE
extends JFrame {
    public boolean a = false;

    @SubscribeEvent
    public void a(TickEvent.ClientTickEvent clientTickEvent) {
        try {
            if (this.a) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw cE.a(runtimeException);
        }
        this.a = true;
        x_0.a();
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

