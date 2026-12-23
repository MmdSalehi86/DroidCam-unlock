package com.inmobi.media;

import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;

/* JADX INFO: loaded from: classes3.dex */
public final class Wc extends Ej implements Ih, InterfaceC2656bl, InterfaceC2737f {
    public volatile Bj c;

    /* JADX WARN: Illegal instructions before constructor call */
    public Wc(Rc rc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        C3203x c3203x = rc.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        super(c3203x.a.e);
        this.c = new C2803hd(rc, this);
    }

    @Override // com.inmobi.media.Ej
    public final Bj a() {
        return this.c;
    }

    @Override // com.inmobi.media.InterfaceC2656bl
    public final void d() {
        Bj bj = this.c;
        InterfaceC2656bl interfaceC2656bl = bj instanceof InterfaceC2656bl ? (InterfaceC2656bl) bj : null;
        if (interfaceC2656bl != null) {
            interfaceC2656bl.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC2737f
    public final Object a(vIEcrQTn viecrqtn) {
        Bj bj = this.c;
        InterfaceC2737f interfaceC2737f = bj instanceof InterfaceC2737f ? (InterfaceC2737f) bj : null;
        if (interfaceC2737f == null) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Object objA = interfaceC2737f.a(viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        Bj bj = this.c;
        Ih ih = bj instanceof Ih ? (Ih) bj : null;
        if (ih != null) {
            ih.a(inMobiNativeViewData);
        }
    }

    @Override // com.inmobi.media.Ej
    public final void a(Bj bj) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bj, "<set-?>");
        this.c = bj;
    }
}
