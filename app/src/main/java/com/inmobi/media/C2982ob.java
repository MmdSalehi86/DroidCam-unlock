package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C2982ob;

/* JADX INFO: renamed from: com.inmobi.media.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2982ob extends AbstractC3101t1 {
    public final C2998p1 b;
    public final Nc c;
    public InterfaceC0912m0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2982ob(C2998p1 c2998p1, Nc nc) {
        super(c2998p1);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.b = c2998p1;
        this.c = nc;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2982ob c2982ob) {
        c2982ob.c.e();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC3101t1
    public final void b() {
        g();
    }

    @Override // com.inmobi.media.AbstractC3101t1
    public final void d() {
        g();
    }

    @Override // com.inmobi.media.AbstractC3101t1
    public final void e() {
        P6.a(this.d);
        this.d = null;
    }

    public final void g() {
        long j = this.a.c;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = this.b.e;
        gwGPDjtfZ gwgpdjtfz = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.AA
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2982ob.a(this.f16480hKqkFVOX);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "timeOutCallback");
        this.d = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new Rk(j, gwgpdjtfz, null), 3, null);
    }

    @Override // com.inmobi.media.AbstractC3101t1
    public final void a() {
        P6.a(this.d);
        this.d = null;
    }
}
