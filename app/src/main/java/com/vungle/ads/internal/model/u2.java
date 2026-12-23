package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class u2 {
    public static final t2 Companion = new t2();
    public final k2 a;
    public final o2 b;

    public /* synthetic */ u2(int i, k2 k2Var, o2 o2Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = k2Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = o2Var;
        }
    }

    public static final void a(u2 u2Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(u2Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || u2Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, i2.a, u2Var.a);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) && u2Var.b == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, l2.a, u2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, u2Var.a) && N.m18265EcrQTnpuWeUzy(this.b, u2Var.b);
    }

    public final int hashCode() {
        k2 k2Var = this.a;
        int iHashCode = (k2Var == null ? 0 : k2Var.hashCode()) * 31;
        o2 o2Var = this.b;
        return iHashCode + (o2Var != null ? o2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UserPrivacy(gdpr=");
        sbA.append(this.a);
        sbA.append(", iab=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
