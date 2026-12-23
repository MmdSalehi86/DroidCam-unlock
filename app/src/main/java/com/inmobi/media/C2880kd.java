package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2880kd implements Bj, InterfaceC2737f {
    public final short a;
    public final InMobiAdRequestStatus b;
    public final Rc c;
    public final Wc d;

    public C2880kd(short s, InMobiAdRequestStatus inMobiAdRequestStatus, Rc rc, Wc wc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wc, "stateMachine");
        this.a = s;
        this.b = inMobiAdRequestStatus;
        this.c = rc;
        this.d = wc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        C3239y9 c3239y9 = this.c.a.a.c;
        if (c3239y9 != null) {
            c3239y9.a("NativeFailedState", "Initialize Called");
        }
        this.c.c.a(this.b, this.a);
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC2737f
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3239y9 c3239y9 = this.c.a.a.c;
        if (c3239y9 != null) {
            c3239y9.a("NativeFailedState", "onDestroy");
        }
        Object objA = this.d.a(new C2829id(), this, (AbstractC1771ixm) viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
