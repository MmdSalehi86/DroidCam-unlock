package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AbstractC0340Va;
import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C2242EcrQTnpuWeUzyhK;
import com.dev47apps.obsdroidcam.I;
import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements I {
    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C1250tf c1250tfRequest = zyhkqkfvox.request();
        AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tfRequest.m21459zyhKqkFVOX();
        if (abstractC1295ufM21459zyhKqkFVOX == null || c1250tfRequest.m21454RSAaYb("Content-Encoding") != null) {
            return zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfRequest);
        }
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21476puWeUzyhK = c1250tfRequest.m21456lCixm().m21476puWeUzyhK("Content-Encoding", "gzip");
        String strM21458puWeUzyhK = c1250tfRequest.m21458puWeUzyhK();
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOXM19199ixm = AbstractC0340Va.m19199ixm(new C2242EcrQTnpuWeUzyhK(obrsaaybldh));
        abstractC1295ufM21459zyhKqkFVOX.writeTo(interfaceC2087eUzyhKqkFVOXM19199ixm);
        interfaceC2087eUzyhKqkFVOXM19199ixm.close();
        return zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvoxM21476puWeUzyhK.m21467fZsNJMl(strM21458puWeUzyhK, new t(abstractC1295ufM21459zyhKqkFVOX, obrsaaybldh)).m21464EcrQTnpuWeUzy());
    }
}
