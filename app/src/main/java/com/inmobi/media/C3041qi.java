package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3041qi implements B {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C3041qi(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str, "onAdScreenDisplayFailed");
        }
        this.a.getListener().c();
    }

    public final void b() {
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str, "onAdScreenDisplayed");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi.b == 0) {
            gestureDetectorOnGestureListenerC3222xi.Q = false;
        }
        gestureDetectorOnGestureListenerC3222xi.getListener().f(this.a);
    }
}
