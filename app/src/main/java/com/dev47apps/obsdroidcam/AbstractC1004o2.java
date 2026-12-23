package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1004o2 implements Serializable, KqkFVOXoBRS {
    public final int arity;

    public AbstractC1004o2(int i) {
        this.arity = i;
    }

    @Override // com.dev47apps.obsdroidcam.KqkFVOXoBRS
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strM19658lCixm = AbstractC0399af.m19658lCixm(this);
        N.m18281oBRSAaY(strM19658lCixm, "renderLambdaToString(...)");
        return strM19658lCixm;
    }
}
