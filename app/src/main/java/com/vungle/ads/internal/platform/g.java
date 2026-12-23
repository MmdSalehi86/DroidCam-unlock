package com.vungle.ads.internal.platform;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.util.Consumer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static void a(Context context, Consumer consumer) {
        Object objM17575EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(consumer, "consumer");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(WebSettings.getDefaultUserAgent(context));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17579puWeUzyhK(objM17575EcrQTnpuWeUzy)) {
            consumer.accept((String) objM17575EcrQTnpuWeUzy);
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z = u.a;
            t.a("WebViewUtil", "Failed to get user agent", thM17583oBRSAaY);
            consumer.accept(null);
        }
    }

    public static void a(WebView webView, f0 f0Var) {
        Boolean boolB;
        Boolean boolA;
        N.m18278jtfZsNJMlC(webView, "webView");
        WebSettings settings = webView.getSettings();
        N.m18281oBRSAaY(settings, "webView.settings");
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setUseWideViewPort(false);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs((f0Var == null || (boolA = f0Var.a()) == null) ? false : boolA.booleanValue());
        settings.setAllowUniversalAccessFromFileURLs((f0Var == null || (boolB = f0Var.b()) == null) ? false : boolB.booleanValue());
        webView.setVisibility(4);
        settings.setMediaPlaybackRequiresUserGesture(false);
    }
}
