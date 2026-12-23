package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.U3;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 {
    public static final z1 Companion = new z1();
    public final Long a;
    public final Integer b;

    public /* synthetic */ a2(int i, Long l, Integer num) {
        this.a = (i & 1) == 0 ? 1000L : l;
        if ((i & 2) == 0) {
            this.b = 3;
        } else {
            this.b = num;
        }
    }

    public static final void a(a2 a2Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        Integer num;
        Long l;
        N.m18278jtfZsNJMlC(a2Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || (l = a2Var.a) == null || l.longValue() != 1000) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, U3.f17845zyhKqkFVOX, a2Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || (num = a2Var.b) == null || num.intValue() != 3) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, C1496z.f20386zyhKqkFVOX, a2Var.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, a2Var.a) && N.m18265EcrQTnpuWeUzy(this.b, a2Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CleverCache(diskSize=");
        sbA.append(this.a);
        sbA.append(", diskPercentage=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
