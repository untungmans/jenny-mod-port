/*
 * Decompiled with CFR 0.152.
 */
package com.schnurritv.sexmod;

import java.util.HashMap;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.IAnimatableModel;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;

/*
 * Renamed from com.schnurritv.sexmod.aW
 */
public class aw_0<T extends IAnimatable>
extends AnimationProcessor<T> {
    HashMap<String, IBone> a = new HashMap();

    public aw_0(IAnimatableModel iAnimatableModel) {
        super(iAnimatableModel);
    }

    @Override
    public IBone getBone(String string) {
        return this.a.get(string);
    }

    @Override
    public void registerModelRenderer(IBone iBone) {
        super.registerModelRenderer(iBone);
        this.a.put(iBone.getName(), iBone);
    }

    @Override
    public void clearModelRendererList() {
        super.clearModelRendererList();
        this.a.clear();
    }
}

