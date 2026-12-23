package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ Sdk.SDKError.Reason a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Sdk.SDKError.Builder c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Sdk.SDKError.Reason reason, String str, Sdk.SDKError.Builder builder) {
        super(0);
        this.a = reason;
        this.b = str;
        this.c = builder;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Logging error: ");
        sbA.append(this.a);
        sbA.append(" with message: ");
        sbA.append(this.b);
        sbA.append(", mediation: ");
        sbA.append(this.c.getMediationName());
        return sbA.toString();
    }
}
