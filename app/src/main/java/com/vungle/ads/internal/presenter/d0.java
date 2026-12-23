package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ Context a;
    public final /* synthetic */ h0 b;
    public final /* synthetic */ i3 c;
    public final /* synthetic */ com.vungle.ads.internal.load.e d;
    public final /* synthetic */ Long e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ f0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, h0 h0Var, i3 i3Var, com.vungle.ads.internal.load.e eVar, Long l, String str, String str2, f0 f0Var) {
        super(0);
        this.a = context;
        this.b = h0Var;
        this.c = i3Var;
        this.d = eVar;
        this.e = l;
        this.f = str;
        this.g = str2;
        this.h = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0071  */
    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() throws Throwable {
        Object objM17575EcrQTnpuWeUzy;
        boolean z;
        ReentrantLock reentrantLock = e0.a;
        Context context = this.a;
        h0 h0Var = this.b;
        i3 i3Var = this.c;
        com.vungle.ads.internal.load.e eVar = this.d;
        Long l = this.e;
        String str = this.f;
        String str2 = this.g;
        f0 f0Var = this.h;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            WebView webView = new WebView(context.getApplicationContext());
            com.vungle.ads.internal.platform.g.a(webView, f0Var);
            A2 a2 = A2.SYNCHRONIZED;
            com.vungle.ads.internal.ui.z zVar = new com.vungle.ads.internal.ui.z(h0Var, i3Var, ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new b0(context)).getValue())).f(), (com.vungle.ads.internal.platform.f) AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new c0(context)).getValue(), eVar, l);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.k()) {
                PrivacyManager.INSTANCE.getClass();
                if (N.m18265EcrQTnpuWeUzy(AppLovinMediationProvider.UNKNOWN, PrivacyManager.b())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            zVar.a(z, ConfigManager.j(), ConfigManager.i(), ConfigManager.g(), ConfigManager.h());
            webView.setWebViewClient(zVar);
            webView.loadUrl(str);
            e0.b.put(String.valueOf(str2), new a0(zVar, webView));
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.CONCURRENT_CACHED_WEBVIEW_COUNT, e0.b.size(), h0Var.q(), null, 8);
            boolean z2 = com.vungle.ads.internal.util.u.a;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Integer.valueOf(com.vungle.ads.internal.util.t.a("WebViewManager", "Preload complete. Cache size: " + e0.b.size())));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        com.vungle.ads.internal.load.e eVar2 = this.d;
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("WebViewManager", "Preload webview failed", thM17583oBRSAaY);
            eVar2.b();
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
