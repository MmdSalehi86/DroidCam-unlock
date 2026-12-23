package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3163vb extends AbstractC2712e0 implements Bj, InterfaceC3033qa, InterfaceC2763g {
    public final byte[] h;
    public final C2998p1 i;
    public final AbstractC3101t1 j;
    public final Uc k;
    public final Nc l;
    public final X m;
    public final InterfaceC2206gwGPDjtfZsNJM n;

    @Override // com.inmobi.media.Bj
    public final void a() {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-LoadResponseState", "Initialize Called");
        }
        byte[] bArr = this.h;
        if (bArr != null && bArr.length != 0) {
            C2608a c2608a = new C2608a(bArr, this.d.a, this.e);
            this.j.d();
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.n, null, null, new C3137ub(c2608a, this, null), 3, null);
        } else {
            C3239y9 c3239y10 = this.e;
            if (c3239y10 != null) {
                c3239y10.b("AUM-LoadResponseState", "Empty response on Load");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    public abstract void a(AdResponse adResponse);

    @Override // com.inmobi.media.Bj
    public final void c() {
        N3.a(this.n);
    }

    @Override // com.inmobi.media.InterfaceC3033qa
    public final void e() {
        a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2138)), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.b("AUM-LoadResponseState", "onDestroy");
        }
        this.l.a(new C3261z5(null, this.j, this.i), this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3163vb(byte[] bArr, C2998p1 c2998p1, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(c2998p1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, MQgzfL.LMXZFMPEWYbmZrr);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.h = bArr;
        this.i = c2998p1;
        this.j = abstractC3101t1;
        this.k = uc;
        this.l = nc;
        this.m = new X(this.f, this.g);
        this.n = X4.a(this.b);
    }

    public final void a(Map map, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.b("AUM-LoadResponseState", "transitionToLoadDroppedState " + map);
        }
        this.l.a(new U6(map, inMobiAdRequestStatus, this.j, this.i, this.k, this.l), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.b("AUM-LoadResponseState", "transitionToLoadDroppedState 2143");
        }
        this.l.a(new C3034qb((short) 2143, inMobiAdRequestStatus, this.i, this.k, this.l), this);
    }
}
