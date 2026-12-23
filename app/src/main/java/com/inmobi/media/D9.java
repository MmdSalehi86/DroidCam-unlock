package com.inmobi.media;

import com.dev47apps.obsdroidcam.HgwGPDjtfZsN;

/* JADX INFO: loaded from: classes3.dex */
public final class D9 {
    public static F9 a(com.dev47apps.obsdroidcam.I[] iArr, HgwGPDjtfZsN hgwGPDjtfZsN, com.dev47apps.obsdroidcam.I[] iArr2, Ok ok, int i) {
        if ((i & 1) != 0) {
            iArr = new com.dev47apps.obsdroidcam.I[0];
        }
        if ((i & 2) != 0) {
            hgwGPDjtfZsN = L9.b;
        }
        if ((i & 4) != 0) {
            iArr2 = new com.dev47apps.obsdroidcam.I[0];
        }
        if ((i & 8) != 0) {
            ok = new Ok(60L, 60L, 60L);
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr, "interceptors");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hgwGPDjtfZsN, "dispatcher");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr2, "networkInterceptors");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ok, "timeoutConfig");
        return new F9(iArr, iArr2, hgwGPDjtfZsN, ok);
    }
}
