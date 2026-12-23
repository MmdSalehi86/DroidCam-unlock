package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 {
    public static final f1 Companion = new f1();
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public /* synthetic */ g1(int i, String str, String str2, long j, String str3) {
        if (15 != (i & 15)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 15, e1.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    public static final void a(g1 g1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(g1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, g1Var.a);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, g1Var.b);
        interfaceC1859YbLdHgwGPDj.mo17514zyhKqkFVOX(c1337vc, 2, g1Var.c);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 3, g1Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, g1Var.a) && N.m18265EcrQTnpuWeUzy(this.b, g1Var.b) && this.c == g1Var.c && N.m18265EcrQTnpuWeUzy(this.d, g1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("GDPR(consentStatus=");
        sbA.append(this.a);
        sbA.append(", consentSource=");
        sbA.append(this.b);
        sbA.append(", consentTimestamp=");
        sbA.append(this.c);
        sbA.append(", consentMessageVersion=");
        sbA.append(this.d);
        sbA.append(')');
        return sbA.toString();
    }

    public g1(long j, String str, String str2, String str3) {
        N.m18278jtfZsNJMlC(str, "consentStatus");
        N.m18278jtfZsNJMlC(str2, "consentSource");
        N.m18278jtfZsNJMlC(str3, "consentMessageVersion");
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }
}
