package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class i3 {
    public static final h3 Companion = new h3();
    public final String a;
    public final boolean b;
    public final String c;

    public /* synthetic */ i3(int i, String str, boolean z, String str2) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, g3.a.getDescriptor());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public static final void a(i3 i3Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(i3Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, i3Var.a);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || i3Var.b) {
            interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 1, i3Var.b);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) && i3Var.c == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, Ak.f16505zyhKqkFVOX, i3Var.c);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return N.m18265EcrQTnpuWeUzy(this.c, "appopen");
    }

    public final boolean e() {
        return N.m18265EcrQTnpuWeUzy(this.c, "banner");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, i3Var.a) && this.b == i3Var.b && N.m18265EcrQTnpuWeUzy(this.c, i3Var.c);
    }

    public final boolean f() {
        return N.m18265EcrQTnpuWeUzy(this.c, "in_line");
    }

    public final boolean g() {
        return N.m18265EcrQTnpuWeUzy(this.c, "interstitial");
    }

    public final boolean h() {
        return N.m18265EcrQTnpuWeUzy(this.c, "mrec");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean i() {
        return N.m18265EcrQTnpuWeUzy(this.c, "native");
    }

    public final boolean j() {
        return N.m18265EcrQTnpuWeUzy(this.c, "rewarded");
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Placement(referenceId=");
        sbA.append(this.a);
        sbA.append(", headerBidding=");
        sbA.append(this.b);
        sbA.append(", type=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public i3(String str, String str2, boolean z) {
        N.m18278jtfZsNJMlC(str, "referenceId");
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean a() {
        return this.b;
    }

    public /* synthetic */ i3(String str) {
        this(str, null, false);
    }
}
