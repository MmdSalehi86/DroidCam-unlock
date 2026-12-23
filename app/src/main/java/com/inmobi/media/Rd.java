package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class Rd extends AbstractC3206x2 {
    public final Td h;
    public final InterfaceC1049p2 i;

    /* JADX WARN: Illegal instructions before constructor call */
    public Rd(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, S5 s5, com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s5, "displayMRC50Model");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "windowObserver");
        Tn tn = s5.a;
        Wn wn = s5.b;
        super(interfaceC2206gwGPDjtfZsNJM, tn, wn, t8);
        this.h = new Td(new C2865jo(wn.b, wn.c), this.g.c);
        this.i = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Je
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Rd.a(this.f17118hKqkFVOX);
            }
        });
    }

    public static final C2633ao a(Rd rd) {
        Td td = rd.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(td, "viewabilityTrackerView");
        return new C2633ao(new Ng(rd.a, new Pg(rd.b.a), td), new C2685co(rd.a, rd.b.d));
    }

    @Override // com.inmobi.media.AbstractC3206x2
    public final C2633ao c() {
        return (C2633ao) this.i.getValue();
    }
}
