package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C2093EcrQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 {
    public static final y0 Companion = new y0();
    public final Boolean a;

    public /* synthetic */ z0(int i, Boolean bool) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, x0.a.getDescriptor());
        }
        this.a = bool;
    }

    public static final void a(z0 z0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(z0Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, z0Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && N.m18265EcrQTnpuWeUzy(this.a, ((z0) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("COPPA(isCoppa=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public z0(Boolean bool) {
        this.a = bool;
    }
}
