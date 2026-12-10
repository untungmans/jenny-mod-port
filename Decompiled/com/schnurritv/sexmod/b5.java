/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bi;
import com.schnurritv.sexmod.bj_0;
import com.schnurritv.sexmod.bk_0;
import com.schnurritv.sexmod.ca_0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class b5 {
    public static final int b = 30;
    BlockPos a;
    a e;
    HashSet<BlockPos> d;
    List<ca_0> f = new ArrayList<ca_0>();
    EnumFacing c = EnumFacing.NORTH;

    public b5(BlockPos blockPos, a a10, HashSet<BlockPos> hashSet) {
        this.a = blockPos;
        this.e = a10;
        this.d = hashSet;
    }

    public b5(BlockPos blockPos, a a10, HashSet<BlockPos> hashSet, EnumFacing enumFacing) {
        this.a = blockPos;
        this.e = a10;
        this.d = hashSet;
        this.c = enumFacing;
    }

    public EnumFacing b() {
        return this.c;
    }

    public BlockPos g() {
        return this.a;
    }

    public a c() {
        return this.e;
    }

    public HashSet<BlockPos> f() {
        return this.d;
    }

    public void c(BlockPos blockPos) {
        this.d.add(blockPos);
    }

    public void b(HashSet<BlockPos> hashSet) {
        this.d.addAll(hashSet);
    }

    public void b(BlockPos blockPos) {
        this.d.remove(blockPos);
    }

    public void a(HashSet<BlockPos> hashSet) {
        try {
            if (!hashSet.isEmpty()) {
                this.d.removeAll(hashSet);
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
    }

    public boolean a(BlockPos blockPos) {
        return this.d.contains(blockPos);
    }

    public boolean c(ca_0 ca_02) {
        try {
            if (this.e.a <= this.f.size()) {
                return false;
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        this.f.add(ca_02);
        return true;
    }

    public List<ca_0> d() {
        return this.f;
    }

    public void e() {
        for (ca_0 ca_02 : this.f) {
            try {
                if (ca_02.r() != null) continue;
                ca_02.func_189654_d(false);
                ca_02.field_70145_X = false;
                ca_02.b(bj_0.NULL);
                ca_02.func_184212_Q().func_187227_b(bi.z, (Object)false);
            }
            catch (RuntimeException runtimeException) {
                throw b5.a(runtimeException);
            }
        }
        this.f.clear();
    }

    public void a(ca_0 ca_02) {
        this.f.remove(ca_02);
    }

    public boolean a() {
        boolean bl2;
        try {
            bl2 = this.e.a <= this.f.size();
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        return bl2;
    }

    public boolean b(ca_0 ca_02) {
        return this.f.contains(ca_02);
    }

    public static HashSet<BlockPos> a(World world, BlockPos blockPos, UUID uUID) {
        BlockPos blockPos2 = blockPos;
        while (!b5.b(world, blockPos2)) {
            blockPos2 = blockPos.func_177977_b();
        }
        BlockPos blockPos3 = blockPos;
        while (!b5.c(world, blockPos3)) {
            blockPos3 = blockPos3.func_177984_a();
        }
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        int n = blockPos3.func_177956_o() - blockPos2.func_177956_o();
        try {
            for (int j = 0; j <= n; ++j) {
                hashSet.add(blockPos2.func_177982_a(0, j, 0));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        HashSet<BlockPos> hashSet2 = b5.a(world, blockPos2);
        HashSet<BlockPos> hashSet3 = new HashSet<BlockPos>();
        for (BlockPos object2 : hashSet2) {
            try {
                try {
                    if (object2.func_177958_n() != blockPos2.func_177958_n() || object2.func_177952_p() != blockPos2.func_177952_p()) continue;
                }
                catch (RuntimeException runtimeException) {
                    throw b5.a(runtimeException);
                }
                hashSet3.add(object2);
            }
            catch (RuntimeException runtimeException) {
                throw b5.a(runtimeException);
            }
        }
        for (BlockPos blockPos4 : hashSet3) {
            hashSet2.remove(blockPos4);
        }
        hashSet.addAll(hashSet2);
        HashSet hashSet4 = new HashSet();
        block13: for (BlockPos blockPos5 : hashSet) {
            for (b5 b52 : bk_0.a(uUID)) {
                HashSet<BlockPos> hashSet5 = b52.f();
                try {
                    if (!hashSet5.contains(blockPos5)) continue;
                    hashSet4.add(blockPos5);
                    continue block13;
                }
                catch (RuntimeException runtimeException) {
                    throw b5.a(runtimeException);
                }
            }
        }
        hashSet.removeAll(hashSet4);
        b5 b53 = new b5(blockPos2, com.schnurritv.sexmod.b5$a.FALL_TREE, hashSet);
        bk_0.a(uUID, b53);
        return hashSet;
    }

    static boolean c(World world, BlockPos blockPos) {
        boolean bl2;
        Block block = world.func_180495_p(blockPos.func_177984_a()).func_177230_c();
        try {
            bl2 = !(block instanceof BlockLog);
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        return bl2;
    }

    static boolean b(World world, BlockPos blockPos) {
        boolean bl2;
        block5: {
            block4: {
                IBlockState iBlockState = world.func_180495_p(blockPos.func_177977_b());
                try {
                    try {
                        if (iBlockState instanceof BlockLog || iBlockState.func_185904_a() == Material.field_151579_a) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw b5.a(runtimeException);
                    }
                    bl2 = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw b5.a(runtimeException);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    static HashSet<BlockPos> a(World world, BlockPos blockPos) {
        return b5.a(world, blockPos, new HashSet<BlockPos>());
    }

    static HashSet<BlockPos> a(World world, BlockPos blockPos, HashSet<BlockPos> hashSet) {
        try {
            if (hashSet.contains(blockPos)) {
                return new HashSet<BlockPos>();
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            hashSet.add(blockPos);
            if (world.func_180495_p(blockPos.func_177982_a(1, 0, 0)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 0, 0), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 0, 0)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 0, 0), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(0, 0, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(0, 0, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(0, 0, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(0, 0, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(1, 0, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 0, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 0, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 0, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 0, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 0, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(1, 0, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 0, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(0, 1, 0)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(0, 1, 0), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(1, 1, 0)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 1, 0), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 1, 0)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 1, 0), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(0, 1, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(0, 1, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(0, 1, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(0, 1, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(1, 1, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 1, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 1, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 1, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(-1, 1, 1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(-1, 1, 1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        try {
            if (world.func_180495_p(blockPos.func_177982_a(1, 1, -1)).func_177230_c() instanceof BlockLog) {
                hashSet.addAll(b5.a(world, blockPos.func_177982_a(1, 1, -1), hashSet));
            }
        }
        catch (RuntimeException runtimeException) {
            throw b5.a(runtimeException);
        }
        return hashSet;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    public static enum a {
        FALL_TREE(1),
        MINE(3);

        int a;

        private a(int n2) {
            this.a = n2;
        }

        int a() {
            return this.a;
        }
    }
}

