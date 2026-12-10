/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.K;
import com.schnurritv.sexmod.R;
import com.schnurritv.sexmod.a5;
import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bk_0;
import com.schnurritv.sexmod.cR;
import com.schnurritv.sexmod.cw;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

/*
 * Renamed from com.schnurritv.sexmod.U
 */
public class u_0 {
    static final UUID a = UUID.fromString("b91e6484-8911-4def-ab04-9fa3452fca5f");
    static final UUID b = UUID.fromString("adf20149-2adc-4a9d-9af5-8e9aeda019d6");

    @SubscribeEvent
    public void a(PlayerEvent.PlayerLoggedInEvent playerLoggedInEvent) {
        Object object2;
        EntityPlayerMP entityPlayerMP;
        block19: {
            entityPlayerMP = playerLoggedInEvent.player.field_70170_p.func_73046_m().func_184103_al().func_177451_a(playerLoggedInEvent.player.getPersistentID());
            try {
                try {
                    entityPlayerMP.func_82142_c(false);
                    entityPlayerMP.func_189654_d(false);
                    entityPlayerMP.field_70145_X = false;
                    if (entityPlayerMP.field_71075_bZ.field_75098_d || !entityPlayerMP.field_71075_bZ.field_75100_b) break block19;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw u_0.a(concurrentModificationException);
                }
                entityPlayerMP.field_71075_bZ.field_75100_b = false;
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw u_0.a(concurrentModificationException);
            }
        }
        at_0.a.sendTo((IMessage)new a5(true), entityPlayerMP);
        for (Object object2 : entityPlayerMP.field_71071_by.field_70462_a) {
            try {
                try {
                    if (object2.func_77973_b() != K.i || !object2.func_77942_o()) continue;
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw u_0.a(concurrentModificationException);
                }
                object2.func_77978_p().func_186854_a("user", UUID.randomUUID());
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw u_0.a(concurrentModificationException);
            }
        }
        UUID uUID = bk_0.g(entityPlayerMP.getPersistentID());
        if (uUID != null) {
            object2 = bk_0.l(uUID);
            at_0.a.sendTo((IMessage)new aR((HashSet<BlockPos>)object2, true), entityPlayerMP);
        }
        bg.h();
        object2 = bg.e(playerLoggedInEvent.player.getPersistentID());
        World world = FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
        try {
            this.a(world, (EntityPlayer)entityPlayerMP, (bg)object2);
            if (object2 != null) {
                ((bi)object2).a(false);
                ((bg)object2).b(bj_0.NULL);
                R.a.a((bi)object2);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw u_0.a(concurrentModificationException);
        }
        UUID uUID2 = playerLoggedInEvent.player.getPersistentID();
        try {
            if (uUID2.equals(a)) {
                this.b(world, (EntityPlayer)entityPlayerMP, uUID2);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw u_0.a(concurrentModificationException);
        }
        try {
            if (uUID2.equals(b)) {
                this.a(world, (EntityPlayer)entityPlayerMP, uUID2);
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            throw u_0.a(concurrentModificationException);
        }
    }

    void b(World world, EntityPlayer entityPlayer, UUID uUID) {
        cR cR2 = new cR(world, uUID);
        cR2.func_189654_d(true);
        cR2.field_70145_X = true;
        cR2.field_70159_w = 0.0;
        cR2.field_70181_x = 0.0;
        cR2.field_70179_y = 0.0;
        cR2.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u + 69.0, entityPlayer.field_70161_v);
        world.func_72838_d((Entity)cR2);
        cR2.A();
    }

    void a(World world, EntityPlayer entityPlayer, UUID uUID) {
        cw cw2 = new cw(world, uUID);
        cw2.func_189654_d(true);
        cw2.field_70145_X = true;
        cw2.field_70159_w = 0.0;
        cw2.field_70181_x = 0.0;
        cw2.field_70179_y = 0.0;
        cw2.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u + 69.0, entityPlayer.field_70161_v);
        world.func_72838_d((Entity)cw2);
        cw2.A();
    }

    void a(World world, EntityPlayer entityPlayer, bg bg3) {
        Predicate<bg> predicate = bg2 -> true;
        List list = world.func_175644_a(bg.class, predicate::test);
        for (bg bg4 : list) {
            try {
                if (!bg4.q().equals(entityPlayer.getPersistentID())) {
                    continue;
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw u_0.a(concurrentModificationException);
            }
            try {
                try {
                    if (bg3 != null && bg4.func_145782_y() == bg3.func_145782_y()) {
                        continue;
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    throw u_0.a(concurrentModificationException);
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                throw u_0.a(concurrentModificationException);
            }
            world.func_72900_e((Entity)bg4);
        }
    }

    /*
     * Unable to fully structure code
     */
    @SubscribeEvent
    public void a(PlayerEvent.PlayerLoggedOutEvent var1_1) {
        try {
            for (bi var3_4 : bi.J()) {
                block14: {
                    try {
                        if (var3_4.r() == null) {
                            continue;
                        }
                    }
                    catch (ConcurrentModificationException v0) {
                        throw u_0.a(v0);
                    }
                    if (var3_4.r().equals(var1_1.player.getPersistentID())) ** GOTO lbl16
                    try {
                        block15: {
                            if (!var3_4.r().equals(var1_1.player.func_110124_au())) break block14;
                            break block15;
                            catch (ConcurrentModificationException v1) {
                                throw u_0.a(v1);
                            }
                        }
                        R.a.a(var3_4);
                        var3_4.a(false);
                        var3_4.b(bj_0.NULL);
                    }
                    catch (ConcurrentModificationException v2) {
                        throw u_0.a(v2);
                    }
                }
                if (!(var3_4 instanceof bg)) continue;
                try {
                    block16: {
                        if (!((bg)var3_4).q().equals(var1_1.player.getPersistentID())) continue;
                        break block16;
                        catch (ConcurrentModificationException v3) {
                            throw u_0.a(v3);
                        }
                    }
                    if (var3_4.r() == null) continue;
                }
                catch (ConcurrentModificationException v4) {
                    throw u_0.a(v4);
                }
                var4_5 = (EntityPlayerMP)var1_1.player.field_70170_p.func_152378_a(var3_4.r());
                at_0.a.sendTo((IMessage)new a5(true), var4_5);
                R.a.a(var4_5);
                var4_5.func_82142_c(false);
                var3_4.g(null);
            }
        }
        catch (ConcurrentModificationException var2_3) {
            // empty catch block
        }
    }

    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }
}

