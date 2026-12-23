package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class z {
    public static final y Companion = new y();
    public final c0 a;

    public /* synthetic */ z(int i, c0 c0Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = c0Var;
        }
    }

    public static final void a(z zVar, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(zVar, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) && zVar.a == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, a0.a, zVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && N.m18265EcrQTnpuWeUzy(this.a, ((z) obj).a);
    }

    public final int hashCode() {
        c0 c0Var = this.a;
        if (c0Var == null) {
            return 0;
        }
        return c0Var.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ViewAbility(om=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
