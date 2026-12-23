package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.CrashConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Z9 implements A4 {
    @Override // com.inmobi.media.A4
    public final void a(Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        if (config instanceof CrashConfig) {
            Xa xa = AbstractC2619aa.d;
            CrashConfig crashConfig = (CrashConfig) config;
            xa.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "crashConfig");
            xa.a = crashConfig;
            C2671ca c2671ca = xa.c;
            c2671ca.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "config");
            c2671ca.a.a = crashConfig.getCrashConfig().getSamplingPercent();
            c2671ca.b.a = crashConfig.getCatchConfig().getSamplingPercent();
            c2671ca.c.a = crashConfig.getAnr().getWatchdog().getSamplingPercent();
            c2671ca.d.a = crashConfig.getAnr().getAppExitReason().getSamplingPercent();
            C3106t6 c3106t6 = xa.b;
            if (c3106t6 != null) {
                C2873k6 eventConfig = crashConfig.getEventConfig();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eventConfig, "eventConfig");
                c3106t6.i = eventConfig;
            }
            C5 c5 = AbstractC2619aa.c;
            if (c5 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "crashConfig");
                c5.a = crashConfig;
            }
        }
    }
}
