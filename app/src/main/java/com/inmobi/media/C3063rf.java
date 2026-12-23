package com.inmobi.media;

import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.rf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3063rf {
    public final Map a;

    public C3063rf(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "requestParams");
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3063rf) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, ((C3063rf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NovatiqAdData(requestParams=" + this.a + ")";
    }
}
