package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: renamed from: com.inmobi.media.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2613a4 extends C2643b8 {
    public final int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2613a4(AdConfig.ViewabilityConfig viewabilityConfig, InterfaceC3213x9 interfaceC3213x9) {
        super(viewabilityConfig, (byte) 1, interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(C3237y7.k, "visibilityChecker");
        this.n = Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE;
    }

    @Override // com.inmobi.media.C2643b8, com.inmobi.media.AbstractC3098so
    public final int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.l;
        return viewabilityConfig != null ? viewabilityConfig.getCompanionVisibilityThrottleMillis() : this.n;
    }
}
