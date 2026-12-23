package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;

/* JADX INFO: loaded from: classes3.dex */
public final class Rn implements View.OnAttachStateChangeListener {
    public final /* synthetic */ InterfaceC1203sd a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;

    public Rn(InterfaceC1203sd interfaceC1203sd, View view, ViewGroup viewGroup) {
        this.a = interfaceC1203sd;
        this.b = view;
        this.c = viewGroup;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "v");
        this.a.mo21371zyhKqkFVOX(Boolean.valueOf(Un.a(this.b, this.c)));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "v");
        this.a.mo21371zyhKqkFVOX(Boolean.FALSE);
    }
}
