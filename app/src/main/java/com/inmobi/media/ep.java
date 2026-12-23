package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ep extends H2 {
    public final Map a;
    public final List b;

    public /* synthetic */ ep(Map map, ArrayList arrayList, int i) {
        this((i & 1) != 0 ? com.dev47apps.obsdroidcam.V4.m19188oBRSAaY() : map, (i & 2) != 0 ? AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl() : arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ep)) {
            return false;
        }
        ep epVar = (ep) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, epVar.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, epVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WithExtras(macros=" + this.a + ", trackers=" + this.b + ")";
    }

    public ep(Map map, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "trackers");
        this.a = map;
        this.b = list;
    }
}
