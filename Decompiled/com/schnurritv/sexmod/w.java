/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityTippedArrow
 *  net.minecraft.init.Enchantments
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingHealEvent
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package com.schnurritv.sexmod;

import com.google.common.collect.Multimap;
import com.schnurritv.sexmod.b1;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bs;
import com.schnurritv.sexmod.f;
import com.schnurritv.sexmod.v;
import java.util.List;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class w
extends v {
    bs n;
    EntityLivingBase l;
    Entity o;
    double r = 3.4028234663852886E38;
    Vec3d q = Vec3d.field_186680_a;
    int m = 0;
    int k = 0;
    int p = 0;
    int j = 0;
    int i = 0;

    public w(bs bs2) {
        super(bs2);
        this.n = bs2;
    }

    @Override
    public void func_75246_d() {
        try {
            super.func_75246_d();
            this.r = this.n.func_70032_d((Entity)this.h);
            this.q = this.h.func_174791_d();
            if (this.n.D() == bj_0.BOW) {
                this.n.b(bj_0.NULL);
            }
        }
        catch (RuntimeException runtimeException) {
            throw w.a(runtimeException);
        }
    }

    boolean a(EntityLivingBase entityLivingBase) {
        boolean bl2;
        block19: {
            block18: {
                Vec3d vec3d = this.n.func_174791_d();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (entityLivingBase instanceof bi || this.k > 0) break block18;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw w.a(runtimeException);
                                                }
                                                if (entityLivingBase == null) break block18;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw w.a(runtimeException);
                                            }
                                            if (entityLivingBase.field_70170_p == null) break block18;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw w.a(runtimeException);
                                        }
                                        if (this.n.equals(entityLivingBase)) break block18;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw w.a(runtimeException);
                                    }
                                    if (!entityLivingBase.func_70089_S()) break block18;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw w.a(runtimeException);
                                }
                                if (!(vec3d.func_72438_d(this.h.func_174791_d()) < 15.0)) break block18;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            if (!(vec3d.func_72438_d(entityLivingBase.func_174791_d()) < 20.0)) break block18;
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                        if (entityLivingBase.equals((Object)this.h)) break block18;
                    }
                    catch (RuntimeException runtimeException) {
                        throw w.a(runtimeException);
                    }
                    bl2 = true;
                    break block19;
                }
                catch (RuntimeException runtimeException) {
                    throw w.a(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void a(v.a var1_1) {
        switch (com.schnurritv.sexmod.w$b.a[var1_1.ordinal()]) {
            case 1: {
                this.n.func_70671_ap().func_75651_a((Entity)this.l, 30.0f, 30.0f);
                var2_2 = this.n.func_70032_d((Entity)this.l);
                try {
                    try {
                        this.b.func_75499_g();
                        if (var2_2 < 1.9 && --this.p <= 0) {
                        }
                        ** GOTO lbl17
                    }
                    catch (RuntimeException v0) {
                        throw w.a(v0);
                    }
                    this.d();
                    break;
                }
                catch (RuntimeException v1) {
                    throw w.a(v1);
                }
lbl17:
                // 1 sources

                try {
                    try {
                        try {
                            try {
                                try {
                                    if (this.n.H.getStackInSlot(1).func_77973_b() instanceof ItemBow && this.n.func_70635_at().func_75522_a((Entity)this.l)) {
                                    }
                                    ** GOTO lbl53
                                }
                                catch (RuntimeException v2) {
                                    throw w.a(v2);
                                }
                                if (++this.j > 0) {
                                }
                                ** GOTO lbl53
                            }
                            catch (RuntimeException v3) {
                                throw w.a(v3);
                            }
                            if (var2_2 > 6.0) {
                            }
                            ** GOTO lbl53
                        }
                        catch (RuntimeException v4) {
                            throw w.a(v4);
                        }
                        this.a.func_187227_b(bs.J, (Object)2);
                        this.n.b(bj_0.BOW);
                        if (++this.j >= 32) {
                        }
                        ** GOTO lbl50
                    }
                    catch (RuntimeException v5) {
                        throw w.a(v5);
                    }
                    this.j = -20;
                    this.a();
                    this.n.b(bj_0.NULL);
                }
                catch (RuntimeException v6) {
                    throw w.a(v6);
                }
lbl50:
                // 2 sources

                this.r = this.n.func_70032_d((Entity)this.h);
                this.q = this.h.func_174791_d();
                return;
lbl53:
                // 3 sources

                try {
                    if (var2_2 < 2.0) {
                        this.a.func_187227_b(bs.J, (Object)1);
                        this.b.func_75497_a((Entity)this.l, 0.5);
                        this.n.a(bi.a.WALK);
                        break;
                    }
                }
                catch (RuntimeException v7) {
                    throw w.a(v7);
                }
                this.a.func_187227_b(bs.J, (Object)1);
                this.b.func_75497_a((Entity)this.l, 0.7);
                this.n.a(bi.a.RUN);
                break;
            }
            case 2: {
                this.a.func_187227_b(bs.J, (Object)0);
                var2_3 = this.n.func_70032_d((Entity)this.h);
                try {
                    try {
                        if (!((double)this.b.func_111269_d() > var2_3)) ** GOTO lbl86
                        this.b.func_75499_g();
                        if (!this.n.P) {
                        }
                        ** GOTO lbl87
                    }
                    catch (RuntimeException v8) {
                        throw w.a(v8);
                    }
                    this.b.func_75497_a((Entity)this.h, 0.5);
                    this.e();
                    ** GOTO lbl87
                }
                catch (RuntimeException v9) {
                    throw w.a(v9);
                }
lbl86:
                // 1 sources

                this.c();
lbl87:
                // 3 sources

                this.m = 300;
                this.a();
                break;
            }
            case 3: {
                try {
                    this.a.func_187227_b(bs.J, (Object)0);
                    if (this.n.P) ** GOTO lbl109
                    if (++this.m > 200 + com.schnurritv.sexmod.f.a.nextInt(100)) {
                    }
                    ** GOTO lbl106
                }
                catch (RuntimeException v10) {
                    throw w.a(v10);
                }
                this.m = 0;
                var4_4 = this.h.func_174791_d();
                var5_6 = new Vec3d(var4_4.field_72450_a + 1.0 + (double)(com.schnurritv.sexmod.f.a.nextFloat() * 3.0f), var4_4.field_72448_b, var4_4.field_72449_c + 1.0 + (double)(com.schnurritv.sexmod.f.a.nextFloat() * 3.0f));
                this.b.func_75499_g();
                this.b.func_75492_a(var5_6.field_72450_a, var5_6.field_72448_b, var5_6.field_72449_c, 0.5);
lbl106:
                // 2 sources

                this.a();
                break;
lbl109:
                // 1 sources

                try {
                    if (!(this.n.func_70032_d((Entity)this.h) > 10.0f)) break;
                    this.c();
                    break;
                }
                catch (RuntimeException v11) {
                    throw w.a(v11);
                }
            }
            case 4: {
                try {
                    if (this.n.func_184218_aH()) {
                        this.n.b(bj_0.SIT);
                        break;
                    }
                }
                catch (RuntimeException v12) {
                    throw w.a(v12);
                }
                this.n.func_189654_d(true);
                this.n.field_70145_X = true;
                var4_5 = this.h.func_174791_d().func_178786_a(this.o.func_70040_Z().field_72450_a * 0.5, 0.0, this.o.func_70040_Z().field_72449_c * 0.5);
                this.n.func_70080_a(var4_5.field_72450_a, var4_5.field_72448_b, var4_5.field_72449_c, 0.0f, 0.0f);
                this.n.field_70159_w = 0.0;
                this.n.field_70181_x = 0.0;
                this.n.field_70179_y = 0.0;
                this.n.b(bj_0.RIDE);
                break;
            }
            case 5: {
                this.b.func_75499_g();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    protected v.a b() {
        boolean bl2;
        block62: {
            block60: {
                block61: {
                    boolean bl3;
                    DamageSource damageSource;
                    Entity entity;
                    block59: {
                        block57: {
                            try {
                                try {
                                    --this.k;
                                    if (this.n.P) return v.a.DOWNED;
                                    if (this.n.r() != null) {
                                        return v.a.DOWNED;
                                    }
                                }
                                catch (RuntimeException runtimeException) {
                                    throw w.a(runtimeException);
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            if (this.h.func_184218_aH()) {
                                entity = this.h.func_184187_bx();
                                try {
                                    block56: {
                                        try {
                                            try {
                                                try {
                                                    if (this.n.func_184218_aH() || this.n.func_184220_m(entity)) break block56;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw w.a(runtimeException);
                                                }
                                                if (!(entity instanceof EntityHorse)) break block57;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw w.a(runtimeException);
                                            }
                                            if (!((EntityHorse)entity).func_110257_ck()) break block57;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw w.a(runtimeException);
                                        }
                                    }
                                    this.o = entity;
                                    return v.a.RIDE;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw w.a(runtimeException);
                                }
                            }
                            try {
                                block58: {
                                    try {
                                        try {
                                            try {
                                                if (!this.h.func_184218_aH() && this.n.func_184218_aH()) break block58;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw w.a(runtimeException);
                                            }
                                            if (this.f != v.a.RIDE) break block57;
                                        }
                                        catch (RuntimeException runtimeException) {
                                            throw w.a(runtimeException);
                                        }
                                        if (this.h.func_184218_aH()) break block57;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw w.a(runtimeException);
                                    }
                                }
                                this.n.b(bj_0.NULL);
                                this.n.func_184210_p();
                                this.n.field_70145_X = false;
                                this.n.func_189654_d(false);
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                        }
                        try {
                            if (this.a(this.l)) {
                                return v.a.ATTACK;
                            }
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                        damageSource = this.n.func_189748_bU();
                        if (damageSource != null) {
                            entity = (EntityLivingBase)damageSource.func_76346_g();
                            try {
                                if (this.a((EntityLivingBase)entity)) {
                                    this.l = entity;
                                    return v.a.ATTACK;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                        }
                        entity = this.h.func_110144_aD();
                        try {
                            try {
                                if (this.h.field_70173_aa - this.h.func_142013_aG() >= 140 || !this.a((EntityLivingBase)entity)) break block59;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            this.l = entity;
                            return v.a.ATTACK;
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                    }
                    if (this.f != v.a.FOLLOW) {
                        damageSource = this.h.func_189748_bU();
                        if (damageSource != null) {
                            entity = (EntityLivingBase)damageSource.func_76346_g();
                            try {
                                if (this.a((EntityLivingBase)entity)) {
                                    this.l = entity;
                                    return v.a.ATTACK;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                        }
                        Vec3d vec3d = this.n.func_174791_d();
                        AxisAlignedBB axisAlignedBB = new AxisAlignedBB(vec3d.field_72450_a - 5.0, vec3d.field_72448_b - 2.0, vec3d.field_72449_c - 5.0, vec3d.field_72450_a + 5.0, vec3d.field_72448_b + 2.0, vec3d.field_72449_c + 5.0);
                        List list = this.n.field_70170_p.func_72872_a(EntityMob.class, axisAlignedBB);
                        list.sort((entityMob, entityMob2) -> {
                            int n;
                            double d2 = entityMob.func_70032_d((Entity)this.n);
                            double d3 = entityMob2.func_70032_d((Entity)this.n);
                            try {
                                if (d2 == d3) {
                                    return 0;
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            try {
                                n = d2 < d3 ? -1 : 1;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            return n;
                        });
                        for (EntityMob entityMob3 : list) {
                            try {
                                try {
                                    if (!this.a((EntityLivingBase)entityMob3) || entityMob3 instanceof EntityCreeper) continue;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw w.a(runtimeException);
                                }
                                this.l = entityMob3;
                                return v.a.ATTACK;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                        }
                    }
                    float f2 = this.n.func_70032_d((Entity)this.h);
                    try {
                        bl3 = f2 > 5.0f;
                    }
                    catch (RuntimeException runtimeException) {
                        throw w.a(runtimeException);
                    }
                    bl2 = bl3;
                    try {
                        try {
                            if (bl2 || this.f != v.a.FOLLOW) break block60;
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                        if (++this.i <= 60) break block61;
                    }
                    catch (RuntimeException runtimeException) {
                        throw w.a(runtimeException);
                    }
                    bl2 = false;
                    this.i = 0;
                    break block60;
                }
                bl2 = true;
            }
            try {
                try {
                    if (!bl2 || this.f != v.a.ATTACK) break block62;
                }
                catch (RuntimeException runtimeException) {
                    throw w.a(runtimeException);
                }
                this.k = 60;
            }
            catch (RuntimeException runtimeException) {
                throw w.a(runtimeException);
            }
        }
        try {
            if (!bl2) return v.a.IDLE;
            return v.a.FOLLOW;
        }
        catch (RuntimeException runtimeException) {
            throw w.a(runtimeException);
        }
    }

    public void a() {
        EntityArrow entityArrow = this.b();
        double d2 = this.l.field_70165_t - this.n.field_70165_t;
        double d3 = this.l.func_174813_aQ().field_72338_b + (double)(this.l.field_70131_O / 3.0f) - entityArrow.field_70163_u;
        double d4 = this.l.field_70161_v - this.n.field_70161_v;
        double d5 = MathHelper.func_76133_a((double)(d2 * d2 + d4 * d4));
        entityArrow.func_70186_c(d2, d3 + d5 * (double)0.2f, d4, 1.6f, 2.0f);
        this.n.func_184185_a(SoundEvents.field_187866_fi, 1.0f, 1.0f / (this.n.func_70681_au().nextFloat() * 0.4f + 0.8f));
        this.n.field_70170_p.func_72838_d((Entity)entityArrow);
        entityArrow.func_70239_b(4.5);
    }

    protected EntityArrow b() {
        EntityTippedArrow entityTippedArrow = new EntityTippedArrow(this.n.field_70170_p, (EntityLivingBase)this.n);
        ItemStack itemStack = this.n.H.getStackInSlot(1);
        double d2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185309_u, (ItemStack)itemStack);
        int n = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185310_v, (ItemStack)itemStack);
        int n2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_185311_w, (ItemStack)itemStack);
        try {
            if (d2 != 0.0) {
                entityTippedArrow.func_70239_b(entityTippedArrow.func_70242_d() + d2 * 0.5 + 0.5);
            }
        }
        catch (RuntimeException runtimeException) {
            throw w.a(runtimeException);
        }
        try {
            if (n != 0) {
                entityTippedArrow.func_70240_a(n);
            }
        }
        catch (RuntimeException runtimeException) {
            throw w.a(runtimeException);
        }
        try {
            if (n2 != 0) {
                entityTippedArrow.func_70015_d(100);
            }
        }
        catch (RuntimeException runtimeException) {
            throw w.a(runtimeException);
        }
        return entityTippedArrow;
    }

    void d() {
        this.n.b(bj_0.ATTACK);
        this.a.func_187227_b(bs.J, (Object)1);
        ItemStack itemStack = this.n.H.getStackInSlot(0);
        Multimap multimap = itemStack.func_111283_C(EntityEquipmentSlot.MAINHAND);
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (AttributeModifier attributeModifier : multimap.get((Object)SharedMonsterAttributes.field_111264_e.func_111108_a())) {
            f2 = (float)attributeModifier.func_111164_d();
        }
        for (AttributeModifier attributeModifier : multimap.get((Object)SharedMonsterAttributes.field_188790_f.func_111108_a())) {
            f3 = (float)attributeModifier.func_111164_d();
        }
        f3 = Math.max(f3, 0.5f);
        float f4 = EnchantmentHelper.func_152377_a((ItemStack)itemStack, (EnumCreatureAttribute)this.l.func_70668_bt());
        int n = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_180313_o, (ItemStack)itemStack);
        int n2 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_77334_n, (ItemStack)itemStack);
        int n3 = EnchantmentHelper.func_77506_a((Enchantment)Enchantments.field_191530_r, (ItemStack)itemStack);
        this.l.func_70653_a((Entity)this.n, (float)n * 0.5f, (double)MathHelper.func_76126_a((float)(this.n.field_70177_z * ((float)Math.PI / 180))), (double)(-MathHelper.func_76134_b((float)(this.n.field_70177_z * ((float)Math.PI / 180)))));
        this.l.func_70015_d(n2 * 4);
        if (n3 != 0) {
            float f5 = 0.5f;
            if (n3 == 2) {
                f5 = 0.67f;
            } else if (n3 == 3) {
                f5 = 0.75f;
            }
            for (EntityLivingBase entityLivingBase : this.n.field_70170_p.func_72872_a(EntityLivingBase.class, this.l.func_174813_aQ().func_72314_b(1.0, 0.25, 1.0))) {
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (entityLivingBase == this.n || entityLivingBase == this.h) continue;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw w.a(runtimeException);
                                }
                                if (entityLivingBase == this.l) continue;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            if (this.n.func_184191_r((Entity)entityLivingBase)) continue;
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                        if (!(this.n.func_70068_e((Entity)entityLivingBase) < 9.0)) continue;
                    }
                    catch (RuntimeException runtimeException) {
                        throw w.a(runtimeException);
                    }
                    entityLivingBase.func_70653_a((Entity)this.n, 0.4f, (double)MathHelper.func_76126_a((float)(this.n.field_70177_z * ((float)Math.PI / 180))), (double)(-MathHelper.func_76134_b((float)(this.n.field_70177_z * ((float)Math.PI / 180)))));
                    entityLivingBase.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this.n), (f2 + f4) * f5);
                }
                catch (RuntimeException runtimeException) {
                    throw w.a(runtimeException);
                }
            }
        }
        this.l.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this.n), f2 + f4);
        this.p = Math.round(Math.abs(f3) / 3.373494f * 20.0f);
    }

    @Override
    protected double a() {
        double d2 = super.a();
        if (this.n.P) {
            d2 = 0.0;
        }
        this.b.func_75489_a(d2);
        this.n.a(this.n.z());
        return d2;
    }

    @Override
    public void func_75251_c() {
        super.func_75251_c();
        this.n.func_184212_Q().func_187227_b(bs.J, (Object)0);
    }

    void e() {
        block9: {
            try {
                block8: {
                    try {
                        try {
                            try {
                                if (this.n.field_70122_E || this.n.func_70090_H()) break block8;
                            }
                            catch (RuntimeException runtimeException) {
                                throw w.a(runtimeException);
                            }
                            if (this.n.field_70159_w + this.n.field_70179_y != 0.0) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw w.a(runtimeException);
                        }
                        if (!(this.n.field_70181_x <= 0.0)) break block9;
                    }
                    catch (RuntimeException runtimeException) {
                        throw w.a(runtimeException);
                    }
                }
                return;
            }
            catch (RuntimeException runtimeException) {
                throw w.a(runtimeException);
            }
        }
        Vec3d vec3d = new Vec3d(0.0, 0.0, (double)0.1f);
        vec3d = b1.a(vec3d, this.n.field_70177_z);
        this.n.field_70159_w = vec3d.field_72450_a;
        this.n.field_70179_y = vec3d.field_72449_c;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    @Mod.EventBusSubscriber
    public static class a {
        @SubscribeEvent
        public void a(LivingHurtEvent livingHurtEvent) {
            block8: {
                if (livingHurtEvent.getEntityLiving() instanceof bs) {
                    bs bs2;
                    block7: {
                        bs2 = (bs)livingHurtEvent.getEntityLiving();
                        try {
                            if (!bs2.P) break block7;
                            livingHurtEvent.setCanceled(true);
                            break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.w$a.a(runtimeException);
                        }
                    }
                    try {
                        try {
                            if (!(bs2.func_110143_aJ() - livingHurtEvent.getAmount() < 0.0f) || ((String)bs2.func_184212_Q().func_187225_a(bs.h)).equals("")) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.w$a.a(runtimeException);
                        }
                        bs2.P = true;
                        bs2.b(bj_0.DOWNED);
                        livingHurtEvent.setAmount(bs2.func_110143_aJ() - 1.0f);
                        bs2.func_70661_as().func_75499_g();
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.w$a.a(runtimeException);
                    }
                }
            }
        }

        @SubscribeEvent
        public void a(LivingHealEvent livingHealEvent) {
            block5: {
                if (livingHealEvent.getEntityLiving() instanceof bs) {
                    bs bs2 = (bs)livingHealEvent.getEntityLiving();
                    try {
                        try {
                            if (!bs2.P || !(bs2.func_110143_aJ() + livingHealEvent.getAmount() >= bs2.func_110138_aP())) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw com.schnurritv.sexmod.w$a.a(runtimeException);
                        }
                        bs2.P = false;
                        bs2.b(bj_0.NULL);
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.w$a.a(runtimeException);
                    }
                }
            }
        }

        @SubscribeEvent
        public void a(LivingDeathEvent livingDeathEvent) {
            if (livingDeathEvent.getEntityLiving() instanceof bs) {
                bs bs2 = (bs)livingDeathEvent.getEntityLiving();
                try {
                    if (bs2.field_70170_p.field_72995_K) {
                        return;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw com.schnurritv.sexmod.w$a.a(runtimeException);
                }
                for (int j = 0; j < 6; ++j) {
                    Item item = bs2.H.getStackInSlot(j).func_77973_b();
                    try {
                        if (item == Items.field_190931_a) continue;
                        bs2.func_145779_a(item, 1);
                        continue;
                    }
                    catch (RuntimeException runtimeException) {
                        throw com.schnurritv.sexmod.w$a.a(runtimeException);
                    }
                }
            }
        }

        private static RuntimeException a(RuntimeException runtimeException) {
            return runtimeException;
        }
    }
}

