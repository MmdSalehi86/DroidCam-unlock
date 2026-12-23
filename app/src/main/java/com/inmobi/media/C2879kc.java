package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0187Bf;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: renamed from: com.inmobi.media.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2879kc implements com.dev47apps.obsdroidcam.I {
    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) throws MalformedURLException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvox.request());
        if (c0187BfMo17650zyhKqkFVOX.m17020OXoBRSAa()) {
            com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c0187BfMo17650zyhKqkFVOX, "<this>");
            String strM17023EcrQTnpuWeUz = c0187BfMo17650zyhKqkFVOX.m17020OXoBRSAa() ? c0187BfMo17650zyhKqkFVOX.m17023EcrQTnpuWeUz("Location") : null;
            if (strM17023EcrQTnpuWeUz != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strM17023EcrQTnpuWeUz, "<this>");
                try {
                    new URL(strM17023EcrQTnpuWeUz);
                } catch (MalformedURLException unused) {
                }
            }
            zyhkqkfvox.call().cancel();
            throw new MalformedURLException("Invalid URL in Location header: " + strM17023EcrQTnpuWeUz);
        }
        com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
        return c0187BfMo17650zyhKqkFVOX;
    }
}
