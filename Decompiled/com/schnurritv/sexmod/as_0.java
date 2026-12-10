/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.util.math.BlockPos
 */
package com.schnurritv.sexmod;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.BlockPos;

/*
 * Renamed from com.schnurritv.sexmod.aS
 */
public class as_0
extends EntityAIBase {
    protected EntityLiving f;
    protected BlockPos e = BlockPos.field_177992_a;
    protected BlockDoor c;
    boolean d;
    float b;
    float g;
    int a = 10;

    public as_0(EntityLiving entityLiving) {
        this.f = entityLiving;
        if (!(entityLiving.func_70661_as() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
        }
    }

    public boolean func_75250_a() {
        block20: {
            boolean bl2;
            boolean bl3 = true;
            for (int j = -3; j < 5; ++j) {
                for (int k = -3; k < 5; ++k) {
                    IBlockState iBlockState = this.f.field_70170_p.func_180495_p(this.f.func_180425_c().func_177982_a(j, 0, k));
                    try {
                        if (!(iBlockState.func_177230_c() instanceof BlockDoor) || iBlockState.func_185904_a() != Material.field_151575_d) continue;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw as_0.a(illegalArgumentException);
                    }
                    bl3 = false;
                    break;
                }
                try {
                    if (bl3) continue;
                    break;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw as_0.a(illegalArgumentException);
                }
            }
            try {
                if (bl3) {
                    return false;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw as_0.a(illegalArgumentException);
            }
            PathNavigateGround pathNavigateGround = (PathNavigateGround)this.f.func_70661_as();
            Path path = pathNavigateGround.func_75505_d();
            try {
                try {
                    if (path == null || path.func_75879_b()) break block20;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw as_0.a(illegalArgumentException);
                }
                if (!pathNavigateGround.func_179686_g()) break block20;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw as_0.a(illegalArgumentException);
            }
            for (int j = 0; j < Math.min(path.func_75873_e() + 2, path.func_75874_d()); ++j) {
                PathPoint pathPoint = path.func_75877_a(j);
                try {
                    try {
                        this.e = new BlockPos(pathPoint.field_75839_a, pathPoint.field_75837_b + 1, pathPoint.field_75838_c);
                        if (!(this.f.func_70092_e((double)this.e.func_177958_n(), this.f.field_70163_u, (double)this.e.func_177952_p()) <= 2.25)) continue;
                        this.c = this.a(this.e);
                        if (this.c == null) continue;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw as_0.a(illegalArgumentException);
                    }
                    return true;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw as_0.a(illegalArgumentException);
                }
            }
            try {
                this.e = new BlockPos((Entity)this.f).func_177984_a();
                this.c = this.a(this.e);
                bl2 = this.c != null;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw as_0.a(illegalArgumentException);
            }
            return bl2;
        }
        return false;
    }

    public boolean func_75253_b() {
        boolean bl2;
        try {
            bl2 = this.a >= 0;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw as_0.a(illegalArgumentException);
        }
        return bl2;
    }

    public void func_75249_e() {
        this.d = false;
        this.b = (float)((double)((float)this.e.func_177958_n() + 0.5f) - this.f.field_70165_t);
        this.g = (float)((double)((float)this.e.func_177952_p() + 0.5f) - this.f.field_70161_v);
        this.c.func_176512_a(this.f.field_70170_p, this.e, true);
    }

    public void func_75246_d() {
        block4: {
            float f2 = (float)((double)((float)this.e.func_177958_n() + 0.5f) - this.f.field_70165_t);
            float f3 = (float)((double)((float)this.e.func_177952_p() + 0.5f) - this.f.field_70161_v);
            float f4 = this.b * f2 + this.g * f3;
            try {
                try {
                    if (!(f4 < 0.0f) || --this.a > 0) break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw as_0.a(illegalArgumentException);
                }
                this.c.func_176512_a(this.f.field_70170_p, this.e, false);
                this.d = true;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw as_0.a(illegalArgumentException);
            }
        }
    }

    public void func_75251_c() {
        this.a = 10;
    }

    private BlockDoor a(BlockPos blockPos) {
        BlockDoor blockDoor;
        block5: {
            block4: {
                IBlockState iBlockState = this.f.field_70170_p.func_180495_p(blockPos);
                Block block = iBlockState.func_177230_c();
                try {
                    try {
                        if (!(block instanceof BlockDoor) || iBlockState.func_185904_a() != Material.field_151575_d) break block4;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw as_0.a(illegalArgumentException);
                    }
                    blockDoor = (BlockDoor)block;
                    break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw as_0.a(illegalArgumentException);
                }
            }
            blockDoor = null;
        }
        return blockDoor;
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }
}

