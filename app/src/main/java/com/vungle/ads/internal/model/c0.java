package com.vungle.ads.internal.model;

import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C2093EcrQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public static final b0 Companion = new b0();
    public final Boolean a;
    public final String b;

    public /* synthetic */ c0(int i, Boolean bool, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, c0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, c0Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ViewAbilityInfo(isEnabled=");
        sbA.append(this.a);
        sbA.append(", extraVast=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public static final void a(c0 c0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(c0Var, DkmxfR.nlGLbygZyrTJb);
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || c0Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, c0Var.a);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) && c0Var.b == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, Ak.f16505zyhKqkFVOX, c0Var.b);
    }
}
