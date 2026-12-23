package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class Vc {
    public final C3203x a;
    public final InterfaceC1049p2 b;

    public Vc(C3203x c3203x) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        this.a = c3203x;
        this.b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Pp
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Vc.a(this.f17561hKqkFVOX);
            }
        });
    }

    public static final Qc a(Vc vc) {
        C3203x c3203x = vc.a;
        return new Qc(c3203x.b, c3203x.a.d);
    }
}
