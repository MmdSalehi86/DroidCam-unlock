package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class U6 extends AbstractC2999p2 {
    public final Map d;
    public final InMobiAdRequestStatus e;
    public final Uc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U6(Map map, InMobiAdRequestStatus inMobiAdRequestStatus, AbstractC3101t1 abstractC3101t1, C2998p1 c2998p1, Uc uc, Nc nc) {
        super(abstractC3101t1, c2998p1, nc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "payload");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "inMobiAdRequestStatus");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.d = map;
        this.e = inMobiAdRequestStatus;
        this.f = uc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9C = this.b.c();
        if (interfaceC3213x9C != null) {
            ((C3239y9) interfaceC3213x9C).b("AUM-FetchFailedState", "Initialized Called : " + this.d + " " + this.e.getStatusCode() + " " + this.e.getMessage());
        }
        X4.a(this.b.a(), new T6(this, null));
        C2919m0 c2919m0B = this.b.b();
        Map map = this.d;
        c2919m0B.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "payload");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0B.a, null, null, new C2841j0(c2919m0B, map, null), 3, null);
        AbstractC3101t1 abstractC3101t1 = this.a;
        if (abstractC3101t1 != null) {
            abstractC3101t1.a();
        }
        j();
    }
}
