package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ r a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r rVar) {
        super(0);
        this.a = rVar;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        com.vungle.ads.internal.ui.z zVar = this.a.d;
        WebView webView = zVar.m;
        if (webView != null) {
            zVar.a(webView, "window.vungle.mraidBridgeExt.notifyPresentAppStoreFailed(0)");
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
