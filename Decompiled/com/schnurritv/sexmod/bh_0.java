/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.RenderManager
 */
package com.schnurritv.sexmod;

import com.schnurritv.sexmod.bw_0;
import java.util.HashSet;
import net.minecraft.client.renderer.entity.RenderManager;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/*
 * Renamed from com.schnurritv.sexmod.bh
 */
public class bh_0
extends bw_0 {
    public bh_0(RenderManager renderManager, AnimatedGeoModel animatedGeoModel, double d2) {
        super(renderManager, animatedGeoModel, d2);
    }

    @Override
    protected HashSet<String> b() {
        return new HashSet<String>(){
            {
                this.add("boobs");
                this.add("booty");
                this.add("vagina");
                this.add("fuckhole");
                this.add("leaf7");
                this.add("leaf8");
            }
        };
    }
}

