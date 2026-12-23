package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;

/* JADX INFO: renamed from: com.inmobi.media.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2906ld extends W6 {
    public final C3203x f;
    public final InMobiJsonResponse g;
    public final AbstractC3101t1 h;
    public final Uc i;
    public final Nc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2906ld(C3203x c3203x, InMobiJsonResponse inMobiJsonResponse, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(c3203x, abstractC3101t1, uc, nc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "inMobiJsonResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.f = c3203x;
        this.g = inMobiJsonResponse;
        this.h = abstractC3101t1;
        this.i = uc;
        this.j = nc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeFetchedState", "Initialize Called - ad fetched successfully");
        }
        InterfaceC3213x9 interfaceC3213x9L2 = l();
        if (interfaceC3213x9L2 != null) {
            ((C3239y9) interfaceC3213x9L2).a("AUM-FetchedState", "Initialize Called");
        }
        this.c.getClass();
        C3203x c3203x = this.a;
        C2919m0 c2919m0 = c3203x.a.f;
        G g = c3203x.b;
        c2919m0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "adContext");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2816i0(g, c2919m0, null), 3, null);
        X4.a(k(), new V6(this, null));
    }
}
