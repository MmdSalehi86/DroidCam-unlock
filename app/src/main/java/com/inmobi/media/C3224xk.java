package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.Zp;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3224xk {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final List f;
    public final double g;

    public C3224xk(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List list, double d) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "priorityEventsList");
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = list;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3224xk)) {
            return false;
        }
        C3224xk c3224xk = (C3224xk) obj;
        return this.a == c3224xk.a && this.b == c3224xk.b && this.c == c3224xk.c && this.d == c3224xk.d && this.e == c3224xk.e && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, c3224xk.f) && Double.compare(this.g, c3224xk.g) == 0;
    }

    public final int hashCode() {
        return Zp.m19554zyhKqkFVOX(this.g) + ((this.f.hashCode() + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.e) + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.d) + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.c) + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.b) + (AbstractC1606lCixm.m22674zyhKqkFVOX(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TelemetryConfigMetaData(isTelemetryEnabled=" + this.a + ", isImageEnabled=" + this.b + ", isGIFEnabled=" + this.c + ", isVideoEnabled=" + this.d + ", isGeneralEventsDisabled=" + this.e + ", priorityEventsList=" + this.f + ", samplingFactor=" + this.g + ")";
    }
}
