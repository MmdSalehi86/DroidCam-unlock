package com.inmobi.media;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
public final class Mo extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        return No.a(webView, renderProcessGoneDetail, "safe_web_view");
    }
}
