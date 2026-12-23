package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.U4;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public enum n2 {
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_ID(0),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLE_ID(1),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY(2);

    public static final LinkedHashMap b;
    public final int a;

    static {
        n2[] n2VarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0218Fe.m17451EcrQTnpuWeUzy(U4.m18932EcrQTnpuWeUzy(n2VarArrValues.length), 16));
        for (n2 n2Var : n2VarArrValues) {
            linkedHashMap.put(Integer.valueOf(n2Var.a), n2Var);
        }
        b = linkedHashMap;
    }

    n2(int i) {
        this.a = i;
    }
}
