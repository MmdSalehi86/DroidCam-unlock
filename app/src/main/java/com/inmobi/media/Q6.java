package com.inmobi.media;

import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q6 {
    public final I2 a;

    public Q6(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "b64feature");
        I2 i2 = new I2();
        this.a = i2;
        i2.a(str);
    }

    public final boolean a(boolean z) {
        BitSet bitSet = this.a.a;
        return bitSet != null ? bitSet.get(0) : z;
    }
}
