package com.inmobi.media;

import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Sc implements Qo, InterfaceC2737f {
    public final Rc a;
    public final Wc b;

    public Sc(Rc rc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        this.a = rc;
        this.b = new Wc(rc);
    }

    public final void a() {
        Bj bj = this.b.c;
        He he = bj instanceof He ? (He) bj : null;
        if (he != null) {
            InterfaceC3213x9 interfaceC3213x9L = he.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "takeAction");
            }
            ((C3191wd) he.b.p.getValue()).b();
        }
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        return Po.a(this.a.a, d);
    }

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        return Po.a(this.a.a, i, d);
    }

    @Override // com.inmobi.media.InterfaceC2737f
    public final Object a(vIEcrQTn viecrqtn) {
        Object objA = this.b.a(viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
