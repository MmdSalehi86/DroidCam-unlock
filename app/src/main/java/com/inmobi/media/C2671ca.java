package com.inmobi.media;

import com.inmobi.media.core.config.models.CrashConfig;

/* JADX INFO: renamed from: com.inmobi.media.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2671ca {
    public final C2680cj a;
    public final C2680cj b;
    public final C2680cj c;
    public final C2680cj d;

    public C2671ca(CrashConfig crashConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "config");
        this.a = new C2680cj(crashConfig.getCrashConfig().getSamplingPercent());
        this.b = new C2680cj(crashConfig.getCatchConfig().getSamplingPercent());
        this.c = new C2680cj(crashConfig.getAnr().getWatchdog().getSamplingPercent());
        this.d = new C2680cj(crashConfig.getAnr().getAppExitReason().getSamplingPercent());
    }
}
