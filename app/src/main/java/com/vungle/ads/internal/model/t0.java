package com.vungle.ads.internal.model;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 {
    public static final s0 Companion = new s0();
    public final int a;
    public final int b;

    public t0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.a == t0Var.a && this.b == t0Var.b;
    }

    public final int hashCode() {
        return this.b + (this.a * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdSizeParam(width=");
        sbA.append(this.a);
        sbA.append(", height=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public static final void a(t0 t0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(t0Var, FVRkcAUBdBL.fpbgYw);
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 0, t0Var.a);
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 1, t0Var.b);
    }

    public /* synthetic */ t0(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 3, r0.a.getDescriptor());
        }
        this.a = i2;
        this.b = i3;
    }
}
