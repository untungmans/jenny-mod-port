/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.IGuiHandler
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.a2;
import com.schnurritv.sexmod.a7;
import com.schnurritv.sexmod.av_0;
import com.schnurritv.sexmod.ay;
import com.schnurritv.sexmod.b4;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cB;
import java.util.ConcurrentModificationException;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

/*
 * Renamed from com.schnurritv.sexmod.bz
 */
public class bz_0
implements IGuiHandler {
    /*
     * Loose catch block
     */
    public Object getServerGuiElement(int n2, EntityPlayer entityPlayer, World world, int n3, int n4, int n5) {
        block27: {
            block23: {
                if (n2 != 0) break block23;
                try {
                    for (bi bi2 : bi.J()) {
                        block22: {
                            block25: {
                                block24: {
                                    if (bi2.field_70170_p.field_72995_K) continue;
                                    if (bi2.func_180425_c().func_177958_n() != n3) continue;
                                    break block24;
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bz_0.a(concurrentModificationException);
                                    }
                                }
                                if (bi2.func_180425_c().func_177956_o() != n4) continue;
                                break block25;
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw bz_0.a(concurrentModificationException);
                                }
                            }
                            try {
                                block26: {
                                    if (bi2.func_180425_c().func_177952_p() != n5) continue;
                                    break block26;
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bz_0.a(concurrentModificationException);
                                    }
                                }
                                if (!(bi2 instanceof c9)) break block22;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                            return new av_0((c9)bi2, entityPlayer.field_71071_by, UUID.randomUUID());
                        }
                        return new a7(bi2, entityPlayer.field_71071_by, UUID.randomUUID());
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    // empty catch block
                }
            }
            if (n2 != 1) break block27;
            try {
                for (bi bi2 : bi.J()) {
                    block29: {
                        block28: {
                            if (bi2.field_70170_p.field_72995_K) continue;
                            if (!(bi2 instanceof IInventory)) continue;
                            break block28;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                        }
                        if (bi2.func_180425_c().func_177958_n() != n3) continue;
                        break block29;
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bz_0.a(concurrentModificationException);
                        }
                    }
                    try {
                        block30: {
                            if (bi2.func_180425_c().func_177956_o() != n4) continue;
                            break block30;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                        }
                        if (bi2.func_180425_c().func_177952_p() != n5) continue;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bz_0.a(concurrentModificationException);
                    }
                    IInventory iInventory = (IInventory)bi2;
                    return new b4((IInventory)entityPlayer.field_71071_by, iInventory, entityPlayer, UUID.randomUUID());
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                // empty catch block
            }
        }
        return null;
    }

    /*
     * Loose catch block
     */
    public Object getClientGuiElement(int n2, EntityPlayer entityPlayer, World world, int n3, int n4, int n5) {
        block27: {
            block23: {
                if (n2 != 0) break block23;
                try {
                    for (bi bi2 : bi.J()) {
                        block22: {
                            block25: {
                                block24: {
                                    if (!bi2.field_70170_p.field_72995_K) continue;
                                    if (bi2.func_180425_c().func_177958_n() != n3) continue;
                                    break block24;
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bz_0.a(concurrentModificationException);
                                    }
                                }
                                if (bi2.func_180425_c().func_177956_o() != n4) continue;
                                break block25;
                                catch (ConcurrentModificationException concurrentModificationException) {
                                    throw bz_0.a(concurrentModificationException);
                                }
                            }
                            try {
                                block26: {
                                    if (bi2.func_180425_c().func_177952_p() != n5) continue;
                                    break block26;
                                    catch (ConcurrentModificationException concurrentModificationException) {
                                        throw bz_0.a(concurrentModificationException);
                                    }
                                }
                                if (!(bi2 instanceof c9)) break block22;
                            }
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                            return new cB((c9)bi2, entityPlayer.field_71071_by, UUID.randomUUID());
                        }
                        return new ay(bi2, entityPlayer.field_71071_by, UUID.randomUUID());
                    }
                }
                catch (ConcurrentModificationException concurrentModificationException) {
                    // empty catch block
                }
            }
            if (n2 != 1) break block27;
            try {
                for (bi bi2 : bi.J()) {
                    block29: {
                        block28: {
                            if (!bi2.field_70170_p.field_72995_K) continue;
                            if (!(bi2 instanceof IInventory)) continue;
                            break block28;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                        }
                        if (bi2.func_180425_c().func_177958_n() != n3) continue;
                        break block29;
                        catch (ConcurrentModificationException concurrentModificationException) {
                            throw bz_0.a(concurrentModificationException);
                        }
                    }
                    try {
                        block30: {
                            if (bi2.func_180425_c().func_177956_o() != n4) continue;
                            break block30;
                            catch (ConcurrentModificationException concurrentModificationException) {
                                throw bz_0.a(concurrentModificationException);
                            }
                        }
                        if (bi2.func_180425_c().func_177952_p() != n5) continue;
                    }
                    catch (ConcurrentModificationException concurrentModificationException) {
                        throw bz_0.a(concurrentModificationException);
                    }
                    return new a2(entityPlayer, bi2, UUID.randomUUID());
                }
            }
            catch (ConcurrentModificationException concurrentModificationException) {
                // empty catch block
            }
        }
        return null;
    }

    private static ConcurrentModificationException a(ConcurrentModificationException concurrentModificationException) {
        return concurrentModificationException;
    }
}

