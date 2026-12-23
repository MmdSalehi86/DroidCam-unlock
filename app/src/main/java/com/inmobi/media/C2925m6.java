package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2925m6 {
    public final ArrayList a;
    public final String b;

    public C2925m6(String str, ArrayList arrayList) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "eventIDs");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "payload");
        this.a = arrayList;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2925m6)) {
            return false;
        }
        C2925m6 c2925m6 = (C2925m6) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2925m6.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2925m6.b);
    }

    public final int hashCode() {
        return AbstractC1606lCixm.m22674zyhKqkFVOX(false) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "EventPayload(eventIDs=" + this.a + ", payload=" + this.b + ", shouldFlushOnFailure=false)";
    }
}
