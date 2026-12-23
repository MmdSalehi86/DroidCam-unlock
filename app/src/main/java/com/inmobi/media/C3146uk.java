package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.TelemetryConfig;

/* JADX INFO: renamed from: com.inmobi.media.uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3146uk implements A4 {
    @Override // com.inmobi.media.A4
    public final void a(Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        if (config instanceof TelemetryConfig) {
            TelemetryConfig telemetryConfigB = C3172vk.b();
            C3172vk.h = new Ik(new C3224xk(telemetryConfigB.getEnabled(), telemetryConfigB.getAssetReporting().isImageEnabled(), telemetryConfigB.getAssetReporting().isGifEnabled(), telemetryConfigB.getAssetReporting().isVideoEnabled(), telemetryConfigB.getDisableAllGeneralEvents(), telemetryConfigB.getPriorityEventsList(), telemetryConfigB.getSamplingFactor()), AbstractC2183aYbLdHgw.m25145EcrQTnpuW(C3172vk.d));
            Ek ek = C3172vk.j;
            if (ek != null) {
                TelemetryConfig telemetryConfigB2 = C3172vk.b();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(telemetryConfigB2, "telemetryConfig");
                ek.a = telemetryConfigB2;
            }
        }
    }
}
