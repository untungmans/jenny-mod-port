/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bH;
import com.schnurritv.sexmod.bO;
import com.schnurritv.sexmod.bg;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bm;
import com.schnurritv.sexmod.br;
import com.schnurritv.sexmod.c2;
import com.schnurritv.sexmod.c4;
import com.schnurritv.sexmod.c9;
import com.schnurritv.sexmod.cQ;
import com.schnurritv.sexmod.cR;
import com.schnurritv.sexmod.cU;
import com.schnurritv.sexmod.cZ;
import com.schnurritv.sexmod.ca;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.ck_0;
import com.schnurritv.sexmod.cn;
import com.schnurritv.sexmod.ct;
import com.schnurritv.sexmod.ct_0;
import com.schnurritv.sexmod.cw;
import com.schnurritv.sexmod.f;
import net.minecraft.entity.Entity;

/*
 * Renamed from com.schnurritv.sexmod.k
 */
public enum k_0 {
    JENNY(ck_0.class, 177013, cQ.class, 12388645),
    ELLIE(ca.class, 228922, cw.class, 46348348),
    BIA(bH.class, 230053, cR.class, 65456415),
    SLIME(cZ.class, 168597, ct_0.class, 54816432),
    BEE(c4.class, 4663354, bm.class, 48648638),
    ALLIE(bO.class, 5614613, br.class, 64867483),
    LUNA(c9.class, 6816463, c2.class, 681234824),
    KOBOLD(ca_0.class, 5648456, cn.class, 62484851, true),
    GOBLIN(ct.class, 4567275, cU.class, 6584344, true);

    public final int npcID;
    public final int playerID;
    public final Class<? extends bi> npcClass;
    public final Class<? extends bg> playerClass;
    public final boolean isNpcOnly;
    public final int editorID;
    public final boolean hasSpecifics;

    private k_0(Class<? extends bi> clazz, int n2, Class<? extends bg> clazz2, int n3, boolean bl2) {
        this.npcID = n2;
        this.playerID = n3;
        this.npcClass = clazz;
        this.playerClass = clazz2;
        this.isNpcOnly = false;
        this.hasSpecifics = bl2;
        this.editorID = f.i++;
    }

    private k_0(Class<? extends bi> clazz, int n2, Class<? extends bg> clazz2, int n3) {
        this.npcID = n2;
        this.playerID = n3;
        this.npcClass = clazz;
        this.playerClass = clazz2;
        this.isNpcOnly = false;
        this.hasSpecifics = false;
        this.editorID = f.i++;
    }

    private k_0(Class<? extends bi> clazz, int n2) {
        this.npcID = n2;
        this.npcClass = clazz;
        this.isNpcOnly = true;
        this.hasSpecifics = false;
        this.editorID = f.i++;
        this.playerClass = null;
        this.playerID = 0;
    }

    public static k_0 a(String string) {
        for (k_0 k_02 : k_0.values()) {
            try {
                if (!k_02.toString().equalsIgnoreCase(string)) continue;
                return k_02;
            }
            catch (RuntimeException runtimeException) {
                throw k_0.a(runtimeException);
            }
        }
        return JENNY;
    }

    public static k_0 a(Entity entity) {
        try {
            if (!(entity instanceof bi)) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw k_0.a(runtimeException);
        }
        bi bi2 = (bi)entity;
        Class<?> clazz = bi2.getClass();
        for (k_0 k_02 : k_0.values()) {
            try {
                if (clazz.equals(k_02.npcClass)) {
                    return k_02;
                }
            }
            catch (RuntimeException runtimeException) {
                throw k_0.a(runtimeException);
            }
            try {
                if (!clazz.equals(k_02.playerClass)) continue;
                return k_02;
            }
            catch (RuntimeException runtimeException) {
                throw k_0.a(runtimeException);
            }
        }
        return null;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

