package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class Ad extends AbstractC3163vb {
    public final C2998p1 o;
    public final AbstractC3101t1 p;
    public final Uc q;
    public final Nc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad(byte[] bArr, C2998p1 c2998p1, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(bArr, c2998p1, abstractC3101t1, uc, nc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.o = c2998p1;
        this.p = abstractC3101t1;
        this.q = uc;
        this.r = nc;
    }

    @Override // com.inmobi.media.AbstractC3163vb
    public final void a(AdResponse adResponse) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "obj");
            c3239y9.a("AUM-NativeLoadResponseState", "onAdResponseParseSuccess - ad response received: " + AbstractC3240ya.a(adResponse, AdResponse.class));
        }
        T0.a(this.o, adResponse, new C3243yd(this), new C3269zd(this));
    }
}
