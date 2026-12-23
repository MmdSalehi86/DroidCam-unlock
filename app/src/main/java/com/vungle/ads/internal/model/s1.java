package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 {
    public static final r1 Companion = new r1();
    public g1 a;
    public w0 b;
    public z0 c;
    public FirstPartyData d;
    public j1 e;

    public /* synthetic */ s1(int i, g1 g1Var, w0 w0Var, z0 z0Var, FirstPartyData firstPartyData, j1 j1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = g1Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = w0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = z0Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = firstPartyData;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = j1Var;
        }
    }

    public static final void a(s1 s1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(s1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || s1Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, e1.a, s1Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || s1Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, u0.a, s1Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || s1Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, x0.a, s1Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || s1Var.d != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, FirstPartyData$$serializer.INSTANCE, s1Var.d);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) && s1Var.e == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 4, h1.a, s1Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, s1Var.a) && N.m18265EcrQTnpuWeUzy(this.b, s1Var.b) && N.m18265EcrQTnpuWeUzy(this.c, s1Var.c) && N.m18265EcrQTnpuWeUzy(this.d, s1Var.d) && N.m18265EcrQTnpuWeUzy(this.e, s1Var.e);
    }

    public final int hashCode() {
        g1 g1Var = this.a;
        int iHashCode = (g1Var == null ? 0 : g1Var.hashCode()) * 31;
        w0 w0Var = this.b;
        int iHashCode2 = (iHashCode + (w0Var == null ? 0 : w0Var.a.hashCode())) * 31;
        z0 z0Var = this.c;
        int iHashCode3 = (iHashCode2 + (z0Var == null ? 0 : z0Var.hashCode())) * 31;
        FirstPartyData firstPartyData = this.d;
        int iHashCode4 = (iHashCode3 + (firstPartyData == null ? 0 : firstPartyData.hashCode())) * 31;
        j1 j1Var = this.e;
        return iHashCode4 + (j1Var != null ? j1Var.a.hashCode() : 0);
    }

    public s1(g1 g1Var, w0 w0Var, z0 z0Var, FirstPartyData firstPartyData, j1 j1Var) {
        this.a = g1Var;
        this.b = w0Var;
        this.c = z0Var;
        this.d = firstPartyData;
        this.e = j1Var;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("User(gdpr=");
        sbA.append(this.a);
        sbA.append(", ccpa=");
        sbA.append(this.b);
        sbA.append(", coppa=");
        sbA.append(this.c);
        sbA.append(", fpd=");
        sbA.append(this.d);
        sbA.append(IYMZFCeqcg.pdCmjg);
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }
}
