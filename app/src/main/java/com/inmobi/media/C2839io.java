package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.inmobi.media.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2839io {
    public final int a;
    public final int b;
    public final H5 c;

    public C2839io(AdConfig.VideoPlayerViewabilityConfig videoPlayerViewabilityConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoPlayerViewabilityConfig, "viewableConfig");
        this.a = videoPlayerViewabilityConfig.getMinPercentageVisible();
        this.b = videoPlayerViewabilityConfig.getPollingInterval();
        this.c = Gl.a(videoPlayerViewabilityConfig.getMinDimensions());
    }
}
