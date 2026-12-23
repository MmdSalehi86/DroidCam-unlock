package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.X7;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends AbstractC1295uf {
    public final /* synthetic */ AbstractC1295uf a;
    public final /* synthetic */ oBRSAaYbLdH b;

    public t(AbstractC1295uf abstractC1295uf, oBRSAaYbLdH obrsaaybldh) {
        this.a = abstractC1295uf;
        this.b = obrsaaybldh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1295uf
    public final long contentLength() {
        return this.b.size();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1295uf
    public final X7 contentType() {
        return this.a.contentType();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1295uf
    public final void writeTo(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
        N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "sink");
        interfaceC2087eUzyhKqkFVOX.mo18306eUzyhK(this.b.m24317());
    }
}
