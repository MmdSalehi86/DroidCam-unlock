package com.vungle.ads.internal.signals;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final l Companion = new l();
    public final Long a;
    public final long b;
    public String c;
    public final long d;
    public String e;
    public long f;
    public int g;
    public long h;
    public long i;

    public /* synthetic */ m(int i, String str, long j, String str2, long j2, int i2) {
        if (2 != (i & 2)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 2, k.a.getDescriptor());
        }
        this.a = 0L;
        this.b = 0L;
        if ((i & 1) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.d = j;
        if ((i & 4) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 8) == 0) {
            this.f = 0L;
        } else {
            this.f = j2;
        }
        if ((i & 16) == 0) {
            this.g = 0;
        } else {
            this.g = i2;
        }
        this.h = 0L;
        this.i = 0L;
        this.d = a(0L, 0L);
    }

    public static final void a(m mVar, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(mVar, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || mVar.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, Ak.f16505zyhKqkFVOX, mVar.c);
        }
        interfaceC1859YbLdHgwGPDj.mo17514zyhKqkFVOX(c1337vc, 1, mVar.d);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || mVar.e != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, Ak.f16505zyhKqkFVOX, mVar.e);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || mVar.f != 0) {
            interfaceC1859YbLdHgwGPDj.mo17514zyhKqkFVOX(c1337vc, 3, mVar.f);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) && mVar.g == 0) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 4, mVar.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, mVar.a) && this.b == mVar.b;
    }

    public final int hashCode() {
        Long l = this.a;
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("SignaledAd(lastAdLoadTime=");
        sbA.append(this.a);
        sbA.append(", loadAdTime=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public final void a(String str) {
        this.e = str;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(long j) {
        this.h = j;
    }

    public m(Long l, long j) {
        this.a = l;
        this.b = j;
        this.d = a(l, j);
    }

    public static long a(Long l, long j) {
        if (l == null) {
            return -1L;
        }
        long jLongValue = j - l.longValue();
        if (jLongValue < 0) {
            return -1L;
        }
        return jLongValue;
    }
}
