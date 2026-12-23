package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C3087sd;

/* JADX INFO: renamed from: com.inmobi.media.sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3087sd extends AbstractC3206x2 {
    public final C3113td h;
    public final InterfaceC1049p2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3087sd(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Tn tn, Wn wn, com.dev47apps.obsdroidcam.T8 t8) {
        super(interfaceC2206gwGPDjtfZsNJM, tn, wn, t8);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tn, "viewabilityModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wn, "viewabilityCriteria");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "windowObserver");
        this.h = new C3113td(new C2865jo(wn.b, wn.c), this.g.c);
        this.i = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.HB
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3087sd.a(this.f16973hKqkFVOX);
            }
        });
    }

    public static final C2633ao a(C3087sd c3087sd) {
        C3113td c3113td = c3087sd.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3113td, "viewabilityTrackerView");
        return new C2633ao(new Ng(c3087sd.a, new Pg(c3087sd.b.a), c3113td), new C2685co(c3087sd.a, c3087sd.b.d));
    }

    @Override // com.inmobi.media.AbstractC3206x2
    public final C2633ao c() {
        return (C2633ao) this.i.getValue();
    }
}
