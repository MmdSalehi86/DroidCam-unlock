package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Di extends WebViewRenderProcessClient {
    public final InterfaceC3213x9 a;
    public final Hi b;

    public Di(InterfaceC3213x9 interfaceC3213x9, Hi hi) {
        this.a = interfaceC3213x9;
        this.b = hi;
    }

    public final void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        Xh xh;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + webView + " " + webViewRenderProcess);
        }
        Hi hi = this.b;
        if (hi != null) {
            Map mapA = hi.a();
            mapA.put("creativeId", hi.a.g);
            int i = hi.e + 1;
            hi.e = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = hi.a("RenderProcessResponsive");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        InterfaceC3213x9 interfaceC3213x10 = this.a;
        if (interfaceC3213x10 == null || (xh = ((C3239y9) interfaceC3213x10).a) == null) {
            return;
        }
        xh.a();
    }

    public final void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        Xh xh;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + webView + " " + webViewRenderProcess);
        }
        Hi hi = this.b;
        if (hi != null) {
            Map mapA = hi.a();
            mapA.put("creativeId", hi.a.g);
            int i = hi.d + 1;
            hi.d = i;
            mapA.put("count", Integer.valueOf(i));
            String strA = hi.a("RenderProcessUnResponsive");
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(strA, mapA, EnumC3276zk.SDK);
        }
        InterfaceC3213x9 interfaceC3213x10 = this.a;
        if (interfaceC3213x10 == null || (xh = ((C3239y9) interfaceC3213x10).a) == null) {
            return;
        }
        xh.a();
    }
}
