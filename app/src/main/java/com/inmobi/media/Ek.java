package com.inmobi.media;

import android.os.Build;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Ek {
    public TelemetryConfig a;

    public Ek(TelemetryConfig telemetryConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(telemetryConfig, "telemetryConfig");
        this.a = telemetryConfig;
        ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{150, ModuleDescriptor.MODULE_VERSION}, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.㮶rᢙîᜎQ㥔øⱲTᜱn㒱Ì㣩p㛴uዉWᅒõ㞂e㬐U㶶ÈㄸÉ㼺Ú㙚z
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Ek.a(this.f23288hKqkFVOX, (com.inmobi.media.N2) obj);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Ek ek, N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "it");
        switch (n2.a) {
            case 150:
                Map map = n2.c;
                Object obj = map != null ? map.get("data") : null;
                ek.a("CrashEventOccurred", obj instanceof C2640b5 ? (C2640b5) obj : null);
                break;
            case 151:
                Map map2 = n2.c;
                Object obj2 = map2 != null ? map2.get("data") : null;
                C3202wo c3202wo = obj2 instanceof C3202wo ? (C3202wo) obj2 : null;
                ek.getClass();
                if (c3202wo != null && Hl.a(c3202wo)) {
                    F5.a.getClass();
                    if (!F5.t()) {
                        ek.a("MainThreadBlockedEvent", c3202wo);
                    }
                }
                break;
            case ModuleDescriptor.MODULE_VERSION /* 152 */:
                Map map3 = n2.c;
                Object obj3 = map3 != null ? map3.get("data") : null;
                ek.a(obj3 instanceof D1 ? (D1) obj3 : null);
                break;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(D1 d1) {
        if (Build.VERSION.SDK_INT < 30 || d1 == null || d1.g != 6) {
            return;
        }
        a("ANREvent", d1);
    }

    public final void a(String str, C2645ba c2645ba) {
        if (this.a.getPriorityEventsList().contains(str) && c2645ba != null && Hl.a(c2645ba)) {
            C3172vk.b(str, new LinkedHashMap(), EnumC3276zk.SDK);
        }
    }
}
