package com.inmobi.media;

import androidx.coordinatorlayout.vvWU.tyUi;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class Pf {
    public final String a;
    public final Set b;

    public Pf(String str, Set set) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "appVersion");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(set, "reportedEvents");
        this.a = str;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pf)) {
            return false;
        }
        Pf pf = (Pf) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, pf.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, pf.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ReporterState(appVersion=" + this.a + tyUi.YtaeSKoo + this.b + ")";
    }
}
