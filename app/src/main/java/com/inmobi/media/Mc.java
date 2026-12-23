package com.inmobi.media;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorEntity;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.sdk.AppLovinSdk;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.signals.adinfo.SignalCollector;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Mc {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final SignalsConfig b;
    public static final String c;
    public static final InterfaceC1049p2 d;
    public static final InterfaceC1049p2 e;
    public static Boolean f;
    public static final InterfaceC1999vIEcrQ g;

    static {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        SignalsConfig signalsConfig = (SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class);
        b = signalsConfig;
        String topic = signalsConfig.getPublisher().getAuto().getTopic();
        if (topic.length() == 0) {
            topic = "max_revenue_events";
        }
        c = topic;
        d = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.a6
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Mc.d();
            }
        });
        e = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.b6
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(com.inmobi.media.Mc.b());
            }
        });
        g = new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.c6
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return com.inmobi.media.Mc.a((Bundle) obj, (String) obj2);
            }
        };
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Bundle bundle, String str) {
        LinkedHashMap linkedHashMapA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "topic");
        if (bundle != null) {
            try {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, c) && (linkedHashMapA = a(bundle)) != null) {
                    C2755fh.a.getClass();
                    C2755fh.a(linkedHashMapA);
                    linkedHashMapA.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final boolean b() {
        try {
            int i = AppLovinCommunicator.f16383zyhKqkFVOX;
            if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(AppLovinCommunicator.class.getMethod("getInstance", null).getReturnType(), AppLovinCommunicator.class)) {
                return false;
            }
            int i2 = AppLovinCommunicatorMessage.f16384hKqkFVOX;
            return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(AppLovinCommunicatorSubscriber.class.getMethod("onMessageReceived", AppLovinCommunicatorMessage.class).getReturnType(), Void.TYPE) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(AppLovinCommunicatorEntity.class.getMethod("getCommunicatorId", null).getReturnType(), String.class);
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public static boolean c() {
        String str;
        Boolean bool = f;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            String str2 = AppLovinSdk.VERSION;
            Object obj = AppLovinSdk.class.getField("VERSION").get(null);
            str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "-1";
            }
        } catch (Throwable unused) {
        }
        List<String> incompatibleSdkVer = b.getPublisher().getAuto().getIncompatibleSdkVer();
        Objects.toString(incompatibleSdkVer);
        boolean z = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "-1") || incompatibleSdkVer.contains(str);
        f = Boolean.valueOf(z);
        return z;
    }

    public static final SignalCollector d() {
        return new SignalCollector(AbstractC1959MlCi.m24248RSAaYb(c));
    }

    public static void a() {
        if (b.getPublisher().getAuto().getEnabled() && !c() && ((Boolean) e.getValue()).booleanValue() && c.length() != 0 && a.compareAndSet(false, true)) {
            ((SignalCollector) d.getValue()).setupAppLovinCommunicator(g);
        }
    }

    public static LinkedHashMap a(Bundle bundle) {
        boolean z;
        Object obj;
        Object obj2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "data");
        if (!a.get()) {
            return null;
        }
        SignalsConfig signalsConfig = b;
        if (!signalsConfig.getPublisher().getAuto().getEnabled()) {
            return null;
        }
        Map<String, SignalsConfig.PublisherConfig.KeyData> allowedKeys = signalsConfig.getPublisher().getAuto().getAllowedKeys();
        if (allowedKeys.isEmpty()) {
            return null;
        }
        Objects.toString(allowedKeys.keySet());
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        com.dev47apps.obsdroidcam.N.m18273ixm(setKeySet);
        if (setKeySet.contains("ad_format") && (obj2 = bundle.get("ad_format")) != null) {
            linkedHashMap.put("auto_type", obj2);
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            return null;
        }
        for (Map.Entry<String, SignalsConfig.PublisherConfig.KeyData> entry : allowedKeys.entrySet()) {
            String key = entry.getKey();
            SignalsConfig.PublisherConfig.KeyData value = entry.getValue();
            if (setKeySet.contains(key)) {
                String name = value.getName();
                if (N3.a(name) && (obj = bundle.get(key)) != null) {
                    linkedHashMap.put(name, obj);
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }
}
