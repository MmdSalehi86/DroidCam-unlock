package com.inmobi.media;

import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.C1345vk;
import com.inmobi.media.core.config.models.AdConfig;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.inmobi.media.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2648bd {
    public static final String a(String str, Zc zc, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "nativeBeaconModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "extraMacros");
        String strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(str, DkmxfR.xbcxmeYNz, String.valueOf(System.currentTimeMillis()), false, 4, null), "$LTS", String.valueOf(zc.a.g), false, 4, null), "$STS", String.valueOf(zc.a.d), false, 4, null);
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        int iNextInt = 0;
        while (iNextInt == 0) {
            iNextInt = (secureRandom.nextInt() & Integer.MAX_VALUE) % 10;
        }
        sb.append(iNextInt);
        for (int i = 1; i < 8; i++) {
            sb.append((secureRandom.nextInt() & Integer.MAX_VALUE) % 10);
        }
        String string = sb.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        String strM18194EcrQTnpuWeU2 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, "[CACHEBUSTING]", string, false, 4, null);
        String str2 = zc.b;
        if (str2 != null) {
            strM18194EcrQTnpuWeU2 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU2, "[UNIVERSALADID]", str2, false, 4, null);
        }
        String strM18194EcrQTnpuWeU3 = strM18194EcrQTnpuWeU2;
        String str3 = zc.c;
        if (str3 != null) {
            strM18194EcrQTnpuWeU3 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU3, "[ADSERVINGID]", str3, false, 4, null);
        }
        String strM18194EcrQTnpuWeU4 = strM18194EcrQTnpuWeU3;
        String str4 = zc.d;
        if (str4 != null) {
            strM18194EcrQTnpuWeU4 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU4, "[ASSETURI]", str4, false, 4, null);
        }
        int i2 = zc.e;
        C1345vk c1345vk = C1345vk.f20184zyhKqkFVOX;
        Locale locale = Locale.US;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = i2;
        String str5 = String.format(locale, "%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j))), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))), Long.valueOf(j - (timeUnit.toSeconds(j) * ((long) 1000)))}, 4));
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str5, "format(...)");
        String strM18194EcrQTnpuWeU5 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU4, "[CONTENTPLAYHEAD]", str5, false, 4, null);
        String strM18194EcrQTnpuWeU6 = strM18194EcrQTnpuWeU5;
        for (Map.Entry entry : map.entrySet()) {
            strM18194EcrQTnpuWeU6 = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU6, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
        }
        return strM18194EcrQTnpuWeU6;
    }

    public static final boolean a(C2661c0 c2661c0) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2661c0, "<this>");
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return !((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getNative().getInteraction().getBlockBeaconsOnExpiry() || c2661c0.h <= 0 || System.currentTimeMillis() < c2661c0.h;
    }
}
