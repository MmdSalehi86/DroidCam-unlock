package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.X7;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC0195Cf {
    public final X7 a;
    public final long b;

    public k(X7 x7, long j) {
        this.a = x7;
        this.b = j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final long contentLength() {
        return this.b;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final X7 contentType() {
        return this.a;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final AaYbLdHgwGP source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
