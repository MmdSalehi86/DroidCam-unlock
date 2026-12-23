package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Z6 extends AbstractC2712e0 implements Bj, InterfaceC3033qa, InterfaceC2763g {
    public final C2998p1 h;
    public final Nc i;
    public final AbstractC3101t1 j;
    public final Uc k;
    public final InterfaceC2206gwGPDjtfZsNJM l;
    public final Ac m;
    public final Z n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(C2998p1 c2998p1, AbstractC3101t1 abstractC3101t1, Nc nc, Uc uc) {
        super(c2998p1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "publisherCallbacks");
        this.h = c2998p1;
        this.i = nc;
        this.j = abstractC3101t1;
        this.k = uc;
        this.l = X4.a(this.b);
        TimeoutConfigurations.MediationConfig mediationConfigA0 = this.c.getTimeouts().a0();
        String str = this.d.h;
        this.a.getClass();
        Ac acA = AbstractC3268zc.a(mediationConfigA0, str, "native", AbstractC2783gj.b);
        this.m = acA;
        this.n = new Z(c2998p1, acA);
    }

    public final void a(Y y) {
        V v = y.b;
        InMobiAdRequestStatus inMobiAdRequestStatus = y.a;
        Objects.toString(v);
        Objects.toString(inMobiAdRequestStatus);
        V v2 = y.b;
        if (v2 instanceof C2912lj) {
            C2919m0 c2919m0 = this.g;
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2893l0(c2919m0, null), 3, null);
            a(y.a, ((C2912lj) y.b).a);
            return;
        }
        if (v2 instanceof R6) {
            a(y.a, ((R6) v2).a);
        } else if (v2 instanceof S6) {
            a(y.a, (short) ((S6) v2).a);
        } else {
            if (!(v2 instanceof C2860jj)) {
                throw new C0572ea();
            }
            a(((C2860jj) v2).a, y.a);
        }
    }

    public abstract void a(AdResponse adResponse);

    @Override // com.inmobi.media.Bj
    public final void c() {
        N3.a(this.l);
    }

    @Override // com.inmobi.media.InterfaceC3033qa
    public final void e() {
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2138);
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        this.i.a(new C3261z5(this.h), this);
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-FetchingState", "Initialize Called");
        }
        Yk.b();
        this.j.b();
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.l, null, null, new Y6(this, null), 3, null);
    }

    public final void a(Map map, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.b("AUM-FetchingState", "transitionToFetchFailedState " + map);
        }
        this.i.a(new U6(map, inMobiAdRequestStatus, this.j, this.h, this.k, this.i), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf(s))), inMobiAdRequestStatus);
    }
}
