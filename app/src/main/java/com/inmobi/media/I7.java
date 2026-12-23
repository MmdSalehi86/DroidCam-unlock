package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class I7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ V7 b;

    public I7(View view, V7 v7) {
        this.a = view;
        this.b = v7;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        this.a.removeOnAttachStateChangeListener(this);
        InterfaceC3213x9 interfaceC3213x9 = this.b.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("HtmlMediaPlayer", "inflate: MediaPlayerLayout is attached to window");
        }
        this.b.a(C3238y8.a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
    }
}
