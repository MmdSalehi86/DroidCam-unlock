package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class Ko extends WebView {
    public boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ko(Context context) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.a = true;
        super.destroy();
    }
}
