package com.inmobi.media;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class No {
    public static boolean a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "source");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("source", str), AbstractC1393wn.m21734zyhKqkFVOX("isCrashed", Boolean.valueOf(renderProcessGoneDetail != null ? renderProcessGoneDetail.didCrash() : false)));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("WebViewRenderProcessGoneEvent", mapM19178lCixm, EnumC3276zk.SDK);
        webView.destroy();
        return true;
    }
}
