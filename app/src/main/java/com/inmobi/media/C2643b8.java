package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.inmobi.media.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2643b8 extends Og {
    public final int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2643b8(AdConfig.ViewabilityConfig viewabilityConfig, byte b, InterfaceC3213x9 interfaceC3213x9) {
        super(viewabilityConfig, b, interfaceC3213x9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(C3237y7.k, "visibilityChecker");
        this.m = 1000;
    }

    @Override // com.inmobi.media.AbstractC3098so
    public int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.l;
        return viewabilityConfig != null ? viewabilityConfig.getWebVisibilityThrottleMillis() : this.m;
    }
}
