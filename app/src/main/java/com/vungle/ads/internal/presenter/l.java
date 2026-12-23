package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ r a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, long j, long j2) {
        super(0);
        this.a = rVar;
        this.b = j;
        this.c = j2;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        com.vungle.ads.internal.ui.z zVar = this.a.d;
        long j = this.b;
        long j2 = this.c;
        WebView webView = zVar.m;
        if (webView != null) {
            zVar.a(webView, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + j + '-' + j2 + ')');
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
