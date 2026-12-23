package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ WebView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WebView webView) {
        super(0);
        this.a = webView;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onRenderProcessGone url: ");
        WebView webView = this.a;
        sbA.append(webView != null ? webView.getUrl() : null);
        return sbA.toString();
    }
}
