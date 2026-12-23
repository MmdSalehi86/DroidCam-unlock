package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C3175vn;

/* JADX INFO: renamed from: com.inmobi.media.vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3175vn {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final C3002p5 b;
    public final C2839io c;
    public final InterfaceC1049p2 d;

    public C3175vn(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C3002p5 c3002p5, C2839io c2839io) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3002p5, "trackingView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2839io, "config");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = c3002p5;
        this.c = c2839io;
        this.d = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ZC
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3175vn.a(this.f18314hKqkFVOX);
            }
        });
    }

    public static final Ng a(C3175vn c3175vn) {
        C2839io c2839io = c3175vn.c;
        return new Ng(c3175vn.a, new Pg(c3175vn.c.b), new C2891ko(new C2865jo(c2839io.a, c2839io.c), new C3275zj(c3175vn.b, AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl())));
    }
}
