package com.inmobi.media;

import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3272zg {
    public static final C2680cj a;

    static {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        a = new C2680cj(((double) 1) - ((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getPingSamplingFactor());
    }

    public static void a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "keyValueMap");
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "PingDBMaxLimitReached")) {
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b(str, map, EnumC3276zk.SDK);
            return;
        }
        if (a.a()) {
            double d = 1;
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
            C3027q4 c3027q5 = AbstractC2768g4.a;
            double pingSamplingFactor = d - ((TelemetryConfig) c3027q5.a(TelemetryConfig.class)).getPingSamplingFactor();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
            map.put("samplingRate", Integer.valueOf((int) ((d - ((TelemetryConfig) c3027q5.a(TelemetryConfig.class)).getSamplingFactor()) * pingSamplingFactor * ((double) 100))));
            C3172vk c3172vk2 = C3172vk.a;
            C3172vk.b(str, map, EnumC3276zk.SDK);
        }
    }
}
