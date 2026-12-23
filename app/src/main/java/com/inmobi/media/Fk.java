package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Fk {
    public final C3075s1 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public String f;

    public Fk(C3075s1 c3075s1, String str, String str2, String str3, String str4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "markupType");
        this.a = c3075s1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final LinkedHashMap a() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C3075s1 c3075s1 = this.a;
        if (c3075s1 != null) {
            linkedHashMap.put("adType", c3075s1.a.m());
        }
        C3075s1 c3075s2 = this.a;
        if (c3075s2 != null) {
            linkedHashMap.put("plId", Long.valueOf(c3075s2.a.l.a));
        }
        C3075s1 c3075s3 = this.a;
        if (c3075s3 != null && (str = c3075s3.a.l.f) != null) {
            linkedHashMap.put("plType", str);
        }
        C3075s1 c3075s4 = this.a;
        String str2 = null;
        if (c3075s4 != null) {
            AdSet adSetS = c3075s4.a.s();
            Boolean boolValueOf = adSetS != null ? Boolean.valueOf(adSetS.getIsRewarded()) : null;
            if (boolValueOf != null) {
                linkedHashMap.put("isRewarded", boolValueOf);
            }
        }
        String str3 = this.c;
        if (str3 != null) {
            linkedHashMap.put("creativeId", str3);
        }
        String str4 = this.b;
        if (str4 != null) {
            linkedHashMap.put("creativeType", str4);
        }
        linkedHashMap.put("markupType", this.e);
        String str5 = this.f;
        if (str5 != null) {
            str2 = str5;
        } else {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("triggerSource");
        }
        linkedHashMap.put("trigger", str2);
        C3075s1 c3075s5 = this.a;
        if (c3075s5 != null && c3075s5.a().length() > 0) {
            linkedHashMap.put("metadataBlob", this.a.a());
        }
        return linkedHashMap;
    }

    public final void b() {
        Gk gk;
        AtomicBoolean atomicBoolean;
        C3075s1 c3075s1 = this.a;
        if (c3075s1 == null || (gk = c3075s1.b) == null || (atomicBoolean = gk.a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = a();
            linkedHashMapA.put("networkType", F5.g());
            linkedHashMapA.put("errorCode", (short) 2177);
            String str = this.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AdImpressionSuccessful", linkedHashMapA, EnumC3276zk.SDK);
        }
    }

    public final void c() {
        Gk gk;
        AtomicBoolean atomicBoolean;
        C3075s1 c3075s1 = this.a;
        if (c3075s1 == null || (gk = c3075s1.b) == null || (atomicBoolean = gk.a) == null || !atomicBoolean.getAndSet(true)) {
            LinkedHashMap linkedHashMapA = a();
            linkedHashMapA.put("networkType", F5.g());
            linkedHashMapA.put("errorCode", (short) 0);
            String str = this.d;
            if (str == null) {
                str = "";
            }
            linkedHashMapA.put("impressionId", str);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("AdImpressionSuccessful", linkedHashMapA, EnumC3276zk.SDK);
        }
    }
}
