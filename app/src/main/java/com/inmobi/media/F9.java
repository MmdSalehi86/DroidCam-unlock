package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsN;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;

/* JADX INFO: loaded from: classes3.dex */
public final class F9 {
    public final F4 a;

    public F9(com.dev47apps.obsdroidcam.I[] iArr, com.dev47apps.obsdroidcam.I[] iArr2, HgwGPDjtfZsN hgwGPDjtfZsN, Ok ok) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr, "interceptors");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr2, "networkInterceptors");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hgwGPDjtfZsN, "dispatcher");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ok, "timeoutConfig");
        this.a = new F4(iArr, iArr2, hgwGPDjtfZsN, ok);
    }

    public final InterfaceC2437x288c8471 a(AbstractC2624af abstractC2624af) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2624af, "request");
        return AbstractC1972bLdHgwGPDjt.m24307EcrQTnpuWeUzy(L9.c, null, null, new E9(this, abstractC2624af, null), 3, null);
    }
}
