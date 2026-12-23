package com.inmobi.media;

import android.os.Debug;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3167vf {
    public static final CrashConfig a;

    static {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
        a = (CrashConfig) AbstractC2768g4.a.a(CrashConfig.class);
        System.currentTimeMillis();
    }

    public static void a(JSONObject jSONObject, boolean z, boolean z2, long j) {
        int i;
        int i2;
        long j2;
        long j3;
        long[] jArr;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "payload");
        if (a.getCrashConfig().getReportOOMInfo() && z) {
            AbstractC2743f5 abstractC2743f5 = z2 ? C2717e5.d : C2666c5.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2743f5, "type");
            Qa qaA = AbstractC2697da.a();
            if (qaA != null) {
                String str = abstractC2743f5.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
                qaA.a(abstractC2743f5.c, qaA.a.getInt(str, 0) + 1, true);
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2743f5, "crashType");
            Qa qaA2 = AbstractC2697da.a();
            if (qaA2 != null) {
                String str2 = abstractC2743f5.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "key");
                long j4 = qaA2.a.getLong(str2, 0L);
                String str3 = abstractC2743f5.b;
                if (j4 == 0) {
                    qaA2.a(str3, j, true);
                } else {
                    qaA2.a(str3, j - j4, true);
                }
            }
            if (z2) {
                C2717e5 c2717e5 = C2717e5.d;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2717e5, "type");
                Qa qaA3 = AbstractC2697da.a();
                if (qaA3 != null) {
                    String str4 = c2717e5.c;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "key");
                    i = qaA3.a.getInt(str4, 0);
                } else {
                    i = 0;
                }
                C2666c5 c2666c5 = C2666c5.d;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2666c5, "type");
                Qa qaA4 = AbstractC2697da.a();
                if (qaA4 != null) {
                    String str5 = c2666c5.c;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str5, "key");
                    i2 = qaA4.a.getInt(str5, 0);
                } else {
                    i2 = 0;
                }
                int i3 = i + i2;
                float f = i3 > 0 ? (i * 100.0f) / i3 : 0.0f;
                jSONObject.put("inmobiOOMCount", i);
                jSONObject.put("appOOMCount", i2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2666c5, "crashType");
                Qa qaA5 = AbstractC2697da.a();
                if (qaA5 != null) {
                    String str6 = c2666c5.b;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str6, "key");
                    j2 = qaA5.a.getLong(str6, 0L);
                } else {
                    j2 = 0;
                }
                jSONObject.put("appOomCrashInterval", j2);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2717e5, "crashType");
                Qa qaA6 = AbstractC2697da.a();
                if (qaA6 != null) {
                    String str7 = c2717e5.b;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str7, "key");
                    j3 = qaA6.a.getLong(str7, 0L);
                } else {
                    j3 = 0;
                }
                jSONObject.put("inmOOMCrashInterval", j3);
                jSONObject.put("oomRatioInMobiToApp", Float.valueOf(f));
                F5.a.getClass();
                if (F5.y()) {
                    long jLongValue = 0;
                    long jLongValue2 = 0;
                    for (Map.Entry<String, String> entry : Debug.getRuntimeStats().entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(key, "art.gc.blocking-gc-count")) {
                            com.dev47apps.obsdroidcam.N.m18273ixm(value);
                            Long lM18043DjtfZsNJMl = com.dev47apps.obsdroidcam.Lk.m18043DjtfZsNJMl(value);
                            jLongValue = lM18043DjtfZsNJMl != null ? lM18043DjtfZsNJMl.longValue() : 0L;
                        } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(key, "art.gc.gc-count")) {
                            com.dev47apps.obsdroidcam.N.m18273ixm(value);
                            Long lM18043DjtfZsNJMl2 = com.dev47apps.obsdroidcam.Lk.m18043DjtfZsNJMl(value);
                            jLongValue2 = lM18043DjtfZsNJMl2 != null ? lM18043DjtfZsNJMl2.longValue() : 0L;
                        }
                    }
                    jArr = new long[]{jLongValue, jLongValue2};
                } else {
                    jArr = null;
                }
                if (jArr != null) {
                    jSONObject.put("blockingGcCount", jArr[0]);
                    jSONObject.put("gcCount", jArr[1]);
                }
            }
        }
    }
}
