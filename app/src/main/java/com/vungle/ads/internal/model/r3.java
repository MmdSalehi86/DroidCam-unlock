package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class r3 {
    public static final q3 Companion = new q3();
    public final String a;
    public String b;

    public /* synthetic */ r3(int i, String str, String str2) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, p3.a.getDescriptor());
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public static final void a(r3 r3Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(r3Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, r3Var.a);
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) && N.m18265EcrQTnpuWeUzy(r3Var.b, "")) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, r3Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != null && N.m18265EcrQTnpuWeUzy(r3.class, obj.getClass())) {
            r3 r3Var = (r3) obj;
            if (N.m18265EcrQTnpuWeUzy(this.a, r3Var.a) && N.m18265EcrQTnpuWeUzy(this.b, r3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UnclosedAd(eventId=");
        sbA.append(this.a);
        sbA.append(", sessionId=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public r3(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "eventId");
        N.m18278jtfZsNJMlC(str2, "sessionId");
        this.a = str;
        this.b = str2;
    }

    public final void a(String str) {
        N.m18278jtfZsNJMlC(str, "<set-?>");
        this.b = str;
    }

    public /* synthetic */ r3(String str) {
        this(str, "");
    }
}
