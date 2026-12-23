package com.inmobi.media;

import android.os.SystemClock;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;

/* JADX INFO: loaded from: classes3.dex */
public final class Cd extends AbstractC3229y implements Ih, Bj, I, InterfaceC2763g {
    public final Sc b;
    public final C3203x c;
    public final AbstractC3101t1 d;
    public final Nc e;
    public final C3011pe f;
    public final C3203x g;
    public final Sc h;
    public final Uc i;
    public final Nc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cd(C3011pe c3011pe, C3203x c3203x, Sc sc, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(c3203x);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3011pe, "nativePubData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sc, "adUnit");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sc, "adUnit");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.b = sc;
        this.c = c3203x;
        this.d = abstractC3101t1;
        this.e = nc;
        this.f = c3011pe;
        this.g = c3203x;
        this.h = sc;
        this.i = uc;
        this.j = nc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a(SqRlGGiSd.ESmnHClYrGbIE, "Initialize Called - ad ready for display");
        }
        InterfaceC3213x9 interfaceC3213x9L2 = l();
        if (interfaceC3213x9L2 != null) {
            ((C3239y9) interfaceC3213x9L2).a("AUM-LoadedState", "Initialize Called");
        }
        this.d.e();
        C2661c0 c2661c0 = this.a.a.d;
        c2661c0.getClass();
        c2661c0.g = SystemClock.elapsedRealtime();
        X4.a(k(), new Bd(this, null));
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.I
    public final void g() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadedState", "onAdDisplayed");
        }
        InterfaceC3213x9 interfaceC3213x9L2 = l();
        if (interfaceC3213x9L2 != null) {
            ((C3239y9) interfaceC3213x9L2).a("AUM-NativeLoadedState", "transitionToRenderedState - ad is being displayed");
        }
        this.j.a(new Ge(this.h, this.g, this.i, this.j), this);
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-LoadedState", "onDestroy");
        }
        this.e.a(new C3261z5(this.b, this.d, this.c), this);
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeLoadedState", "registerViewForTracking - delegating to ad unit");
        }
        Sc sc = this.h;
        sc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        sc.b.a(inMobiNativeViewData);
    }
}
