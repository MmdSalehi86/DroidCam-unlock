package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;

/* JADX INFO: loaded from: classes3.dex */
public abstract class B4 {
    public static final String a(Class cls) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(cls, "clazz");
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls, RootConfig.class)) {
            return "root";
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls, AdConfig.class)) {
            return "ads";
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls, TelemetryConfig.class)) {
            return "telemetry";
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls, SignalsConfig.class)) {
            return "signals";
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(cls, CrashConfig.class)) {
            return "crashReporting";
        }
        throw new IllegalArgumentException("Type: " + cls);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "configType");
        switch (str.hashCode()) {
            case -60641721:
                if (str.equals("crashReporting")) {
                    return CrashConfig.class;
                }
                break;
            case 96432:
                if (str.equals("ads")) {
                    return AdConfig.class;
                }
                break;
            case 3506402:
                if (str.equals("root")) {
                    return RootConfig.class;
                }
                break;
            case 780346297:
                if (str.equals("telemetry")) {
                    return TelemetryConfig.class;
                }
                break;
            case 2088265419:
                if (str.equals("signals")) {
                    return SignalsConfig.class;
                }
                break;
        }
        throw new IllegalArgumentException("Type: " + str);
    }
}
