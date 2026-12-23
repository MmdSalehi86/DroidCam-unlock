package com.inmobi.media;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.C0187Bf;

/* JADX INFO: loaded from: classes3.dex */
public final class J8 implements com.dev47apps.obsdroidcam.I {
    public final long a;

    public J8(long j) {
        this.a = j;
    }

    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) throws C2956nb {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvox.request());
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187BfMo17650zyhKqkFVOX.m17025zyhKqkFVOX();
        long jContentLength = abstractC0195CfM17025zyhKqkFVOX != null ? abstractC0195CfM17025zyhKqkFVOX.contentLength() : 0L;
        if (jContentLength <= this.a) {
            com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            return c0187BfMo17650zyhKqkFVOX;
        }
        c0187BfMo17650zyhKqkFVOX.close();
        throw new C2956nb(SqRlGGiSd.OMu + jContentLength + " Bytes");
    }
}
