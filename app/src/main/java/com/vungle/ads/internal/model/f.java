package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final e Companion = new e();
    public final Integer a;
    public final Integer b;

    public /* synthetic */ f(int i, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = num2;
        }
    }

    public static final void a(f fVar, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        Integer num;
        Integer num2;
        N.m18278jtfZsNJMlC(fVar, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || (num2 = fVar.a) == null || num2.intValue() != 0) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, C1496z.f20386zyhKqkFVOX, fVar.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || (num = fVar.b) == null || num.intValue() != 0) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, C1496z.f20386zyhKqkFVOX, fVar.b);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, fVar.a) && N.m18265EcrQTnpuWeUzy(this.b, fVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdSizeInfo(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
