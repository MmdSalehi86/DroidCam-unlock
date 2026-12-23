package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.U3;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 {
    public static final o1 Companion = new o1();
    public final List a;
    public t0 b;
    public final Long c;
    public final String d;
    public final String e;
    public final String f;
    public final c1 g;

    public /* synthetic */ p1(int i, List list, t0 t0Var, Long l, String str, String str2, String str3, c1 c1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = t0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = c1Var;
        }
    }

    public static final void a(p1 p1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(p1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || p1Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, new C1805ixm(Ak.f16505zyhKqkFVOX), p1Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || p1Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, r0.a, p1Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || p1Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, U3.f17845zyhKqkFVOX, p1Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || p1Var.d != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, Ak.f16505zyhKqkFVOX, p1Var.d);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) || p1Var.e != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 4, Ak.f16505zyhKqkFVOX, p1Var.e);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 5) || p1Var.f != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 5, Ak.f16505zyhKqkFVOX, p1Var.f);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 6) && p1Var.g == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 6, a1.a, p1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, p1Var.a) && N.m18265EcrQTnpuWeUzy(this.b, p1Var.b) && N.m18265EcrQTnpuWeUzy(this.c, p1Var.c) && N.m18265EcrQTnpuWeUzy(this.d, p1Var.d) && N.m18265EcrQTnpuWeUzy(this.e, p1Var.e) && N.m18265EcrQTnpuWeUzy(this.f, p1Var.f) && N.m18265EcrQTnpuWeUzy(this.g, p1Var.g);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        t0 t0Var = this.b;
        int iHashCode2 = (iHashCode + (t0Var == null ? 0 : t0Var.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        c1 c1Var = this.g;
        return iHashCode6 + (c1Var != null ? c1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("RequestParam(placements=");
        sbA.append(this.a);
        sbA.append(", adSize=");
        sbA.append(this.b);
        sbA.append(", adStartTime=");
        sbA.append(this.c);
        sbA.append(", advAppId=");
        sbA.append(this.d);
        sbA.append(", placementReferenceId=");
        sbA.append(this.e);
        sbA.append(", user=");
        sbA.append(this.f);
        sbA.append(", csb=");
        sbA.append(this.g);
        sbA.append(')');
        return sbA.toString();
    }

    public p1(List list, t0 t0Var, Long l, String str, String str2, String str3, c1 c1Var) {
        this.a = list;
        this.b = t0Var;
        this.c = l;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = c1Var;
    }

    public final List a() {
        return this.a;
    }

    public final void a(t0 t0Var) {
        this.b = t0Var;
    }

    public /* synthetic */ p1(List list, Long l, String str, String str2, String str3, c1 c1Var, int i) {
        this((i & 1) != 0 ? null : list, (t0) null, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : c1Var);
    }
}
