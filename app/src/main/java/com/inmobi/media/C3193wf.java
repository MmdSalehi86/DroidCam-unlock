package com.inmobi.media;

import com.dev47apps.obsdroidcam.HgwGPDjtfZsN;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.inmobi.media.wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3193wf {
    public final F9 a;

    public C3193wf(AdConfig.PingsV2Config pingsV2Config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(pingsV2Config, "pingsConfig");
        HgwGPDjtfZsN hgwGPDjtfZsN = new HgwGPDjtfZsN();
        hgwGPDjtfZsN.m22553qkFVOXoB(pingsV2Config.getMaxBatchSize().getHigh());
        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        this.a = D9.a(null, hgwGPDjtfZsN, null, new Ok(pingsV2Config.getConnectTimeout(), pingsV2Config.getReadTimeout(), pingsV2Config.getCallTimeout()), 5);
    }
}
