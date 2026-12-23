package com.inmobi.media;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Do {
    public static WebResourceResponse a(WebResourceRequest webResourceRequest, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "request");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webResourceRequest, "<this>");
        if (!com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz("GET", webResourceRequest.getMethod(), true)) {
            return null;
        }
        String string = webResourceRequest.getUrl().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return a(string, interfaceC3213x9);
    }

    public static WebResourceResponse a(String str, InterfaceC3213x9 interfaceC3213x9) {
        String strDecode;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "urlRaw");
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("IMResourceCacheManager", "shouldInterceptRequest " + str);
        }
        try {
            strDecode = URLDecoder.decode(com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(str).toString(), "UTF-8");
        } catch (Exception unused) {
            strDecode = null;
        }
        if (strDecode == null) {
            return null;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strDecode, "url");
        if (com.dev47apps.obsdroidcam.Pk.m18505zyhKq(strDecode, "inmobicache=true", false, 2, null)) {
            return (WebResourceResponse) AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new Co(strDecode, interfaceC3213x9, null), 1, null);
        }
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("IMResourceCacheManager", "Cache is not enabled for URL: " + strDecode);
        }
        return null;
    }
}
