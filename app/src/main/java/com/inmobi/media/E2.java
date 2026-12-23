package com.inmobi.media;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.emoji2.fD.IlwauBJaofeFM;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E2 extends WebViewClient {
    public final InterfaceC3213x9 a;
    public boolean c;
    public boolean d;
    public int b = -1;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public E2(InterfaceC3213x9 interfaceC3213x9) {
        this.a = interfaceC3213x9;
    }

    public final void a(WebView webView) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        this.e.set(true);
        webView.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᤛõᛚeヲUḄÈᝅÉᖗÚ㲾zㅪûᱡy㪙ÅⰏÃညÄᴾïⱒÝ㜌hあô㥓K㼜ÏⅢÂⲽq㐉ÍὒkᆀF㚵VὗçቱO㰀ÕⶓØ㸿X
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.E2.a(this.f21405hKqkFVOX);
            }
        }, 1000L);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (this.d) {
            this.d = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(renderProcessGoneDetail, "detail");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        Xb.a((byte) 1, "BaseWebViewClient", "WebView crash detected, destroying ad");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("BaseWebViewClient", "onRenderProcessGone - WebView crash detected, destroying ad ");
        }
        webView.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        int i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        F5.a.getClass();
        if (!F5.x() && -1 != (i = this.b)) {
            if (i > 0) {
                this.b = i - 1;
            } else if (!this.c) {
                new Handler(Looper.getMainLooper()).post(new Ue(webView));
                this.c = true;
                if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
                    ((GestureDetectorOnGestureListenerC3222xi) webView).G();
                }
            }
        }
        WebResourceResponse webResourceResponseA = Do.a(str, this.a);
        return webResourceResponseA == null ? super.shouldInterceptRequest(webView, str) : webResourceResponseA;
    }

    public static final void a(E2 e2) {
        e2.e.set(false);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, IlwauBJaofeFM.IKjjPvmZIVyoD);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("BaseWebViewClient", "shouldInterceptRequest - url - " + webResourceRequest.getUrl() + ", method - " + webResourceRequest.getMethod() + ", isMainFrame - " + webResourceRequest.isForMainFrame());
        }
        int i = this.b;
        if (-1 != i) {
            if (i > 0) {
                this.b = i - 1;
            } else if (!this.c) {
                new Handler(Looper.getMainLooper()).post(new Ue(webView));
                this.c = true;
                if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
                    ((GestureDetectorOnGestureListenerC3222xi) webView).G();
                }
            }
        }
        WebResourceResponse webResourceResponseA = Do.a(webResourceRequest, this.a);
        return webResourceResponseA == null ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseA;
    }
}
