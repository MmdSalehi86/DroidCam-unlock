package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Zp;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 {
    public static final b1 Companion = new b1();
    public final double a;
    public final int b;
    public final boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public c1(double d, int i, boolean z, String str, String str2, String str3, String str4) {
        N.m18278jtfZsNJMlC(str, "parentAuctionId");
        N.m18278jtfZsNJMlC(str2, "creativeId");
        N.m18278jtfZsNJMlC(str3, "adUnitId");
        this.a = d;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public static final void a(c1 c1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(c1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17513OXoBRSAaYbL(c1337vc, 0, c1Var.a);
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 1, c1Var.b);
        interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 2, c1Var.c);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 3, c1Var.d);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 4, c1Var.e);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 5, c1Var.f);
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 6) && c1Var.g == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 6, Ak.f16505zyhKqkFVOX, c1Var.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return N.m18265EcrQTnpuWeUzy(Double.valueOf(this.a), Double.valueOf(c1Var.a)) && this.b == c1Var.b && this.c == c1Var.c && N.m18265EcrQTnpuWeUzy(this.d, c1Var.d) && N.m18265EcrQTnpuWeUzy(this.e, c1Var.e) && N.m18265EcrQTnpuWeUzy(this.f, c1Var.f) && N.m18265EcrQTnpuWeUzy(this.g, c1Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    public final int hashCode() {
        int iM19554zyhKqkFVOX = (this.b + (Zp.m19554zyhKqkFVOX(this.a) * 31)) * 31;
        boolean z = this.c;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iM19554zyhKqkFVOX + r0) * 31)) * 31)) * 31)) * 31;
        String str = this.g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CSBParam(bidfloor=");
        sbA.append(this.a);
        sbA.append(", phase=");
        sbA.append(this.b);
        sbA.append(", isVXWinner=");
        sbA.append(this.c);
        sbA.append(", parentAuctionId=");
        sbA.append(this.d);
        sbA.append(", creativeId=");
        sbA.append(this.e);
        sbA.append(", adUnitId=");
        sbA.append(this.f);
        sbA.append(", ext=");
        sbA.append(this.g);
        sbA.append(')');
        return sbA.toString();
    }

    public /* synthetic */ c1(int i, double d, int i2, boolean z, String str, String str2, String str3, String str4) {
        if (63 != (i & 63)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 63, a1.a.getDescriptor());
        }
        this.a = d;
        this.b = i2;
        this.c = z;
        this.d = str;
        this.e = str2;
        this.f = str3;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }
}
