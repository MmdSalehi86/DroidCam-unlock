package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {
    public static final k0 Companion = new k0();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ l0(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 7, j0.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static final void a(l0 l0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(l0Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, l0Var.a);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, l0Var.b);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 2, l0Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, l0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, l0Var.b) && N.m18265EcrQTnpuWeUzy(this.c, l0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AppNode(bundle=");
        sbA.append(this.a);
        sbA.append(", ver=");
        sbA.append(this.b);
        sbA.append(", appId=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public l0(String str, String str2, String str3) {
        N.m18278jtfZsNJMlC(str, "bundle");
        N.m18278jtfZsNJMlC(str2, "ver");
        N.m18278jtfZsNJMlC(str3, "appId");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
