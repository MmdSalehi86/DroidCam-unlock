package com.vungle.ads.internal.model;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.C2093EcrQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class r2 {
    public static final q2 Companion = new q2();
    public final Integer a;
    public final Boolean b;

    public /* synthetic */ r2(int i, Integer num, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public static final void a(r2 r2Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(r2Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || r2Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, C1496z.f20386zyhKqkFVOX, r2Var.a);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) && r2Var.b == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, r2Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, r2Var.a) && N.m18265EcrQTnpuWeUzy(this.b, r2Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a(QoFXof.iDNvTO);
        sbA.append(this.a);
        sbA.append(", metricsEnabled=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
