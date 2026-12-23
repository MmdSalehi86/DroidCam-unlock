package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static o a(Object obj, C0187Bf c0187Bf) {
        N.m18278jtfZsNJMlC(c0187Bf, "rawResponse");
        if (c0187Bf.m17024YbLdHgw()) {
            return new o(c0187Bf, obj, 0);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public static o a(C0187Bf c0187Bf) {
        N.m18278jtfZsNJMlC(c0187Bf, "rawResponse");
        if (!c0187Bf.m17024YbLdHgw()) {
            return new o(c0187Bf, null, 0);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }
}
