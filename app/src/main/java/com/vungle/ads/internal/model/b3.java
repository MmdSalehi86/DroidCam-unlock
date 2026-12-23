package com.vungle.ads.internal.model;

import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;

/* JADX INFO: loaded from: classes3.dex */
public final class b3 {
    public static final x2 Companion = new x2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public int g;
    public String h;
    public String i;
    public Integer j;
    public a3 k;

    public /* synthetic */ b3(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, a3 a3Var) {
        if (119 != (i & 119)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 119, w2.a.getDescriptor());
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = str5;
        this.f = i2;
        this.g = i3;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
        if ((i & Segment.SHARE_MINIMUM) == 0) {
            this.k = null;
        } else {
            this.k = a3Var;
        }
    }

    public static b3 a(b3 b3Var) {
        String str = b3Var.a;
        String str2 = b3Var.b;
        String str3 = b3Var.c;
        String str4 = b3Var.d;
        String str5 = b3Var.e;
        int i = b3Var.f;
        int i2 = b3Var.g;
        String str6 = b3Var.h;
        String str7 = b3Var.i;
        Integer num = b3Var.j;
        a3 a3Var = b3Var.k;
        N.m18278jtfZsNJMlC(str, "make");
        N.m18278jtfZsNJMlC(str2, "model");
        N.m18278jtfZsNJMlC(str3, "osv");
        N.m18278jtfZsNJMlC(str5, NucPvexsjct.toveNZTLHENQYVv);
        return new b3(str, str2, str3, str4, str5, i, i2, str6, str7, num, a3Var);
    }

    public final void b(int i) {
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, b3Var.a) && N.m18265EcrQTnpuWeUzy(this.b, b3Var.b) && N.m18265EcrQTnpuWeUzy(this.c, b3Var.c) && N.m18265EcrQTnpuWeUzy(this.d, b3Var.d) && N.m18265EcrQTnpuWeUzy(this.e, b3Var.e) && this.f == b3Var.f && this.g == b3Var.g && N.m18265EcrQTnpuWeUzy(this.h, b3Var.h) && N.m18265EcrQTnpuWeUzy(this.i, b3Var.i) && N.m18265EcrQTnpuWeUzy(this.j, b3Var.j) && N.m18265EcrQTnpuWeUzy(this.k, b3Var.k);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (this.g + ((this.f + ((this.e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.j;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        a3 a3Var = this.k;
        return iHashCode5 + (a3Var != null ? a3Var.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceNode(make=" + this.a + ", model=" + this.b + ", osv=" + this.c + ", carrier=" + this.d + ", os=" + this.e + ", w=" + this.f + ", h=" + this.g + ", ua=" + this.h + ", ifa=" + this.i + ", lmt=" + this.j + ", ext=" + this.k + ')';
    }

    public b3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, a3 a3Var) {
        N.m18278jtfZsNJMlC(str, "make");
        N.m18278jtfZsNJMlC(str2, "model");
        N.m18278jtfZsNJMlC(str3, "osv");
        N.m18278jtfZsNJMlC(str5, "os");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = i2;
        this.h = str6;
        this.i = str7;
        this.j = num;
        this.k = a3Var;
    }

    public static final void a(b3 b3Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(b3Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 0, b3Var.a);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, b3Var.b);
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 2, b3Var.c);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || b3Var.d != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, Ak.f16505zyhKqkFVOX, b3Var.d);
        }
        interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 4, b3Var.e);
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 5, b3Var.f);
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 6, b3Var.g);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 7) || b3Var.h != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 7, Ak.f16505zyhKqkFVOX, b3Var.h);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 8) || b3Var.i != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 8, Ak.f16505zyhKqkFVOX, b3Var.i);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 9) || b3Var.j != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 9, C1496z.f20386zyhKqkFVOX, b3Var.j);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 10) && b3Var.k == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 10, y2.a, b3Var.k);
    }

    public final void b(String str) {
        this.h = str;
    }

    public final void a(int i) {
        this.g = i;
    }

    public final void a(String str) {
        this.i = str;
    }

    public final void a(Integer num) {
        this.j = num;
    }

    public final void a(a3 a3Var) {
        this.k = a3Var;
    }

    public /* synthetic */ b3(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6) {
        this(str, str2, str3, str4, str5, i, i2, str6, null, null, null);
    }
}
