package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.CrashConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class Mh {
    public final C2820i4 a;
    public final InterfaceC1049p2 b;

    public Mh(C2820i4 c2820i4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2820i4, "configDao");
        this.a = c2820i4;
        this.b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.u8
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Mh.a();
            }
        });
    }

    public static final Sh a() {
        return new Sh((F9) Ve.b.getValue());
    }

    public static final ArrayList a(Mh mh) {
        C3130u4 c3130u4;
        C3130u4 c3130u5;
        C3130u4 c3130u6;
        C3130u4 c3130u7;
        C3130u4 c3130u8;
        ArrayList arrayList = new ArrayList();
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        C3027q4 c3027q5 = AbstractC2768g4.a;
        RootConfig rootConfig = (RootConfig) c3027q5.a(RootConfig.class);
        if (a(rootConfig, RootConfig.class)) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig2 = (RootConfig) c3027q5.a(RootConfig.class);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(RootConfig.class, RootConfig.class)) {
                c3130u8 = new C3130u4(rootConfig2.getUrlForType("root"), rootConfig2);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
                Config configA = c3027q5.a(RootConfig.class);
                c3130u8 = new C3130u4(rootConfig2.getUrlForType(configA.getType()), configA);
            }
            arrayList.add(c3130u8);
            return arrayList;
        }
        if (a(rootConfig, AdConfig.class)) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig3 = (RootConfig) c3027q5.a(RootConfig.class);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(AdConfig.class, RootConfig.class)) {
                c3130u7 = new C3130u4(rootConfig3.getUrlForType("root"), rootConfig3);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
                Config configA2 = c3027q5.a(AdConfig.class);
                c3130u7 = new C3130u4(rootConfig3.getUrlForType(configA2.getType()), configA2);
            }
            arrayList.add(c3130u7);
        }
        if (a(rootConfig, TelemetryConfig.class)) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig4 = (RootConfig) c3027q5.a(RootConfig.class);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(TelemetryConfig.class, RootConfig.class)) {
                c3130u6 = new C3130u4(rootConfig4.getUrlForType("root"), rootConfig4);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
                Config configA3 = c3027q5.a(TelemetryConfig.class);
                c3130u6 = new C3130u4(rootConfig4.getUrlForType(configA3.getType()), configA3);
            }
            arrayList.add(c3130u6);
        }
        if (a(rootConfig, SignalsConfig.class)) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig5 = (RootConfig) c3027q5.a(RootConfig.class);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(SignalsConfig.class, RootConfig.class)) {
                c3130u5 = new C3130u4(rootConfig5.getUrlForType("root"), rootConfig5);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
                Config configA4 = c3027q5.a(SignalsConfig.class);
                c3130u5 = new C3130u4(rootConfig5.getUrlForType(configA4.getType()), configA4);
            }
            arrayList.add(c3130u5);
        }
        if (a(rootConfig, CrashConfig.class)) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig6 = (RootConfig) c3027q5.a(RootConfig.class);
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(CrashConfig.class, RootConfig.class)) {
                c3130u4 = new C3130u4(rootConfig6.getUrlForType("root"), rootConfig6);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
                Config configA5 = c3027q5.a(CrashConfig.class);
                c3130u4 = new C3130u4(rootConfig6.getUrlForType(configA5.getType()), configA5);
            }
            arrayList.add(c3130u4);
        }
        return arrayList;
    }

    public static boolean a(RootConfig rootConfig, Class cls) {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(cls, "clazz");
        Config configA = AbstractC2768g4.a.a(cls);
        return configA == null || System.currentTimeMillis() - configA.getLastUpdateTimeStamp() > rootConfig.getExpiryInMillisForType(B4.a(cls));
    }
}
