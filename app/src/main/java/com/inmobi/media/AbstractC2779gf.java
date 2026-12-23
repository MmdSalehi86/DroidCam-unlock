package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.AbstractC2779gf;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2779gf {
    public static final C1451y a = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(408, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
    public static final C1451y b = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(300, Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);

    public static final String a(String str, Map map) {
        StringBuilder sb;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        if (map == null) {
            return str;
        }
        String strM25161x6428a58a = AbstractC2183aYbLdHgw.m25161x6428a58a(map.entrySet(), "&", null, null, 0, null, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Aw
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return AbstractC2779gf.a((Map.Entry) obj);
            }
        }, 30, null);
        if (com.dev47apps.obsdroidcam.Pk.m18505zyhKq(str, "?", false, 2, null)) {
            sb = new StringBuilder();
            sb.append("&");
        } else {
            sb = new StringBuilder();
            sb.append("?");
        }
        sb.append(strM25161x6428a58a);
        return str + sb.toString();
    }

    public static final CharSequence a(Map.Entry entry) throws UnsupportedEncodingException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(entry, "<destruct>");
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        Charset charset = EcrQTnpu.f22756EcrQTnpuWeUzy;
        return URLEncoder.encode(str, charset.name()) + "=" + URLEncoder.encode(str2, charset.name());
    }
}
