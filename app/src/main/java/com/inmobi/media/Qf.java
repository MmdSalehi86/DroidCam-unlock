package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0670gi;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Qf {
    public static Pf a;

    public static Qa a() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        return Pa.a(context, "telemetry_once_per_app_version_store");
    }

    public static Pf a(String str) {
        Set linkedHashSet;
        Set setA;
        if (str == null) {
            str = "";
        }
        Pf pf = a;
        if (pf == null) {
            Qa qaA = a();
            String string = null;
            if (qaA != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("app_version", "key");
                string = qaA.a.getString("app_version", null);
            }
            Qa qaA2 = a();
            if (qaA2 == null || (setA = qaA2.a(AbstractC0670gi.m20364EcrQTnpuWeUzy())) == null || (linkedHashSet = AbstractC2183aYbLdHgw.m25147x30d4d93a(setA)) == null) {
                linkedHashSet = new LinkedHashSet();
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(string, str)) {
                Pf pf2 = new Pf(str, linkedHashSet);
                a = pf2;
                pf = pf2;
            } else {
                Qa qaA3 = a();
                if (qaA3 != null) {
                    qaA3.a("app_version");
                }
                Qa qaA4 = a();
                if (qaA4 != null) {
                    qaA4.a("reported_events");
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                pf = new Pf(str, linkedHashSet2);
                a = pf;
                Qa qaA5 = a();
                if (qaA5 != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    qaA5.a("app_version", str, false);
                }
                Qa qaA6 = a();
                if (qaA6 != null) {
                    qaA6.b(linkedHashSet2);
                }
            }
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(pf.a, str)) {
            return pf;
        }
        Qa qaA7 = a();
        if (qaA7 != null) {
            qaA7.a("app_version");
        }
        Qa qaA8 = a();
        if (qaA8 != null) {
            qaA8.a("reported_events");
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Pf pf3 = new Pf(str, linkedHashSet3);
        a = pf3;
        Qa qaA9 = a();
        if (qaA9 != null) {
            ConcurrentHashMap concurrentHashMap2 = Qa.b;
            qaA9.a("app_version", str, false);
        }
        Qa qaA10 = a();
        if (qaA10 != null) {
            qaA10.b(linkedHashSet3);
        }
        return pf3;
    }
}
