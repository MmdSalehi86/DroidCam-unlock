package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.z8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3264z8 {
    public final ArrayList a;
    public final Map b;
    public final String c;
    public final String d;
    public final boolean e;

    public C3264z8(ArrayList arrayList, Map map, String str, String str2, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "omidTrackers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "customReferenceData");
        this.a = arrayList;
        this.b = map;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3264z8)) {
            return false;
        }
        C3264z8 c3264z8 = (C3264z8) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3264z8.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3264z8.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c3264z8.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, c3264z8.d) && this.e == c3264z8.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        return AbstractC1606lCixm.m22674zyhKqkFVOX(this.e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "HybridOmidInfo(omidTrackers=" + this.a + ", macros=" + this.b + ", customReferenceData=" + this.c + ", contentUrl=" + this.d + ", isolateVerificationScripts=" + this.e + ")";
    }
}
