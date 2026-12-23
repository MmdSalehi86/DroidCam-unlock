package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 {
    public static final i1 Companion = new i1();
    public final String a;

    public /* synthetic */ j1(int i, String str) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, h1.a.getDescriptor());
        }
        this.a = str;
    }

    public static final void a(j1 j1Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(j1Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, j1Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && N.m18265EcrQTnpuWeUzy(this.a, ((j1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("IAB(tcf=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public j1(String str) {
        N.m18278jtfZsNJMlC(str, "tcf");
        this.a = str;
    }
}
