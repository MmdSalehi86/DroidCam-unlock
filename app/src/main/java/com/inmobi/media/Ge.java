package com.inmobi.media;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.vungle.ads.internal.util.fsu.Rmgpdv;

/* JADX INFO: loaded from: classes3.dex */
public final class Ge extends Mi implements InterfaceC3070rm, InterfaceC2656bl {
    public final Sc f;
    public final C3203x g;
    public final PublisherCallbacks h;
    public final Ej i;

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void a(boolean z) {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "onAudioStateChanged " + z);
        }
        X4.a(k(), new C3140ue(this, z, null));
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void b() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "onVideoPaused");
        }
        X4.a(k(), new C3218xe(this, null));
    }

    @Override // com.inmobi.media.InterfaceC2656bl
    public final void d() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "unTrackViews - stopping view tracking");
        }
        this.i.a(new Le(this.f, this.g, this.h, this.i), this);
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void f() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "onVideoStarted");
        }
        X4.a(k(), new C3270ze(this, null));
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void h() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "onVideoCompleted");
        }
        X4.a(k(), new C3192we(this, null));
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void i() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeRenderedState", "onVideoResumed");
        }
        X4.a(k(), new C3244ye(this, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ge(Sc sc, C3203x c3203x, PublisherCallbacks publisherCallbacks, Ej ej) {
        super(sc, c3203x, publisherCallbacks, ej);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sc, "adUnit");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ej, Rmgpdv.aUnVjJyaXY);
        this.f = sc;
        this.g = c3203x;
        this.h = publisherCallbacks;
        this.i = ej;
    }
}
