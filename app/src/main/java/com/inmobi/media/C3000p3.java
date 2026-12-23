package com.inmobi.media;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.dev47apps.obsdroidcam.C0365Ye;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3000p3 extends WebViewClient {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ C0365Ye b;
    public final /* synthetic */ C3026q3 c;
    public final /* synthetic */ Z2 d;

    public C3000p3(AtomicBoolean atomicBoolean, C0365Ye c0365Ye, C3026q3 c3026q3, Z2 z2) {
        this.a = atomicBoolean;
        this.b = c0365Ye;
        this.c = c3026q3;
        this.d = z2;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C3026q3.a(this.a, this.b, this.c, this.d, true);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "description");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "failingUrl");
        C3026q3.a(this.a, this.b, this.c, this.d, false);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceResponse, "errorResponse");
        C3026q3.a(this.a, this.b, this.c, this.d, false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(renderProcessGoneDetail, "detail");
        C3026q3.a(this.a, this.b, this.c, this.d, false);
        return No.a(webView, renderProcessGoneDetail, "click_mgr");
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        return (this.d.d || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(webResourceRequest.getUrl().toString(), this.d.b)) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceError, "error");
        C3026q3.a(this.a, this.b, this.c, this.d, false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        Z2 z2 = this.d;
        return (z2.d || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, z2.b)) ? false : true;
    }
}
