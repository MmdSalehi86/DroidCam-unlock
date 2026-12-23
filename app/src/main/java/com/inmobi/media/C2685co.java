package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;

/* JADX INFO: renamed from: com.inmobi.media.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2685co {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final int b;

    public C2685co(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2685co)) {
            return false;
        }
        C2685co c2685co = (C2685co) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2685co.a) && this.b == c2685co.b;
    }

    public final int hashCode() {
        return this.b + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ViewabilityTrackerConfig(coroutineScope=" + this.a + ", impressionMinDuration=" + this.b + ")";
    }
}
