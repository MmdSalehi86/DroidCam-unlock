package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.C0690h1;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Lk;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.O0;
import com.dev47apps.obsdroidcam.Pk;
import com.dev47apps.obsdroidcam.V4;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.m2;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.s1;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends WebViewClient implements com.vungle.ads.internal.util.v {
    public final h0 a;
    public final i3 b;
    public final ExecutorService c;
    public final com.vungle.ads.internal.platform.f d;
    public final com.vungle.ads.internal.load.e e;
    public final Long f;
    public final InterfaceC1049p2 g;
    public boolean h;
    public String i;
    public String j;
    public String k;
    public String l;
    public WebView m;
    public boolean n;
    public com.vungle.ads.internal.ui.view.o o;
    public com.vungle.ads.internal.ui.view.p p;
    public com.vungle.ads.internal.omsdk.f q;
    public Boolean r;
    public final s1 s;
    public final s1 t;
    public final m2 u;

    public /* synthetic */ z(h0 h0Var, i3 i3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar) {
        this(h0Var, i3Var, executorService, fVar, null, null);
    }

    public static final void b(z zVar, WebView webView) throws Throwable {
        N.m18278jtfZsNJMlC(zVar, "this$0");
        com.vungle.ads.internal.load.e eVar = zVar.e;
        if (eVar != null) {
            eVar.b();
        }
        zVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", r.a);
        if (webView == null) {
            return;
        }
        this.m = webView;
        webView.setVisibility(0);
        a();
        if (Build.VERSION.SDK_INT >= 29) {
            webView.setWebViewRenderProcessClient(new o(this.p));
        }
        com.vungle.ads.internal.omsdk.f fVar = this.q;
        if (fVar != null) {
            ((com.vungle.ads.internal.omsdk.e) fVar).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        N.m18278jtfZsNJMlC(str, "description");
        N.m18278jtfZsNJMlC(str2, "failingUrl");
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        String strValueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Http Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.b(strValueOf2) : false) && z2) {
            z = true;
        }
        String str = strValueOf2 + ' ' + strValueOf;
        com.vungle.ads.internal.ui.view.p pVar = this.p;
        if (pVar != null) {
            ((com.vungle.ads.internal.presenter.r) pVar).a(z, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.m = null;
        int i = Build.VERSION.SDK_INT;
        String str = heJnkK.ONcCp;
        if (i < 26) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a(str, new s(webView));
            com.vungle.ads.internal.ui.view.p pVar = this.p;
            if (pVar != null) {
                ((com.vungle.ads.internal.presenter.r) pVar).a(new WebViewRenderingProcessGone("didCrash=true"), true, null);
            }
            return true;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a(str, new t(webView, renderProcessGoneDetail));
        com.vungle.ads.internal.ui.view.p pVar2 = this.p;
        if (pVar2 != null) {
            Boolean boolValueOf = renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null;
            com.vungle.ads.internal.presenter.r rVar = (com.vungle.ads.internal.presenter.r) pVar2;
            boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : true;
            rVar.a(new WebViewRenderingProcessGone("didCrash=" + zBooleanValue), zBooleanValue, null);
        }
        return true;
    }

    public z(h0 h0Var, i3 i3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar, com.vungle.ads.internal.load.e eVar, Long l) {
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        N.m18278jtfZsNJMlC(i3Var, "placement");
        N.m18278jtfZsNJMlC(executorService, "offloadExecutor");
        this.a = h0Var;
        this.b = i3Var;
        this.c = executorService;
        this.d = fVar;
        this.e = eVar;
        this.f = l;
        this.g = AbstractC1274u2.m21561zyhKqkFVOX(p.a);
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET;
        this.s = new s1(sDKMetricType);
        this.t = new s1(sDKMetricType);
        this.u = new m2(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL);
    }

    public static final void c(z zVar, WebView webView) throws Throwable {
        N.m18278jtfZsNJMlC(zVar, "this$0");
        com.vungle.ads.internal.load.e eVar = zVar.e;
        if (eVar != null) {
            eVar.a();
        }
        zVar.a(webView, wpHIHuNE.tHqBBX);
    }

    public final void a(int i) {
        ((com.vungle.ads.internal.util.j) this.g.getValue()).a(this.m, i, new q(this));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String strValueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.b(strValueOf2) : false) && z2) {
            z = true;
        }
        String str = strValueOf2 + ' ' + strValueOf;
        com.vungle.ads.internal.ui.view.p pVar = this.p;
        if (pVar != null) {
            ((com.vungle.ads.internal.presenter.r) pVar).a(z, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws Throwable {
        String scheme;
        String str;
        Object objM17575EcrQTnpuWeUzy;
        Long l;
        long j;
        long jLongValue;
        C0239Ib c0239Ib;
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url == null || (scheme = url.getScheme()) == null) {
            return null;
        }
        Locale locale = Locale.ROOT;
        N.m18281oBRSAaY(locale, "ROOT");
        String lowerCase = scheme.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (lowerCase == null) {
            return null;
        }
        if (!N.m18265EcrQTnpuWeUzy(lowerCase, "http") && !N.m18265EcrQTnpuWeUzy(lowerCase, "https")) {
            return null;
        }
        if (!this.a.B()) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", w.a);
            return null;
        }
        String string = url.toString();
        N.m18281oBRSAaY(string, "uri.toString()");
        com.vungle.ads.internal.model.b bVarA = this.a.a(string);
        String strC = bVarA != null ? bVarA.c() : null;
        if (strC == null || strC.length() == 0) {
            return null;
        }
        File file = new File(strC);
        if (!file.exists()) {
            return null;
        }
        long jB = bVarA.b();
        if (jB <= 0) {
            return null;
        }
        long length = file.length();
        String str2 = webResourceRequest.getRequestHeaders().get("Range");
        this.s.a(str2 + " cached:" + length + ' ' + string);
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.s, this.a.q());
        try {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                if (str2 != null) {
                    str = string;
                    try {
                        if (Mk.m18203OXoBRSAa(str2, "bytes=", false, 2, null)) {
                            List listM18514hKqkFVO = Pk.m18514hKqkFVO(Pk.m18492yhKqkFVOXoB(str2, "bytes="), new String[]{"-"}, false, 0, 6, null);
                            String str3 = (String) AbstractC2183aYbLdHgw.m25148xb13f1487(listM18514hKqkFVO, 0);
                            Long lM18043DjtfZsNJMl = str3 != null ? Lk.m18043DjtfZsNJMl(str3) : null;
                            String str4 = (String) AbstractC2183aYbLdHgw.m25148xb13f1487(listM18514hKqkFVO, 1);
                            Long lM18043DjtfZsNJMl2 = str4 != null ? Lk.m18043DjtfZsNJMl(str4) : null;
                            if (lM18043DjtfZsNJMl == null) {
                                if (lM18043DjtfZsNJMl2 == null) {
                                    lM18043DjtfZsNJMl = 0L;
                                } else {
                                    lM18043DjtfZsNJMl = Long.valueOf(jB - lM18043DjtfZsNJMl2.longValue());
                                    lM18043DjtfZsNJMl2 = null;
                                }
                            }
                            c0239Ib = new C0239Ib(lM18043DjtfZsNJMl, lM18043DjtfZsNJMl2);
                        }
                        objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(c0239Ib);
                    } catch (Throwable th) {
                        th = th;
                        C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                        objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                    }
                    if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
                        objM17575EcrQTnpuWeUzy = new C0239Ib(0L, null);
                    }
                    C0239Ib c0239Ib2 = (C0239Ib) objM17575EcrQTnpuWeUzy;
                    bVarA.c(((Number) c0239Ib2.m17686ixm()).longValue());
                    bVarA.a((Long) c0239Ib2.m17685RSAaYb());
                    long jLongValue2 = ((Number) c0239Ib2.m17687zyhKqkFVOX()).longValue();
                    l = (Long) c0239Ib2.m17684EcrQTnpuWeUzy();
                    j = length - jLongValue2;
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.a(">>request: " + url + " rangeStart=" + jLongValue2 + " rangeEnd=" + l + SpZuYIVeht.WBAXlP + length + " availableBytes=" + j + " contentLength=" + jB + ' ');
                    if (j <= 0) {
                        com.vungle.ads.internal.util.t.a("VungleWebClient", new x(str2));
                        bVarA.q();
                        length = file.length();
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = length - 1;
                    }
                    long j2 = (jLongValue - jLongValue2) + 1;
                    FileInputStream fileInputStream = new FileInputStream(file);
                    WebResourceResponse webResourceResponse = new WebResourceResponse(bVarA.d(), "UTF-8", Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, "Partial Content", V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("Content-Type", bVarA.d()), AbstractC1393wn.m21734zyhKqkFVOX("Accept-Ranges", "bytes"), AbstractC1393wn.m21734zyhKqkFVOX("Content-Length", String.valueOf(j2)), AbstractC1393wn.m21734zyhKqkFVOX("Content-Range", "bytes " + jLongValue2 + '-' + jLongValue + '/' + jB)), new BufferedInputStream(fileInputStream, Segment.SHARE_MINIMUM));
                    StringBuilder sb = new StringBuilder();
                    sb.append("<<Return:");
                    sb.append(webResourceResponse.getResponseHeaders());
                    com.vungle.ads.internal.util.t.a(sb.toString());
                    return webResourceResponse;
                }
                str = string;
                c0239Ib = new C0239Ib(0L, null);
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(c0239Ib);
            } catch (Throwable th2) {
                th = th2;
                str = string;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(bVarA.d(), "UTF-8", Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, "Partial Content", V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("Content-Type", bVarA.d()), AbstractC1393wn.m21734zyhKqkFVOX("Accept-Ranges", "bytes"), AbstractC1393wn.m21734zyhKqkFVOX("Content-Length", String.valueOf(j2)), AbstractC1393wn.m21734zyhKqkFVOX("Content-Range", "bytes " + jLongValue2 + '-' + jLongValue + '/' + jB)), new BufferedInputStream(fileInputStream2, Segment.SHARE_MINIMUM));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<<Return:");
            sb2.append(webResourceResponse2.getResponseHeaders());
            com.vungle.ads.internal.util.t.a(sb2.toString());
            return webResourceResponse2;
        } catch (Throwable th3) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3)));
            if (thM17583oBRSAaY != null) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error serving local range video: ");
                sbA.append(thM17583oBRSAaY.getMessage());
                com.vungle.ads.internal.util.t.a("VungleWebClient", sbA.toString(), thM17583oBRSAaY);
                this.t.a(str + ' ' + thM17583oBRSAaY.getMessage());
                AnalyticsClient.a(AnalyticsClient.INSTANCE, this.t, this.a.q());
            }
            return null;
        }
        if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
            objM17575EcrQTnpuWeUzy = new C0239Ib(0L, null);
        }
        C0239Ib c0239Ib3 = (C0239Ib) objM17575EcrQTnpuWeUzy;
        bVarA.c(((Number) c0239Ib3.m17686ixm()).longValue());
        bVarA.a((Long) c0239Ib3.m17685RSAaYb());
        long jLongValue3 = ((Number) c0239Ib3.m17687zyhKqkFVOX()).longValue();
        l = (Long) c0239Ib3.m17684EcrQTnpuWeUzy();
        j = length - jLongValue3;
        boolean z4 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a(">>request: " + url + " rangeStart=" + jLongValue3 + " rangeEnd=" + l + SpZuYIVeht.WBAXlP + length + " availableBytes=" + j + " contentLength=" + jB + ' ');
        if (j <= 0) {
            com.vungle.ads.internal.util.t.a("VungleWebClient", new x(str2));
            bVarA.q();
            length = file.length();
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = length - 1;
        }
        long j3 = (jLongValue - jLongValue3) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ab A[Catch: all -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0003, B:5:0x001b, B:8:0x0024, B:10:0x0033, B:13:0x003c, B:15:0x0049, B:17:0x004f, B:43:0x00ab, B:47:0x00b5, B:48:0x00c2, B:52:0x00db, B:37:0x0092), top: B:79:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00af A[Catch: all -> 0x0079, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:25:0x0063, B:28:0x006c, B:45:0x00af, B:50:0x00c8, B:32:0x007e, B:35:0x0087, B:39:0x009a, B:41:0x009e), top: B:81:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5 A[Catch: all -> 0x00f0, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0003, B:5:0x001b, B:8:0x0024, B:10:0x0033, B:13:0x003c, B:15:0x0049, B:17:0x004f, B:43:0x00ab, B:47:0x00b5, B:48:0x00c2, B:52:0x00db, B:37:0x0092), top: B:79:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[Catch: all -> 0x0079, LOOP:0: B:48:0x00c2->B:50:0x00c8, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:25:0x0063, B:28:0x006c, B:45:0x00af, B:50:0x00c8, B:32:0x007e, B:35:0x0087, B:39:0x009a, B:41:0x009e), top: B:81:0x0056 }] */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(final WebView webView, String str) {
        Object obj;
        z zVar;
        final com.vungle.ads.internal.ui.view.o oVar;
        C0690h1 c0690h1;
        try {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", "MRAID Command " + str);
            try {
                if (str == null || str.length() == 0) {
                    com.vungle.ads.internal.util.t.b("VungleWebClient", "Invalid URL ");
                    return false;
                }
                Uri uri = Uri.parse(str);
                N.m18281oBRSAaY(uri, "parse(this)");
                String scheme = uri.getScheme();
                if (scheme == null || scheme.length() == 0) {
                    return false;
                }
                String scheme2 = uri.getScheme();
                if (!N.m18265EcrQTnpuWeUzy(scheme2, "mraid")) {
                    zVar = this;
                    if (!Mk.m18205EcrQTnpuWeUz(UnvuQm.LXApowmXHxUSCh, scheme2, true)) {
                        if (Mk.m18205EcrQTnpuWeUz("https", scheme2, true)) {
                        }
                    }
                    com.vungle.ads.internal.util.t.a("VungleWebClient", "Open URL" + str);
                    com.vungle.ads.internal.ui.view.o oVar2 = zVar.o;
                    if (oVar2 != null) {
                        C0690h1 c0690h2 = new C0690h1();
                        O0.m18341ixm(c0690h2, "url", str);
                        ((com.vungle.ads.internal.presenter.r) oVar2).a("openNonMraid", c0690h2.m20403zyhKqkFVOX());
                    }
                    return true;
                }
                final String host = uri.getHost();
                if (host != null) {
                    int iHashCode = host.hashCode();
                    try {
                        if (iHashCode != -1943542072) {
                            if (iHashCode != 88409791) {
                                if (iHashCode == 119543762 && host.equals("readyToPlay")) {
                                    this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.UD
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            com.vungle.ads.internal.ui.z.b(this.f17881hKqkFVOX, webView);
                                        }
                                    });
                                } else {
                                    oVar = this.o;
                                    if (oVar == null) {
                                        a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
                                        return true;
                                    }
                                    c0690h1 = new C0690h1();
                                    for (String str2 : uri.getQueryParameterNames()) {
                                        N.m18281oBRSAaY(str2, "param");
                                        O0.m18341ixm(c0690h1, str2, uri.getQueryParameter(str2));
                                    }
                                    final C0645g1 c0645g1M20403zyhKqkFVOX = c0690h1.m20403zyhKqkFVOX();
                                    this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.XD
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.vungle.ads.internal.ui.z.a(oVar, host, c0645g1M20403zyhKqkFVOX, this, webView);
                                        }
                                    });
                                }
                            } else if (host.equals("failToLoad")) {
                                this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.VD
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        com.vungle.ads.internal.ui.z.c(this.f18042hKqkFVOX, webView);
                                    }
                                });
                            } else {
                                oVar = this.o;
                                if (oVar == null) {
                                    a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
                                    return true;
                                }
                                c0690h1 = new C0690h1();
                                while (r3.hasNext()) {
                                    N.m18281oBRSAaY(str2, "param");
                                    O0.m18341ixm(c0690h1, str2, uri.getQueryParameter(str2));
                                }
                                final C0645g1 c0645g1M20403zyhKqkFVOX2 = c0690h1.m20403zyhKqkFVOX();
                                this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.XD
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        com.vungle.ads.internal.ui.z.a(oVar, host, c0645g1M20403zyhKqkFVOX2, this, webView);
                                    }
                                });
                            }
                        } else if (!host.equals("propertiesChangeCompleted")) {
                            oVar = this.o;
                            if (oVar == null) {
                                a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
                                return true;
                            }
                            c0690h1 = new C0690h1();
                            while (r3.hasNext()) {
                                N.m18281oBRSAaY(str2, "param");
                                O0.m18341ixm(c0690h1, str2, uri.getQueryParameter(str2));
                            }
                            final C0645g1 c0645g1M20403zyhKqkFVOX3 = c0690h1.m20403zyhKqkFVOX();
                            this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.XD
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.vungle.ads.internal.ui.z.a(oVar, host, c0645g1M20403zyhKqkFVOX3, this, webView);
                                }
                            });
                        } else if (!this.n) {
                            this.n = true;
                            this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.WD
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.vungle.ads.internal.ui.z.a(this.f18099hKqkFVOX, webView);
                                }
                            });
                        }
                        return true;
                    } catch (Throwable th) {
                        obj = th;
                    }
                } else {
                    zVar = this;
                }
                zVar.u.a("url: " + str);
                AnalyticsClient.a(AnalyticsClient.INSTANCE, zVar.u, zVar.a.q(), 4);
                com.vungle.ads.internal.util.t.a("VungleWebClient", new y(str));
                return false;
            } catch (Throwable th2) {
                th = th2;
                obj = th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        obj = th;
        if (obj instanceof OutOfMemoryError) {
            new OutOfMemory(com.iab.omid.library.vungle.d.a("mraid:", str)).logErrorNoReturnValue$vungle_ads_release();
        }
        return false;
    }

    public final void b(boolean z) {
        this.r = Boolean.valueOf(z);
        WebView webView = this.m;
        if (webView != null) {
            C0690h1 c0690h1 = new C0690h1();
            O0.m18342zyhKqkFVOX(c0690h1, "isViewable", Boolean.valueOf(z));
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + c0690h1.m20403zyhKqkFVOX() + ')');
        }
    }

    public final void a(boolean z, String str, String str2, String str3, String str4) {
        this.h = z;
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = str4;
    }

    public final void a(com.vungle.ads.internal.ui.view.o oVar) {
        this.o = oVar;
    }

    public static final void a(z zVar, WebView webView) {
        N.m18278jtfZsNJMlC(zVar, "this$0");
        zVar.a(webView, "window.vungle.mraidBridge.notifyReadyEvent(" + zVar.a.g() + ')');
    }

    public static final void a(com.vungle.ads.internal.ui.view.o oVar, String str, C0645g1 c0645g1, z zVar, WebView webView) {
        N.m18278jtfZsNJMlC(oVar, "$it");
        N.m18278jtfZsNJMlC(str, "$command");
        N.m18278jtfZsNJMlC(c0645g1, "$args");
        N.m18278jtfZsNJMlC(zVar, "this$0");
        if (((com.vungle.ads.internal.presenter.r) oVar).a(str, c0645g1)) {
            zVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        }
    }

    public final void a() {
        final boolean z = true;
        this.c.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.YD
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.ui.z.a(z, this);
            }
        });
    }

    public final void a(String str, int i) {
        N.m18278jtfZsNJMlC(str, "errorMessage");
        WebView webView = this.m;
        if (webView != null) {
            a(webView, "window.vungle.mraidBridgeExt.notifyBlackScreenResult(" + i + ')');
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", "Returning black screen result: " + i + '%');
        if (i >= 0) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.BLACK_SCREEN_IS_DETECTED, i, this.a.q(), null, 8);
        } else {
            AnalyticsClient.INSTANCE.c(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR, str, this.a.q());
        }
    }

    @Override // com.vungle.ads.internal.util.v
    public final void a(boolean z) {
        WebView webView = this.m;
        if (webView != null) {
            C0690h1 c0690h1 = new C0690h1();
            O0.m18342zyhKqkFVOX(c0690h1, "isSilent", Boolean.valueOf(z));
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + c0690h1.m20403zyhKqkFVOX() + ')');
        }
    }

    public final void a(com.vungle.ads.internal.ui.view.p pVar) {
        N.m18278jtfZsNJMlC(pVar, "errorHandler");
        this.p = pVar;
    }

    public final void a(com.vungle.ads.internal.omsdk.e eVar) {
        this.q = eVar;
    }

    public final void a(WebView webView, String str) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", new u(str));
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new v(this, webView, str));
    }

    public static final void a(boolean z, z zVar) {
        N.m18278jtfZsNJMlC(zVar, "this$0");
        C0690h1 c0690h1 = new C0690h1();
        O0.m18341ixm(c0690h1, "placementType", zVar.a.F());
        Boolean bool = zVar.r;
        if (bool != null) {
            O0.m18342zyhKqkFVOX(c0690h1, "isViewable", bool);
        }
        O0.m18341ixm(c0690h1, "os", "android");
        O0.m18341ixm(c0690h1, IlwauBJaofeFM.Jfx, String.valueOf(Build.VERSION.SDK_INT));
        O0.m18342zyhKqkFVOX(c0690h1, "incentivized", Boolean.valueOf(zVar.b.j()));
        com.vungle.ads.internal.platform.f fVar = zVar.d;
        if (fVar != null) {
            O0.m18342zyhKqkFVOX(c0690h1, "isSilent", Boolean.valueOf(((com.vungle.ads.internal.platform.c) fVar).o()));
        }
        Long l = zVar.f;
        if (l != null) {
            O0.m18340EcrQTnpuWeUzy(c0690h1, "timeLoaded", l);
        }
        if (zVar.h) {
            O0.m18342zyhKqkFVOX(c0690h1, "consentRequired", Boolean.TRUE);
            O0.m18341ixm(c0690h1, "consentTitleText", zVar.i);
            O0.m18341ixm(c0690h1, heJnkK.Flo, zVar.j);
            O0.m18341ixm(c0690h1, "consentAcceptButtonText", zVar.k);
            O0.m18341ixm(c0690h1, "consentDenyButtonText", zVar.l);
        } else {
            O0.m18342zyhKqkFVOX(c0690h1, "consentRequired", Boolean.FALSE);
        }
        O0.m18341ixm(c0690h1, "sdkVersion", BuildConfig.VERSION_NAME);
        String str = "window.vungle.mraidBridge.notifyPropertiesChange(" + c0690h1.m20403zyhKqkFVOX() + ',' + z + ')';
        WebView webView = zVar.m;
        if (webView != null) {
            zVar.a(webView, str);
        }
    }
}
