package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.model.i3;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 {
    public final com.vungle.ads.internal.model.h0 a;
    public final i3 b;
    public final com.vungle.ads.internal.presenter.z c;

    public y0(com.vungle.ads.internal.model.h0 h0Var, i3 i3Var, com.vungle.ads.internal.presenter.z zVar) {
        N.m18278jtfZsNJMlC(h0Var, "adPayload");
        N.m18278jtfZsNJMlC(i3Var, "placement");
        this.a = h0Var;
        this.b = i3Var;
        this.c = zVar;
    }

    public final com.vungle.ads.internal.model.h0 a() {
        return this.a;
    }

    public final i3 b() {
        return this.b;
    }

    public final com.vungle.ads.internal.presenter.z c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, y0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, y0Var.b) && N.m18265EcrQTnpuWeUzy(this.c, y0Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        com.vungle.ads.internal.presenter.z zVar = this.c;
        return iHashCode + (zVar == null ? 0 : zVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("PendingData(adPayload=");
        sbA.append(this.a);
        sbA.append(", placement=");
        sbA.append(this.b);
        sbA.append(", presenterDelegate=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
