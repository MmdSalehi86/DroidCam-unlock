package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: renamed from: com.inmobi.media.od, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2984od extends Z6 {
    public final C2998p1 o;
    public final AbstractC3101t1 p;
    public final Uc q;
    public final Nc r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2984od(C2998p1 c2998p1, AbstractC3101t1 abstractC3101t1, Nc nc, Uc uc) {
        super(c2998p1, abstractC3101t1, nc, uc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.o = c2998p1;
        this.p = abstractC3101t1;
        this.q = uc;
        this.r = nc;
    }

    @Override // com.inmobi.media.Z6
    public final void a(AdResponse adResponse) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "adResponse");
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adResponse, "obj");
            c3239y9.a("AUM-NativeFetchingState", "onAdResponseParseSuccess " + AbstractC3240ya.a(adResponse, AdResponse.class));
        }
        T0.a(this.o, adResponse, new C2932md(this), new C2958nd(this));
    }
}
