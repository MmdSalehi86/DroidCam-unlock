package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: loaded from: classes3.dex */
public abstract class W6 extends AbstractC3229y implements Bj, InterfaceC3033qa, InterfaceC2763g {
    public final C3203x b;
    public final AbstractC3101t1 c;
    public final Uc d;
    public final Nc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W6(C3203x c3203x, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(c3203x);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.b = c3203x;
        this.c = abstractC3101t1;
        this.d = uc;
        this.e = nc;
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC3033qa
    public final void e() {
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-FetchedState", "transitionToLoadFailedState Called");
        }
        this.e.a(new C3085sb(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2138)), inMobiAdRequestStatus, this.c, this.b, this.d, this.e), this);
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-FetchedState", "onDestroy Called");
        }
        this.e.a(new C3261z5(null, this.c, this.b), this);
    }
}
