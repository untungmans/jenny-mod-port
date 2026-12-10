/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  com.schnurritv.sexmod.bK$b
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockBed
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 */
package com.schnurritv.sexmod;

import com.google.common.base.Optional;
import com.schnurritv.sexmod.EyeAndKoboldColor;
import com.schnurritv.sexmod.aR;
import com.schnurritv.sexmod.al_0;
import com.schnurritv.sexmod.at_0;
import com.schnurritv.sexmod.b5;
import com.schnurritv.sexmod.bK;
import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bk;
import com.schnurritv.sexmod.ca_0;
import com.schnurritv.sexmod.f;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.BlockBed;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

/*
 * Renamed from com.schnurritv.sexmod.bK
 */
public class bk_0 {
    static final int b = 4;
    private static final HashMap<UUID, bk.b_0> a = new HashMap();
    static final Vec3d[] c = new Vec3d[]{new Vec3d(0.0, 0.0, 0.0), new Vec3d(0.5, 0.0, 0.0), new Vec3d(-0.5, 0.0, 0.0), new Vec3d(0.0, 0.0, 0.5), new Vec3d(0.0, 0.0, -0.5)};
    static HashMap<ca_0, BlockPos[]> d = new HashMap();

    public static void a() {
        a.clear();
        d.clear();
    }

