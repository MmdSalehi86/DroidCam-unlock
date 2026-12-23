package com.inmobi.media;

import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: renamed from: com.inmobi.media.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2608a extends S0 {
    public final byte[] b;
    public final long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2608a(byte[] bArr, long j, C3239y9 c3239y9) {
        super(c3239y9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bArr, "response");
        this.b = bArr;
        this.c = j;
    }

    @Override // com.inmobi.media.S0
    public final com.dev47apps.obsdroidcam.Ho a(AdResponse adResponse, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        C3239y9 c3239y9 = this.a;
        if (c3239y9 != null) {
            c3239y9.a("ABAdResponseManager", "Instance PLId: " + this.c + ", Response PLId: " + adResponse.getPlacementId());
        }
        W0.a(adResponse, this.a, interfaceC1907DjtfZs);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.S0
    public final Object a(vIEcrQTn viecrqtn) {
        return new String(this.b, EcrQTnpu.f22756EcrQTnpuWeUzy);
    }
}
