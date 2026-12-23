package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3248yi extends E2 {
    public final Hi f;
    public final InterfaceC1907DjtfZs g;
    public boolean h;
    public final String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3248yi(Hi hi, InterfaceC3213x9 interfaceC3213x9, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        super(interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onRenderViewProcessGone");
        this.f = hi;
        this.g = interfaceC1907DjtfZs;
        this.i = "redirect";
    }

    public final boolean a(WebView webView, String str) {
        boolean z;
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "onShouldOverrideUrlLoading  - url - " + str);
        }
        if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webView;
            z = true;
            if (!gestureDetectorOnGestureListenerC3222xi.a()) {
                gestureDetectorOnGestureListenerC3222xi.a(this.i);
                return true;
            }
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("RenderViewClient", "Placement type:  " + ((int) gestureDetectorOnGestureListenerC3222xi.getPlacementType()) + "  url:" + str);
            }
            a(gestureDetectorOnGestureListenerC3222xi, str);
        } else {
            z = false;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.a;
        if (interfaceC3213x11 != null) {
            ((C3239y9) interfaceC3213x11).a("RenderViewClient", "Override URL loading :" + str + " returned " + z);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "Resource loading:" + str);
        }
        if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webView;
            String url = gestureDetectorOnGestureListenerC3222xi.getUrl();
            if (str == null || url == null || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(url, "file:", false, 2, null)) {
                return;
            }
            a(gestureDetectorOnGestureListenerC3222xi);
        }
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Xh xh;
        Hi hi = this.f;
        if (hi != null) {
            Map mapA = hi.a();
            long j = hi.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = hi.a("WebViewLoadFinished");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "Page load finished:" + str);
        }
        if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webView;
            a(gestureDetectorOnGestureListenerC3222xi);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Loading", gestureDetectorOnGestureListenerC3222xi.A)) {
                gestureDetectorOnGestureListenerC3222xi.h("window.imaiview.broadcastEvent('ready');");
                gestureDetectorOnGestureListenerC3222xi.h("window.mraidview.broadcastEvent('ready');");
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3144ui(gestureDetectorOnGestureListenerC3222xi, null), 3, null);
            }
        }
        InterfaceC3213x9 interfaceC3213x10 = this.a;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
        }
        InterfaceC3213x9 interfaceC3213x11 = this.a;
        if (interfaceC3213x11 == null || (xh = ((C3239y9) interfaceC3213x11).a) == null) {
            return;
        }
        xh.a();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Xh xh;
        Hi hi = this.f;
        if (hi != null) {
            Map mapA = hi.a();
            long j = hi.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            String strA = hi.a("PageStarted");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "Page load started:" + str);
        }
        if (webView instanceof GestureDetectorOnGestureListenerC3222xi) {
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a("RenderViewClient", "Page load started renderview: " + ((GestureDetectorOnGestureListenerC3222xi) webView).getMarkupType());
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webView;
            a(gestureDetectorOnGestureListenerC3222xi);
            gestureDetectorOnGestureListenerC3222xi.setAndUpdateViewState("Loading");
        }
        InterfaceC3213x9 interfaceC3213x11 = this.a;
        if (interfaceC3213x11 != null) {
            ((C3239y9) interfaceC3213x11).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
        }
        InterfaceC3213x9 interfaceC3213x12 = this.a;
        if (interfaceC3213x12 == null || (xh = ((C3239y9) interfaceC3213x12).a) == null) {
            return;
        }
        xh.a();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "description");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "failingUrl");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("RenderViewClient", "OnReceivedError - errorCode - " + i + ", description - " + str + ", url - " + str2);
        }
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("RenderViewClient", "ReceivedHttpError - error - " + (webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null) + ", statusCode - " + (webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null) + " url - " + (webResourceRequest != null ? webResourceRequest.getUrl() : null) + " isMainFrame - " + (webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("RenderViewClient", "onReceivedSSLError - error - " + (sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null) + " - url - " + (sslError != null ? sslError.getUrl() : null));
        }
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(renderProcessGoneDetail, "detail");
        if (Build.VERSION.SDK_INT >= 26) {
            InterfaceC3213x9 interfaceC3213x9 = this.a;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).c("RenderViewClient", "onRenderProcessGone detail did crash- " + renderProcessGoneDetail.didCrash() + " priority - " + renderProcessGoneDetail.rendererPriorityAtExit());
            }
            this.g.invoke(Boolean.valueOf(renderProcessGoneDetail.didCrash()));
        } else {
            InterfaceC3213x9 interfaceC3213x10 = this.a;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).c("RenderViewClient", "onRenderProcessGone");
            }
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        WebResourceResponse webResourceResponseA = Do.a(webResourceRequest, this.a);
        return webResourceResponseA == null ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseA;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "shouldOverrideUrlLoading Called");
        }
        F5.a.getClass();
        if (!F5.x()) {
            return false;
        }
        String string = webResourceRequest.getUrl().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return a(webView, string);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceError, "error");
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        F5.a.getClass();
        if (F5.z()) {
            InterfaceC3213x9 interfaceC3213x9 = this.a;
            if (interfaceC3213x9 != null) {
                int errorCode = webResourceError.getErrorCode();
                CharSequence description = webResourceError.getDescription();
                ((C3239y9) interfaceC3213x9).b("RenderViewClient", "OnReceivedError - errorCode - " + errorCode + ", description - " + ((Object) description) + ", url - " + webResourceRequest.getUrl() + ", method - " + webResourceRequest.getMethod() + ", isMainFrame - " + webResourceRequest.isForMainFrame());
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.a;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).b("RenderViewClient", "OnReceivedError ");
        }
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        WebResourceResponse webResourceResponseA = Do.a(str, this.a);
        return webResourceResponseA == null ? super.shouldInterceptRequest(webView, str) : webResourceResponseA;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "shouldOverrideUrlLoading Called " + str);
        }
        return a(webView, str);
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "Override URL loading :" + str);
        }
        gestureDetectorOnGestureListenerC3222xi.s();
        C2775gb c2775gbA = C2801hb.a(gestureDetectorOnGestureListenerC3222xi.getLandingPageHandler(), this.i, (String) null, str, (C2904lb) null, 24);
        InterfaceC3213x9 interfaceC3213x10 = this.a;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("RenderViewClient", "Current Index :" + gestureDetectorOnGestureListenerC3222xi.copyBackForwardList().getCurrentIndex() + " Original Url :" + gestureDetectorOnGestureListenerC3222xi.getOriginalUrl() + " URL: " + str);
        }
        InterfaceC3213x9 interfaceC3213x11 = this.a;
        if (interfaceC3213x11 != null) {
            ((C3239y9) interfaceC3213x11).c("RenderViewClient", "landingPage process result - " + c2775gbA.a);
        }
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        if (this.h || gestureDetectorOnGestureListenerC3222xi.e) {
            return;
        }
        this.h = true;
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
        }
        gestureDetectorOnGestureListenerC3222xi.h(gestureDetectorOnGestureListenerC3222xi.getMraidJsString());
    }
}
