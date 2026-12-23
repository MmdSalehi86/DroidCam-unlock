package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.inmobi.media.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2672cb {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    public static void a(String str, C2904lb c2904lb, String str2, Long l) {
        Integer numValueOf;
        int i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "telemetryEventName");
        if (c2904lb != null) {
            if (str2 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "reason");
                switch (str2) {
                    case "PAGE_COMMIT_VISIBLE":
                        i = 2404;
                        break;
                    case "LOADER_TIMEOUT":
                        i = 2405;
                        break;
                    case "RECEIVED_ERROR":
                        i = 2403;
                        break;
                    case "UNKNOWN":
                        i = 2407;
                        break;
                    case "RENDER_PROCESS_GONE":
                        i = 2401;
                        break;
                    case "RECEIVED_HTTP_ERROR":
                        i = 2402;
                        break;
                    case "ACTIVITY_STOP":
                        i = 2406;
                        break;
                    default:
                        i = 0;
                        break;
                }
                numValueOf = Integer.valueOf(i);
            } else {
                numValueOf = null;
            }
            LinkedHashMap linkedHashMapA = a(c2904lb, numValueOf);
            if (l != null) {
                linkedHashMapA.put("latency", Long.valueOf(l.longValue()));
            }
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2646bb(linkedHashMapA, str, null), 3, null);
        }
    }

    public static void a(Za za, C2904lb c2904lb, Integer num, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "funnelState");
        if (c2904lb == null || za.c <= c2904lb.e) {
            return;
        }
        LinkedHashMap linkedHashMapA = a(c2904lb, num);
        long j = c2904lb.d;
        if (j != 0) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            linkedHashMapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        c2904lb.e = za.c;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2620ab(linkedHashMapA, za, null), 3, null);
        int i = c2904lb.c;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        if (i > ((TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class)).getLpConfig().getMaxFunnelsToTrackPerAd() || interfaceC1999vIEcrQ == null) {
            return;
        }
        String str = za.b;
        String str2 = c2904lb.f;
        if (str2 == null) {
            str2 = c2904lb.a.i;
        }
        interfaceC1999vIEcrQ.invoke(str, com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("$OPENMODE", str2), AbstractC1393wn.m21734zyhKqkFVOX("$URLTYPE", c2904lb.b)));
    }

    public static String a(String str) {
        if (str == null || str.length() == 0 || !com.dev47apps.obsdroidcam.Pk.m18505zyhKq(str, "://", false, 2, null)) {
            return "invalid";
        }
        if (com.dev47apps.obsdroidcam.Mk.m18197XoBRSAaYbLdHgw(str, "inmobideeplink://", true)) {
            return "inmobideeplink";
        }
        if (com.dev47apps.obsdroidcam.Mk.m18197XoBRSAaYbLdHgw(str, "inmobinativebrowser://", true)) {
            return "inmobinativebrowser";
        }
        if (com.dev47apps.obsdroidcam.Mk.m18197XoBRSAaYbLdHgw(str, "https://", true)) {
            return "https";
        }
        if (com.dev47apps.obsdroidcam.Mk.m18197XoBRSAaYbLdHgw(str, "http://", true)) {
            return "http";
        }
        return com.dev47apps.obsdroidcam.Mk.m18197XoBRSAaYbLdHgw(str, "market://", true) ? "market" : "deeplink";
    }

    public static LinkedHashMap a(C2904lb c2904lb, Integer num) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plType", c2904lb.a.c);
        linkedHashMap.put("impressionId", c2904lb.a.b);
        linkedHashMap.put("plId", Long.valueOf(c2904lb.a.a));
        linkedHashMap.put("adType", c2904lb.a.d);
        linkedHashMap.put("markupType", c2904lb.a.e);
        linkedHashMap.put("creativeType", c2904lb.a.f);
        linkedHashMap.put("metadataBlob", c2904lb.a.g);
        linkedHashMap.put("isRewarded", Boolean.valueOf(c2904lb.a.h));
        String str = c2904lb.f;
        if (str == null) {
            str = c2904lb.a.i;
        }
        linkedHashMap.put("trigger", str);
        linkedHashMap.put("urlType", c2904lb.b);
        if (num != null) {
            linkedHashMap.put("errorCode", num);
        }
        return linkedHashMap;
    }
}
