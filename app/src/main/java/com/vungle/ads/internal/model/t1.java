package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 {
    public static final d1 Companion = new d1();
    public final b3 a;
    public final l0 b;
    public final s1 c;
    public m1 d;
    public p1 e;

    public /* synthetic */ t1(int i, b3 b3Var, l0 l0Var, s1 s1Var, m1 m1Var, p1 p1Var) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, q0.a.getDescriptor());
        }
        this.a = b3Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = s1Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = m1Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = p1Var;
        }
    }

    public static final void a(t1 t1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(t1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 0, w2.a, t1Var.a);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || t1Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, j0.a, t1Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || t1Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, q1.a, t1Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || t1Var.d != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, k1.a, t1Var.d);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) && t1Var.e == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 4, n1.a, t1Var.e);
    }

    public final m1 b() {
        return this.d;
    }

    public final p1 c() {
        return this.e;
    }

    public final s1 d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, t1Var.a) && N.m18265EcrQTnpuWeUzy(this.b, t1Var.b) && N.m18265EcrQTnpuWeUzy(this.c, t1Var.c) && N.m18265EcrQTnpuWeUzy(this.d, t1Var.d) && N.m18265EcrQTnpuWeUzy(this.e, t1Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        l0 l0Var = this.b;
        int iHashCode2 = (iHashCode + (l0Var == null ? 0 : l0Var.hashCode())) * 31;
        s1 s1Var = this.c;
        int iHashCode3 = (iHashCode2 + (s1Var == null ? 0 : s1Var.hashCode())) * 31;
        m1 m1Var = this.d;
        int iHashCode4 = (iHashCode3 + (m1Var == null ? 0 : m1Var.hashCode())) * 31;
        p1 p1Var = this.e;
        return iHashCode4 + (p1Var != null ? p1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CommonRequestBody(device=");
        sbA.append(this.a);
        sbA.append(", app=");
        sbA.append(this.b);
        sbA.append(", user=");
        sbA.append(this.c);
        sbA.append(", ext=");
        sbA.append(this.d);
        sbA.append(", request=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public t1(b3 b3Var, l0 l0Var, s1 s1Var, m1 m1Var, p1 p1Var) {
        N.m18278jtfZsNJMlC(b3Var, "device");
        this.a = b3Var;
        this.b = l0Var;
        this.c = s1Var;
        this.d = m1Var;
        this.e = p1Var;
    }

    public final b3 a() {
        return this.a;
    }

    public final void a(m1 m1Var) {
        this.d = m1Var;
    }

    public final void a(p1 p1Var) {
        this.e = p1Var;
    }

    public /* synthetic */ t1(b3 b3Var, l0 l0Var, s1 s1Var) {
        this(b3Var, l0Var, s1Var, null, null);
    }
}
