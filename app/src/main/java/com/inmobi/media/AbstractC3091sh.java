package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0572ea;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.inmobi.media.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3091sh {
    public static final void a(AbstractC3065rh abstractC3065rh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3065rh, "telemetryType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (abstractC3065rh instanceof C2988oh) {
            linkedHashMap.put("trigger", ((C2988oh) abstractC3065rh).a);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("BillingClientConnectionError", linkedHashMap, EnumC3276zk.SDK);
        } else if (abstractC3065rh instanceof C3014ph) {
            linkedHashMap.put("errorCode", Short.valueOf(((C3014ph) abstractC3065rh).a));
            C3172vk c3172vk2 = C3172vk.a;
            C3172vk.b("IAPFetchFailed", linkedHashMap, EnumC3276zk.SDK);
        } else {
            if (!(abstractC3065rh instanceof C3040qh)) {
                throw new C0572ea();
            }
            C3172vk c3172vk3 = C3172vk.a;
            C3172vk.b("IAPFetchSuccess", linkedHashMap, EnumC3276zk.SDK);
        }
    }
}
