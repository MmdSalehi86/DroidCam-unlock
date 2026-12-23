package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC1908TnpuWeUzyhKq;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC1908TnpuWeUzyhKq {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, AaYbLdHgwGP aaYbLdHgwGP) {
        super(aaYbLdHgwGP);
        this.a = jVar;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1908TnpuWeUzyhKq, com.dev47apps.obsdroidcam.Rj
    public final long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
        N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
        try {
            return super.read(obrsaaybldh, j);
        } catch (IOException e) {
            this.a.a(e);
            throw e;
        }
    }
}
