package com.inmobi.media;

import androidx.media3.database.KFkI.NSeizlmZ;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: renamed from: com.inmobi.media.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3034qb extends AbstractC2999p2 {
    public final short d;
    public final InMobiAdRequestStatus e;
    public final Uc f;

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9C = this.b.c();
        if (interfaceC3213x9C != null) {
            short s = this.d;
            ((C3239y9) interfaceC3213x9C).b("AUM-LoadDroppedState", "Initialize Called " + ((int) s) + " " + this.e.getStatusCode() + " " + this.e.getMessage());
        }
        X4.a(this.b.a(), new C3008pb(this, null));
        C2919m0 c2919m0B = this.b.b();
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0B.a, null, null, new C2764g0(c2919m0B, this.d, null), 3, null);
        AbstractC3101t1 abstractC3101t1 = this.a;
        if (abstractC3101t1 != null) {
            abstractC3101t1.a();
        }
        j();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3034qb(short s, InMobiAdRequestStatus inMobiAdRequestStatus, C2998p1 c2998p1, Uc uc, Nc nc) {
        super(null, c2998p1, nc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, NSeizlmZ.HhgsnbhRdPYGDOH);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.d = s;
        this.e = inMobiAdRequestStatus;
        this.f = uc;
    }
}
