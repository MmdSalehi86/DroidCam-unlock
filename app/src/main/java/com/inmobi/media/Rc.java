package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class Rc {
    public final C3203x a;
    public final InMobiJsonResponse b;
    public final Nc c;
    public final Vc d;
    public Kl e;
    public final InterfaceC1049p2 f;
    public final InterfaceC1049p2 g;

    public static final C3242yc a(Rc rc) {
        C2998p1 c2998p1 = rc.d.a.a;
        return new C3242yc(c2998p1.b, c2998p1.e, c2998p1.c);
    }

    public static final Qc b(Rc rc) {
        return (Qc) rc.d.b.getValue();
    }

    public Rc(C3203x c3203x, InMobiJsonResponse inMobiJsonResponse, Nc nc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, SnuEYR.qAkxwB);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "inMobiJsonResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "adUnitCallback");
        this.a = c3203x;
        this.b = inMobiJsonResponse;
        this.c = nc;
        this.d = new Vc(c3203x);
        this.f = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.He
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Rc.b(this.f16981hKqkFVOX);
            }
        });
        this.g = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Ie
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Rc.a(this.f17020hKqkFVOX);
            }
        });
    }
}
