package com.vungle.ads.internal.ui.view;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.presenter.e0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {
    public final k a;

    public g(k kVar) {
        N.m18278jtfZsNJMlC(kVar, "widget");
        this.a = kVar;
    }

    public static final void a(g gVar) {
        N.m18278jtfZsNJMlC(gVar, "this$0");
        gVar.run();
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.a.b;
        if (webView == null) {
            return;
        }
        if (!N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.lw
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.ui.view.g.a(this.f19505hKqkFVOX);
                }
            });
            return;
        }
        try {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                webView.onPause();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            try {
                webView.stopLoading();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th2) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
            }
            Ho ho = null;
            try {
                webView.setWebChromeClient(null);
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th3) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox4 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th3));
            }
            try {
                webView.setWebViewClient(new WebViewClient());
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th4) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox5 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th4));
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    webView.setWebViewRenderProcessClient(null);
                    C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
                } catch (Throwable th5) {
                    C0227Gf.zyhKqkFVOX zyhkqkfvox6 = C0227Gf.f16917EcrQTnpuWeUz;
                    C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th5));
                }
            }
            try {
                webView.loadUrl("about:blank");
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th6) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox7 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th6));
            }
            try {
                webView.clearHistory();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th7) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox8 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th7));
            }
            try {
                webView.removeAllViews();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th8) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox9 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th8));
            }
            try {
                this.a.removeAllViews();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th9) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox10 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th9));
            }
            try {
                String eventId = this.a.getEventId();
                if (eventId != null) {
                    e0.a(eventId);
                    ho = Ho.f16996zyhKqkFVOX;
                }
                C0227Gf.m17575EcrQTnpuWeUzy(ho);
            } catch (Throwable th10) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox11 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th10));
            }
            try {
                webView.destroy();
                C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th11) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox12 = C0227Gf.f16917EcrQTnpuWeUz;
                C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th11));
            }
            this.a.b = null;
        } catch (Throwable th12) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Destroy webview: ");
            sbA.append(th12.getMessage());
            t.b("MRAIDAdWidget", sbA.toString());
        }
    }
}
