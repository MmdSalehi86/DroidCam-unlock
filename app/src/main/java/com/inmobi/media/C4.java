package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;

/* JADX INFO: loaded from: classes3.dex */
public final class C4 extends AbstractC1295uf {
    public final /* synthetic */ Pi a;

    public C4(Pi pi) {
        this.a = pi;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1295uf
    public final com.dev47apps.obsdroidcam.X7 contentType() {
        return com.dev47apps.obsdroidcam.X7.m19332jtfZsNJMlC(this.a.a());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1295uf
    public final void writeTo(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "sink");
        this.a.a(interfaceC2087eUzyhKqkFVOX);
    }
}
