package com.inmobi.media;

import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;

/* JADX INFO: loaded from: classes3.dex */
public final class Yo implements View.OnAttachStateChangeListener {
    public final /* synthetic */ InterfaceC1203sd a;

    public Yo(InterfaceC1203sd interfaceC1203sd) {
        this.a = interfaceC1203sd;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "v");
        this.a.mo21371zyhKqkFVOX(Boolean.TRUE);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "v");
        this.a.mo21371zyhKqkFVOX(Boolean.FALSE);
    }
}