    public static void a(World world, Vec3d vec3d) {
        UUID uUID = UUID.randomUUID();
        float[] fArray = new float[4];
        fArray[0] = 0.25f;
        try {
            for (int j = 1; j < fArray.length; ++j) {
                fArray[j] = ca_0.p();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        ArrayList<ca_0> arrayList = new ArrayList<ca_0>();
        for (float f2 : fArray) {
            ca_0 ca_02 = ca_0.a(world, uUID, f2);
            arrayList.add(ca_02);
        }
        EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.values()[f.a.nextInt(EyeAndKoboldColor.values().length)];
        bK.b b10 = new bK.b(uUID, eyeAndKoboldColor, (ca_0)arrayList.get(0), arrayList);
        a.put(uUID, (bk.b_0)b10);
        int n = 0;
        for (ca_0 ca_02 : arrayList) {
            ca_02.func_70107_b(vec3d.field_72450_a + bk_0.c[n].field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c + bk_0.c[n].field_72449_c);
            world.func_72838_d((Entity)ca_02);
            ++n;
        }
    }

    public static boolean h(UUID uUID) {
        boolean bl2;
        try {
            bl2 = a.get(uUID) != null;
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return bl2;
    }

    public static void a(UUID uUID, UUID uUID2) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(uUID2);
    }

    public static void a(UUID uUID, EyeAndKoboldColor eyeAndKoboldColor) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 != null) {
                System.out.println("tribe of UUID " + uUID.toString() + " does already exist lol");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        a.put(uUID, (bk.b_0)new bK.b(uUID, eyeAndKoboldColor));
    }

    public static boolean a(BlockPos blockPos) {
        for (Map.Entry<ca_0, BlockPos[]> entry : d.entrySet()) {
            BlockPos[] blockPosArray = entry.getValue();
            try {
                if (blockPosArray[0].equals((Object)blockPos)) {
                    return true;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            try {
                if (!blockPosArray[1].equals((Object)blockPos)) continue;
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
        return false;
    }

    public static BlockPos[] b(ca_0 ca_02) {
        return d.get(ca_02);
    }

    public static void a(ca_0 ca_02, BlockPos blockPos) {
        World world = ca_02.field_70170_p;
        BlockPos blockPos2 = null;
        if (world.func_180495_p(blockPos.func_177978_c()).func_177230_c() instanceof BlockBed) {
            blockPos2 = blockPos.func_177978_c();
        }
        if (world.func_180495_p(blockPos.func_177974_f()).func_177230_c() instanceof BlockBed) {
            blockPos2 = blockPos.func_177974_f();
        }
        if (world.func_180495_p(blockPos.func_177968_d()).func_177230_c() instanceof BlockBed) {
            blockPos2 = blockPos.func_177968_d();
        }
        if (world.func_180495_p(blockPos.func_177976_e()).func_177230_c() instanceof BlockBed) {
            blockPos2 = blockPos.func_177976_e();
        }
        try {
            if (blockPos2 == null) {
                System.out.println("bed @" + blockPos.toString() + " apparently doesn't have another half.. wtf");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        d.put(ca_02, new BlockPos[]{blockPos, blockPos2});
    }

    public static void a(ca_0 ca_02) {
        d.remove(ca_02);
    }

    public static void b(UUID uUID, ca_0 ca_02) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.c = ca_02;
    }

    public static void d(UUID uUID, ca_0 ca_02) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        try {
            b10.a(ca_02);
            a.replace(uUID, (bk.b_0)b10);
            ca_02.func_184212_Q().func_187227_b(ca_0.ae, (Object)Optional.of((Object)uUID));
            if (!ca_02.aa) {
                ca_02.func_184212_Q().func_187227_b(ca_0.G, (Object)b10.g.toString());
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
    }

    public static void d(UUID uUID) {
        block7: {
            bK.b b10 = (bK.b)a.get(uUID);
            try {
                if (b10 == null) {
                    System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            ca_0 ca_02 = b10.c;
            try {
                try {
                    if (ca_02 != null && !ca_02.field_70128_L) break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw bk_0.a(runtimeException);
                }
                b10.c = b10.f();
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
    }

    public static void a(UUID uUID, ca_0 ca_02) {
        Object object;
        bK.b b10;
        block17: {
            b10 = (bK.b)a.get(uUID);
            try {
                if (b10 == null) {
                    System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                    return;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            try {
                b10.b(ca_02);
                b10.b(ca_02.A());
                if (b10.c == null || b10.c.func_145782_y() != ca_02.func_145782_y()) break block17;
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            object = b10.f();
            try {
                if (object != null) {
                    b10.c = object;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
        for (Object object2 : b10.a) {
            ((b5)object2).a(ca_02);
        }
        try {
            if (!b10.i.isEmpty()) {
                a.replace(uUID, (bk.b_0)b10);
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        try {
            if (!ca_02.O()) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        object = ca_02.j();
        if (object != null) {
            Object object2;
            object2 = new HashSet();
            ((AbstractCollection)object2).addAll(b10.j);
            ((AbstractCollection)object2).addAll(b10.e);
            for (b5 b52 : b10.a) {
                ((AbstractCollection)object2).addAll(b52.d);
            }
            at_0.a.sendTo((IMessage)new aR((HashSet<BlockPos>)object2, false), (EntityPlayerMP)object);
            object.func_145747_a((ITextComponent)new TextComponentString(String.format("ur %stribe %shas been %seradicated %suwu", TextFormatting.RED, TextFormatting.WHITE, TextFormatting.RED, TextFormatting.WHITE)));
        }
    }

    @Nullable
    public static ca_0 m(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.c;
    }

    public static boolean e(UUID uUID, ca_0 ca_02) {
        boolean bl2;
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        try {
            if (b10.c == null) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        try {
            bl2 = b10.c.func_145782_y() == ca_02.func_145782_y();
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return bl2;
    }

    public static EyeAndKoboldColor i(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return ca_0.ag;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.g;
    }

    public static HashSet<BlockPos> q(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new HashSet<BlockPos>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.e;
    }

    public static void f(UUID uUID, BlockPos blockPos) {
        try {
            if (blockPos == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.e.add(blockPos);
    }

    public static void e(UUID uUID, BlockPos blockPos) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.e.remove(blockPos);
    }

    public static HashSet<BlockPos> j(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.j;
    }

    public static void a(UUID uUID, BlockPos blockPos) {
        try {
            if (blockPos == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.j.add(blockPos);
    }

    public static void b(UUID uUID, BlockPos blockPos) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.j.remove(blockPos);
    }

    public static HashSet<BlockPos> b(UUID uUID, b5 b52) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new HashSet<BlockPos>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        try {
            if (b52 != null) {
                b10.b(b52);
                return b52.d;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return new HashSet<BlockPos>();
    }

    public static HashSet<BlockPos> d(UUID uUID, BlockPos blockPos) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new HashSet<BlockPos>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b5 b52 = null;
        for (b5 b53 : b10.a) {
            if (!b53.d.contains(blockPos)) continue;
            b52 = b53;
            break;
        }
        return bk_0.b(uUID, b52);
    }

    public static void a(UUID uUID, b5 b52) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(b52);
    }

    public static void c(UUID uUID, ca_0 ca_02) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b5 b52 = null;
        for (b5 b53 : b10.a) {
            if (!b53.b(ca_02)) continue;
            b52 = b53;
        }
        try {
            if (b52 == null) {
                System.out.println("task of worker " + ca_02.A() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.b(b52);
    }

    @Nullable
    public static Collection<b5> a(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.a;
    }

    public static al_0 n(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return al_0.REST;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.a();
    }

    public static void a(UUID uUID, al_0 al_02) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(al_02);
    }

    public static int f(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return 0;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.e();
    }

    public static List<ca_0> p(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new ArrayList<ca_0>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.i;
    }

    public static void c(UUID uUID, BlockPos blockPos) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(blockPos);
    }

    @Nullable
    public static BlockPos k(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.b();
    }

    public static HashSet<EntityLivingBase> b(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new HashSet<EntityLivingBase>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.g();
    }

    public static void b(UUID uUID, EntityLivingBase entityLivingBase) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.b(entityLivingBase);
    }

    public static void a(UUID uUID, EntityLivingBase entityLivingBase) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(entityLivingBase);
    }

    public static boolean e(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        for (ca_0 ca_02 : b10.i) {
            try {
                if (ca_02.r() == null) continue;
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
        return false;
    }

    public static boolean c(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        return b10.b;
    }

    public static void a(UUID uUID, boolean bl2) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.b = bl2;
    }

    @Nullable
    public static UUID g(UUID uUID) {
        try {
            if (uUID == null) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        for (Map.Entry<UUID, bk.b_0> entry : a.entrySet()) {
            bK.b b10 = (bK.b)entry.getValue();
            try {
                try {
                    if (b10.c().size() == 0 && b10.e() == 0) {
                        continue;
                    }
                }
                catch (RuntimeException runtimeException) {
                    throw bk_0.a(runtimeException);
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            try {
                if (!uUID.equals(((bK.b)entry.getValue()).d())) continue;
                return entry.getKey();
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
        return null;
    }

    @Nullable
    public static UUID o(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        List list = b10.i;
        try {
            if (list.isEmpty()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        ca_0 ca_02 = (ca_0)list.get(0);
        try {
            if (!ca_02.O()) {
                return null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        String string = (String)((ca_0)list.get(0)).func_184212_Q().func_187225_a(bi.h);
        return UUID.fromString(string);
    }

    public static HashSet<BlockPos> l(UUID uUID) {
        bK.b b10 = (bK.b)a.get(uUID);
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return hashSet;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        for (b5 b52 : b10.a) {
            hashSet.addAll(b52.d);
        }
        hashSet.addAll(b10.j);
        hashSet.addAll(b10.e);
        return hashSet;
    }

    public static HashMap<UUID, BlockPos> a(UUID uUID, World world) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return new HashMap<UUID, BlockPos>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        HashMap hashMap = b10.m;
        ArrayList<UUID> arrayList = new ArrayList<UUID>();
        for (Map.Entry object : hashMap.entrySet()) {
            BlockPos blockPos = (BlockPos)object.getValue();
            UUID uUID2 = (UUID)object.getKey();
            try {
                if (!world.func_175697_a(blockPos, 5)) {
                    continue;
                }
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
            AxisAlignedBB axisAlignedBB = new AxisAlignedBB(blockPos.func_177973_b(new Vec3i(-3, -3, -3)), blockPos.func_177982_a(3, 3, 3));
            List list = world.func_72872_a(ca_0.class, axisAlignedBB);
            boolean bl2 = false;
            for (ca_0 ca_02 : list) {
                if (!uUID2.equals(ca_02.A())) continue;
                bl2 = true;
                break;
            }
            try {
                if (bl2) continue;
                arrayList.add(uUID2);
            }
            catch (RuntimeException runtimeException) {
                throw bk_0.a(runtimeException);
            }
        }
        for (UUID uUID3 : arrayList) {
            System.out.println("fail save of non existant members was called");
            hashMap.remove(uUID3);
        }
        b10.m = hashMap;
        return hashMap;
    }

    public static void a(UUID uUID, UUID uUID2, BlockPos blockPos) {
        bK.b b10 = (bK.b)a.get(uUID);
        try {
            if (b10 == null) {
                System.out.println("tribe of UUID " + uUID.toString() + " not found uwu");
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw bk_0.a(runtimeException);
        }
        b10.a(uUID2, blockPos);
    }

    static /* synthetic */ HashMap access$000() {
        return a;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }
}

