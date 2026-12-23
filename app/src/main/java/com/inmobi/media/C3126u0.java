package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3126u0 {
    public final String a;
    public long b;
    public Map c;
    public String d;
    public String e;
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public String j;
    public String k;

    public C3126u0(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "mAdType");
        this.a = str;
        this.b = Long.MIN_VALUE;
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.f = string;
        this.g = "";
        this.h = "";
        this.j = "activity";
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    public final C3178w0 a() {
        String str;
        boolean z;
        if (this.b == Long.MIN_VALUE) {
            throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
        }
        long j = this.b;
        Map map = this.c;
        if (map == null || (str = (String) map.get("tp")) == null) {
            str = "";
        }
        C3178w0 c3178w0 = new C3178w0(j, str, this.a, this.e);
        c3178w0.d = this.d;
        c3178w0.c = this.c;
        String str2 = this.g;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "<set-?>");
        c3178w0.h = str2;
        String str3 = this.h;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "<set-?>");
        c3178w0.i = str3;
        Map map2 = this.c;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(map2 != null ? (String) map2.get("ab-type") : null, "inline")) {
            if (AbstractC2183aYbLdHgw.m25144lCixm(C3178w0.n, map2 != null ? (String) map2.get("tp") : null)) {
                String str4 = map2 != null ? (String) map2.get("ab-ad-slot") : null;
                if (str4 == null || str4.length() == 0) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        c3178w0.j = z;
        String str5 = this.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str5, "<set-?>");
        c3178w0.k = str5;
        c3178w0.g = this.f;
        c3178w0.l = this.i;
        c3178w0.m = this.k;
        return c3178w0;
    }
}
