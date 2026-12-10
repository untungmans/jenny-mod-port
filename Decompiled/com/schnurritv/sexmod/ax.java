/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 */
package com.schnurritv.sexmod;

import com.google.common.base.Predicate;
import com.schnurritv.sexmod.ca_0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;

public class ax
extends EntityAINearestAttackableTarget<ca_0> {
    private final int b;
    private final boolean a;

    public ax(EntityCreature entityCreature, boolean bl2, boolean bl3) {
        this(entityCreature, bl2, false, bl3);
    }

    public ax(EntityCreature entityCreature, boolean bl2, boolean bl3, boolean bl4) {
        this(entityCreature, 10, bl2, bl3, null, bl4);
    }

    public ax(EntityCreature entityCreature, int n, boolean bl2, boolean bl3, @Nullable Predicate predicate, boolean bl4) {
        super(entityCreature, ca_0.class, n, bl2, bl3, predicate);
        this.b = n;
        this.a = bl4;
    }

    public boolean func_75250_a() {
        block17: {
            if (this.a) {
                float f2 = this.field_75299_d.func_70013_c();
                try {
                    if (f2 >= 0.5f) {
                        return false;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw ax.a(runtimeException);
                }
            }
            try {
                try {
                    if (this.b <= 0 || this.field_75299_d.func_70681_au().nextInt(this.b) == 0) break block17;
                }
                catch (RuntimeException runtimeException) {
                    throw ax.a(runtimeException);
                }
                return false;
            }
            catch (RuntimeException runtimeException) {
                throw ax.a(runtimeException);
            }
        }
        List list = this.field_75299_d.field_70170_p.func_175647_a(this.field_75307_b, this.func_188511_a(this.func_111175_f()), this.field_82643_g);
        try {
            if (list.isEmpty()) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ax.a(runtimeException);
        }
        ArrayList<ca_0> arrayList = new ArrayList<ca_0>();
        for (ca_0 ca_02 : list) {
            try {
                if (!ca_02.O()) continue;
                arrayList.add(ca_02);
            }
            catch (RuntimeException runtimeException) {
                throw ax.a(runtimeException);
            }
        }
        try {
            if (arrayList.isEmpty()) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw ax.a(runtimeException);
        }
        arrayList.sort((Comparator<ca_0>)this.field_75306_g);
        this.field_75309_a = (EntityLivingBase)arrayList.get(0);
        return true;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

