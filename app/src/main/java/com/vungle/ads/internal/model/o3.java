package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class o3 {
    public static final n3 Companion = new n3();
    public final b3 a;
    public final s1 b;
    public final m1 c;
    public final l3 d;
    public final int e;

    public /* synthetic */ o3(int i, b3 b3Var, s1 s1Var, m1 m1Var, l3 l3Var, int i2) {
        if (17 != (i & 17)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 17, m3.a.getDescriptor());
        }
        this.a = b3Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = s1Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = m1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l3Var;
        }
        this.e = i2;
    }

    public static final void a(o3 o3Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(o3Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 0, w2.a, o3Var.a);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || o3Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, q1.a, o3Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || o3Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, k1.a, o3Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || o3Var.d != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, j3.a, o3Var.d);
        }
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 4, o3Var.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, o3Var.a) && N.m18265EcrQTnpuWeUzy(this.b, o3Var.b) && N.m18265EcrQTnpuWeUzy(this.c, o3Var.c) && N.m18265EcrQTnpuWeUzy(this.d, o3Var.d) && this.e == o3Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        s1 s1Var = this.b;
        int iHashCode2 = (iHashCode + (s1Var == null ? 0 : s1Var.hashCode())) * 31;
        m1 m1Var = this.c;
        int iHashCode3 = (iHashCode2 + (m1Var == null ? 0 : m1Var.hashCode())) * 31;
        l3 l3Var = this.d;
        return this.e + ((iHashCode3 + (l3Var != null ? l3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RtbToken(device=");
        sbA.append(this.a);
        sbA.append(", user=");
        sbA.append(this.b);
        sbA.append(", ext=");
        sbA.append(this.c);
        sbA.append(", request=");
        sbA.append(this.d);
        sbA.append(", ordinalView=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public o3(b3 b3Var, s1 s1Var, m1 m1Var, l3 l3Var, int i) {
        N.m18278jtfZsNJMlC(b3Var, "device");
        this.a = b3Var;
        this.b = s1Var;
        this.c = m1Var;
        this.d = l3Var;
        this.e = i;
    }
}
