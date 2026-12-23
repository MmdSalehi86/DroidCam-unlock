package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C1250tf;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class L2 implements com.dev47apps.obsdroidcam.I {
    public static final L2 a = new L2();

    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) throws Exception {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C1250tf c1250tfRequest = zyhkqkfvox.request();
        String str = M2.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
        Objects.toString(c1250tfRequest);
        try {
            C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfRequest);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            Objects.toString(c0187BfMo17650zyhKqkFVOX);
            com.dev47apps.obsdroidcam.N.m18273ixm(c1250tfRequest);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c1250tfRequest, "request");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            Objects.toString(c1250tfRequest);
            Objects.toString(c0187BfMo17650zyhKqkFVOX);
            com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            return c0187BfMo17650zyhKqkFVOX;
        } catch (Exception e) {
            String str2 = M2.a;
            Objects.toString(c1250tfRequest);
            com.dev47apps.obsdroidcam.N.m18273ixm(c1250tfRequest);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c1250tfRequest, "request");
            throw e;
        }
    }
}
