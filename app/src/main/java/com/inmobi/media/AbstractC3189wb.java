package com.inmobi.media;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3189wb extends AbstractC3229y implements Bj, InterfaceC3033qa, InterfaceC2763g {
    public final C3203x b;
    public final AbstractC3101t1 c;
    public final Uc d;
    public final Nc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3189wb(C3203x c3203x, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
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
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadingState", "Initialize Called");
        }
        this.c.getClass();
        Bj bj = ((Pd) this).j.b.c;
        C2803hd c2803hd = bj instanceof C2803hd ? (C2803hd) bj : null;
        if (c2803hd != null) {
            C3239y9 c3239y9 = c2803hd.a.a.a.c;
            if (c3239y9 != null) {
                c3239y9.a("NativeCreatedState", "Inflate Called");
            }
            c2803hd.b.a(new Qd(c2803hd.a, c2803hd.b), c2803hd);
        }
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC3033qa
    public final void e() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadingState", "onInternalLoadTimeout");
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), AbstractC2753ff.a() == null ? (short) 2139 : (short) 2203);
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadingState", "onDestroy");
        }
        this.e.a(new C3261z5(((Pd) this).j, this.c, this.b), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadingState", "transitionToLoadFailedState " + ((int) s));
        }
        this.e.a(new C3085sb(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX(RUOsaeAVubb.WeTD, Short.valueOf(s))), inMobiAdRequestStatus, this.c, this.b, this.d, this.e), this);
    }
}
