package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.Config;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class C0 implements A4 {
    @Override // com.inmobi.media.A4
    public final void a(Config config) {
        B0 b0;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        if ((config instanceof AdConfig) && (b0 = F0.b) != null) {
            AdConfig adConfig = (AdConfig) config;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adConfig, "adConfig");
            if (b0.a.get()) {
                if (adConfig.getAdQuality().getEnabled()) {
                    return;
                }
                b0.a.set(false);
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = F0.f;
                if (interfaceC2206gwGPDjtfZsNJM != null) {
                    AbstractC2145VOXoBRSAa.m25056EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, new CancellationException("Shutdown"));
                }
                F0.f = null;
                return;
            }
            if (!adConfig.getAdQuality().getEnabled() || b0.a.get()) {
                return;
            }
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            if (((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getAdQuality().getEnabled()) {
                b0.a();
            }
        }
    }
}
