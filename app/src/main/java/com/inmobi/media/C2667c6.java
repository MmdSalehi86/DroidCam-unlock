package com.inmobi.media;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.C2667c6;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2667c6 extends E2 {
    public final String f;
    public final gwGPDjtfZ g;
    public final InterfaceC1907DjtfZs h;
    public final InterfaceC1999vIEcrQ i;
    public final S8 j;
    public C2904lb k;
    public C2852jb l;
    public final C3016pj m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2667c6(String str, gwGPDjtfZ gwgpdjtfz, InterfaceC1907DjtfZs interfaceC1907DjtfZs, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, InterfaceC3213x9 interfaceC3213x9, S8 s8, long j) {
        super(interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "onUserLandingCompleted");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onLpLifecycleEvent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "fireLandingPageTracker");
        this.f = str;
        this.g = gwgpdjtfz;
        this.h = interfaceC1907DjtfZs;
        this.i = interfaceC1999vIEcrQ;
        this.j = s8;
        this.m = new C3016pj(j, interfaceC3213x9, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Cu
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C2667c6.a(this.f16646hKqkFVOX, (String) obj);
            }
        });
    }

    public final boolean a(WebView webView, String str) {
        String str2;
        Integer num;
        int i;
        InterfaceC2641b6 interfaceC2641b6;
        InterfaceC3277zl userLeftApplicationListener;
        if (this.e.get()) {
            return true;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onShouldOverrideUrlLoading: " + str);
        }
        C3016pj c3016pj = this.m;
        if (!c3016pj.f) {
            c3016pj.g = EnumC2964nj.REDIRECTING;
        }
        c3016pj.h = true;
        c3016pj.a();
        if (webView instanceof D2) {
            str2 = str;
            C2775gb c2775gbA = C2801hb.a(((D2) webView).getLandingPageHandler(), this.f, (String) null, str2, this.k, 16);
            num = c2775gbA.b;
            i = c2775gbA.a;
        } else {
            str2 = str;
            num = null;
            i = 0;
        }
        if (i == 0) {
            C3016pj c3016pj2 = this.m;
            c3016pj2.getClass();
            c3016pj2.g = EnumC2964nj.RESOLVE_IN_WEB_VIEW;
            return false;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                return false;
            }
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 10);
            C2852jb c2852jb = this.l;
            if (c2852jb != null) {
                c2852jb.a(3, false, str2, numValueOf);
            }
            return true;
        }
        C3016pj c3016pj3 = this.m;
        c3016pj3.getClass();
        c3016pj3.g = EnumC2964nj.EXTERNAL;
        boolean z = webView instanceof C2693d6;
        if (z) {
            ViewParent parent = ((C2693d6) webView).getParent();
            if ((parent instanceof Y5) && (userLeftApplicationListener = ((Y5) parent).getUserLeftApplicationListener()) != null) {
                userLeftApplicationListener.a();
            }
        }
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.h;
        C2705di c2705di = GestureDetectorOnGestureListenerC3222xi.g1;
        String str3 = this.f;
        c2705di.getClass();
        interfaceC1907DjtfZs.invoke(C2705di.a(str3, "onNavigatingAway"));
        a(webView);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
        Uri uri = Uri.parse(str2);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uri, "Uri.parse(this)");
        if (!F3.a(uri) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("play.google.com", uri.getHost()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("market.android.com", uri.getHost()) || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("market", uri.getScheme())) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else if (z) {
                ViewParent parent2 = ((C2693d6) webView).getParent();
                if ((parent2 instanceof Y5) && (interfaceC2641b6 = ((Y5) parent2).d) != null) {
                    V8.a(((U8) interfaceC2641b6).a);
                }
            }
            S8 s8 = this.j;
            if (s8 != null) {
                ((C2911li) s8).a.x();
            }
        }
        a(this, 2, false, str2, 8);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        String str2;
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onPageCommitVisible: " + str);
        }
        C3016pj c3016pj = this.m;
        if (c3016pj.f || c3016pj.a <= 0) {
            str2 = str;
        } else {
            long j = c3016pj.e;
            c3016pj.a();
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = c3016pj.d;
            C2990oj c2990oj = new C2990oj(c3016pj, j, str, webView, null);
            str2 = str;
            c3016pj.i = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, c2990oj, 3, null);
        }
        a(this, 4, true, str2, 8);
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onPageFinished: " + str);
        }
        a(this, 2, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C3016pj c3016pj = this.m;
        if (!c3016pj.f && c3016pj.a > 0) {
            c3016pj.e++;
            c3016pj.f = false;
            c3016pj.g = EnumC2964nj.LOADING;
            c3016pj.h = false;
            c3016pj.a();
        }
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onPageStarted: " + str);
        }
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.h;
        C2705di c2705di = GestureDetectorOnGestureListenerC3222xi.g1;
        String str2 = this.f;
        c2705di.getClass();
        interfaceC1907DjtfZs.invoke(C2705di.a(str2, "onPageStart"));
        a(this, 1, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "description");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "failingUrl");
        Integer numValueOf = Integer.valueOf(i);
        C2852jb c2852jb = this.l;
        if (c2852jb != null) {
            c2852jb.a(3, false, str2, numValueOf);
        }
        C3016pj c3016pj = this.m;
        c3016pj.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("RECEIVED_ERROR", "reason");
        c3016pj.a("RECEIVED_ERROR", str2);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onReceivedError: " + str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        C3016pj c3016pj = this.m;
        String string = webResourceRequest.getUrl().toString();
        c3016pj.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("RECEIVED_HTTP_ERROR", "reason");
        c3016pj.a("RECEIVED_HTTP_ERROR", string);
    }

    @Override // com.inmobi.media.E2, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(renderProcessGoneDetail, "detail");
        boolean zOnRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (Build.VERSION.SDK_INT >= 26) {
            C2852jb c2852jb = this.l;
            if (c2852jb != null) {
                c2852jb.a(3, true, null, 8007);
            }
            Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("source", "embedded_browser"), AbstractC1393wn.m21734zyhKqkFVOX("isCrashed", Boolean.valueOf(renderProcessGoneDetail.didCrash())));
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("WebViewRenderProcessGoneEvent", mapM19178lCixm, EnumC3276zk.SDK);
        }
        C3016pj c3016pj = this.m;
        String url = webView.getUrl();
        c3016pj.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("RENDER_PROCESS_GONE", "reason");
        c3016pj.a("RENDER_PROCESS_GONE", url);
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        Uri url;
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        F5.a.getClass();
        if (!F5.x()) {
            return false;
        }
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
            string = "";
        }
        if (webView == null || string.length() <= 0) {
            return false;
        }
        return a(webView, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (webView == null || str == null) {
            return false;
        }
        return a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceError, "error");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("EmbeddedBrowserViewClient", "onReceivedError: " + webResourceRequest.getUrl());
        }
        if (webResourceRequest.isForMainFrame()) {
            Integer numValueOf = Integer.valueOf(webResourceError.getErrorCode());
            String string = webResourceRequest.getUrl().toString();
            C2852jb c2852jb = this.l;
            if (c2852jb != null) {
                c2852jb.a(3, true, string, numValueOf);
            }
            C3016pj c3016pj = this.m;
            String string2 = webResourceRequest.getUrl().toString();
            c3016pj.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("RECEIVED_ERROR", "reason");
            c3016pj.a("RECEIVED_ERROR", string2);
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2667c6 c2667c6, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "reason");
        S8 s8 = c2667c6.j;
        if (s8 != null) {
            C2911li c2911li = (C2911li) s8;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "reason");
            if (c2911li.a.getFullScreenActivity() instanceof InMobiAdActivity) {
                Activity fullScreenActivity = c2911li.a.getFullScreenActivity();
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(fullScreenActivity, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                ((InMobiAdActivity) fullScreenActivity).a(str);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static void a(C2667c6 c2667c6, int i, boolean z, String str, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        C2852jb c2852jb = c2667c6.l;
        if (c2852jb != null) {
            c2852jb.a(i, z, str, null);
        }
    }
}
