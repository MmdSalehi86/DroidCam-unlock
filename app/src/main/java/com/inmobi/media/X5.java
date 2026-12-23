package com.inmobi.media;

import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class X5 extends To {
    public final /* synthetic */ RelativeLayout.LayoutParams a;

    public X5(RelativeLayout.LayoutParams layoutParams) {
        this.a = layoutParams;
    }

    @Override // com.inmobi.media.To
    public final void a(Tf tf, Vo vo) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vo, "finalInsets");
        N3.a(vo, this.a, tf);
    }
}
