package com.vungle.ads.internal.presenter;

import android.webkit.WebView;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {
    public final WebView a;
    public final com.vungle.ads.internal.ui.z b;

    public a0(com.vungle.ads.internal.ui.z zVar, WebView webView) {
        N.m18278jtfZsNJMlC(webView, "webView");
        N.m18278jtfZsNJMlC(zVar, "webViewClient");
        this.a = webView;
        this.b = zVar;
    }

    public final WebView a() {
        return this.a;
    }

    public final com.vungle.ads.internal.ui.z b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, a0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, a0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("WebViewEntry(webView=");
        sbA.append(this.a);
        sbA.append(", webViewClient=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
