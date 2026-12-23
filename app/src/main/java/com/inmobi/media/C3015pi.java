package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.pi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3015pi {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C3015pi(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a(C2849j8 c2849j8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2849j8, "error");
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HtmlVideoPlayer", "onVideoLoadFailed " + ((int) c2849j8.b));
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        EnumC3212x8 enumC3212x8 = EnumC3212x8.VIDEO_PLAYBACK_ERROR;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2849j8, "obj");
        gestureDetectorOnGestureListenerC3222xi.a(enumC3212x8, AbstractC3240ya.a(c2849j8, c2849j8.getClass()));
    }
}
