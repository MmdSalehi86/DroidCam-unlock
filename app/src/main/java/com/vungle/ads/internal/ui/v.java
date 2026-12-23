package com.vungle.ads.internal.ui;

import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.EvaluateJsError;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ z a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, WebView webView, String str) {
        super(0);
        this.a = zVar;
        this.b = webView;
        this.c = str;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        Object objM17575EcrQTnpuWeUzy;
        WebView webView = this.b;
        String str = this.c;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Ho ho = null;
            if (webView != null) {
                webView.evaluateJavascript(str, null);
                ho = Ho.f16996zyhKqkFVOX;
            }
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(ho);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        z zVar = this.a;
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Evaluate js failed ");
            sbA.append(thM17583oBRSAaY.getLocalizedMessage());
            new EvaluateJsError(sbA.toString()).setLogEntry$vungle_ads_release(zVar.a.q()).logErrorNoReturnValue$vungle_ads_release();
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
