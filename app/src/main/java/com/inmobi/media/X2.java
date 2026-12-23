package com.inmobi.media;

/* JADX INFO: loaded from: classes3.dex */
public final class X2 {
    public final /* synthetic */ Y2 a;

    public X2(Y2 y2) {
        this.a = y2;
    }

    public final void a(boolean z) {
        C2833ii c2833ii;
        if (z && (c2833ii = (C2833ii) this.a.i.get()) != null) {
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            c2833ii.a(C2705di.a("IN_NATIVE_BROWSER", "onInteraction"));
        }
        C2833ii c2833ii2 = (C2833ii) this.a.i.get();
        if (c2833ii2 != null) {
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            c2833ii2.a(C2705di.a("IN_NATIVE_BROWSER", "onClose"));
        }
    }
}
