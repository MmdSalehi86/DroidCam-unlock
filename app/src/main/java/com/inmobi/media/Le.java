package com.inmobi.media;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;

/* JADX INFO: loaded from: classes3.dex */
public final class Le implements Bj, Ih, I, InterfaceC2763g {
    public final Sc a;
    public final C3203x b;
    public final PublisherCallbacks c;
    public final Ej d;

    public Le(Sc sc, C3203x c3203x, PublisherCallbacks publisherCallbacks, Ej ej) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sc, "adUnit");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ej, "stateMachine");
        this.a = sc;
        this.b = c3203x;
        this.c = publisherCallbacks;
        this.d = ej;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        C3239y9 c3239y9 = this.b.a.c;
        if (c3239y9 != null) {
            c3239y9.a("AUM-NativeUnTrackedState", "Initialize Called");
        }
        this.a.b.d();
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.I
    public final void g() {
        C3239y9 c3239y9 = this.b.a.c;
        if (c3239y9 != null) {
            c3239y9.a("AUM-NativeUnTrackedState", "onAdDisplayed");
        }
        this.d.a(new Ge(this.a, this.b, this.c, this.d), this);
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        this.d.a(new C3261z5(this.a, null, this.b), this);
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        C3239y9 c3239y9 = this.b.a.c;
        if (c3239y9 != null) {
            c3239y9.a("AUM-NativeUnTrackedState", "registerViewForTracking");
        }
        Sc sc = this.a;
        sc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        sc.b.a(inMobiNativeViewData);
    }
}
