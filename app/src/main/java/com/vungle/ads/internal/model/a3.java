package com.vungle.ads.internal.model;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.U3;

/* JADX INFO: loaded from: classes3.dex */
public final class a3 {
    public static final z2 Companion = new z2();
    public boolean a;
    public String b;
    public Integer c;
    public float d;
    public String e;
    public int f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public float l;
    public int m;
    public boolean n;
    public int o;
    public boolean p;
    public String q;
    public String r;
    public Long s;
    public Long t;
    public Long u;
    public Long v;
    public String w;

    public /* synthetic */ a3(int i, boolean z, String str, Integer num, float f, String str2, int i2, String str3, String str4, String str5, String str6, String str7, float f2, int i3, boolean z2, int i4, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = 0.0f;
        } else {
            this.d = f;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & Segment.SHARE_MINIMUM) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = 0.0f;
        } else {
            this.l = f2;
        }
        if ((i & Buffer.SEGMENTING_THRESHOLD) == 0) {
            this.m = 1;
        } else {
            this.m = i3;
        }
        if ((i & Segment.SIZE) == 0) {
            this.n = false;
        } else {
            this.n = z2;
        }
        if ((i & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
            this.o = 1;
        } else {
            this.o = i4;
        }
        if ((32768 & i) == 0) {
            this.p = false;
        } else {
            this.p = z3;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str8;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = str9;
        }
        if ((262144 & i) == 0) {
            this.s = null;
        } else {
            this.s = l;
        }
        if ((524288 & i) == 0) {
            this.t = null;
        } else {
            this.t = l2;
        }
        if ((1048576 & i) == 0) {
            this.u = null;
        } else {
            this.u = l3;
        }
        if ((2097152 & i) == 0) {
            this.v = null;
        } else {
            this.v = l4;
        }
        if ((i & 4194304) == 0) {
            this.w = null;
        } else {
            this.w = str10;
        }
    }

    public static final void a(a3 a3Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        Float fValueOf = Float.valueOf(0.0f);
        N.m18278jtfZsNJMlC(a3Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || a3Var.a) {
            interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 0, a3Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || a3Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, Ak.f16505zyhKqkFVOX, a3Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || a3Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, C1496z.f20386zyhKqkFVOX, a3Var.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || !N.m18265EcrQTnpuWeUzy(Float.valueOf(a3Var.d), fValueOf)) {
            interfaceC1859YbLdHgwGPDj.mo17511xm(c1337vc, 3, a3Var.d);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) || a3Var.e != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 4, Ak.f16505zyhKqkFVOX, a3Var.e);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 5) || a3Var.f != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 5, a3Var.f);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 6) || a3Var.g != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 6, Ak.f16505zyhKqkFVOX, a3Var.g);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 7) || a3Var.h != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 7, Ak.f16505zyhKqkFVOX, a3Var.h);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 8) || a3Var.i != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 8, Ak.f16505zyhKqkFVOX, a3Var.i);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 9) || a3Var.j != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 9, Ak.f16505zyhKqkFVOX, a3Var.j);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 10) || a3Var.k != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 10, Ak.f16505zyhKqkFVOX, a3Var.k);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 11) || !N.m18265EcrQTnpuWeUzy(Float.valueOf(a3Var.l), fValueOf)) {
            interfaceC1859YbLdHgwGPDj.mo17511xm(c1337vc, 11, a3Var.l);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 12) || a3Var.m != 1) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 12, a3Var.m);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 13) || a3Var.n) {
            interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 13, a3Var.n);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 14) || a3Var.o != 1) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 14, a3Var.o);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 15) || a3Var.p) {
            interfaceC1859YbLdHgwGPDj.mo17487RSAaY(c1337vc, 15, a3Var.p);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 16) || a3Var.q != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 16, Ak.f16505zyhKqkFVOX, a3Var.q);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 17) || a3Var.r != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 17, Ak.f16505zyhKqkFVOX, a3Var.r);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 18) || a3Var.s != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 18, U3.f17845zyhKqkFVOX, a3Var.s);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 19) || a3Var.t != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 19, U3.f17845zyhKqkFVOX, a3Var.t);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 20) || a3Var.u != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 20, U3.f17845zyhKqkFVOX, a3Var.u);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 21) || a3Var.v != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 21, U3.f17845zyhKqkFVOX, a3Var.v);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 22) && a3Var.w == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 22, Ak.f16505zyhKqkFVOX, a3Var.w);
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void d(String str) {
        this.g = str;
    }

    public final void e(String str) {
        this.h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return this.a == a3Var.a && N.m18265EcrQTnpuWeUzy(this.b, a3Var.b) && N.m18265EcrQTnpuWeUzy(this.c, a3Var.c) && N.m18265EcrQTnpuWeUzy(Float.valueOf(this.d), Float.valueOf(a3Var.d)) && N.m18265EcrQTnpuWeUzy(this.e, a3Var.e) && this.f == a3Var.f && N.m18265EcrQTnpuWeUzy(this.g, a3Var.g) && N.m18265EcrQTnpuWeUzy(this.h, a3Var.h) && N.m18265EcrQTnpuWeUzy(this.i, a3Var.i) && N.m18265EcrQTnpuWeUzy(this.j, a3Var.j) && N.m18265EcrQTnpuWeUzy(this.k, a3Var.k) && N.m18265EcrQTnpuWeUzy(Float.valueOf(this.l), Float.valueOf(a3Var.l)) && this.m == a3Var.m && this.n == a3Var.n && this.o == a3Var.o && this.p == a3Var.p && N.m18265EcrQTnpuWeUzy(this.q, a3Var.q) && N.m18265EcrQTnpuWeUzy(this.r, a3Var.r) && N.m18265EcrQTnpuWeUzy(this.s, a3Var.s) && N.m18265EcrQTnpuWeUzy(this.t, a3Var.t) && N.m18265EcrQTnpuWeUzy(this.u, a3Var.u) && N.m18265EcrQTnpuWeUzy(this.v, a3Var.v) && N.m18265EcrQTnpuWeUzy(this.w, a3Var.w);
    }

    public final void f(String str) {
        this.q = str;
    }

    public final void g(String str) {
        this.w = str;
    }

    public final void h(String str) {
        this.j = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v59 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iFloatToIntBits = (Float.floatToIntBits(this.d) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str2 = this.e;
        int iHashCode2 = (this.f + ((iFloatToIntBits + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iFloatToIntBits2 = (this.m + ((Float.floatToIntBits(this.l) + ((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31)) * 31)) * 31;
        boolean z2 = this.n;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (this.o + ((iFloatToIntBits2 + r2) * 31)) * 31;
        boolean z3 = this.p;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        String str8 = this.q;
        int iHashCode7 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l = this.s;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.t;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.u;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.v;
        int iHashCode12 = (iHashCode11 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str10 = this.w;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void i(String str) {
        this.i = str;
    }

    public final void j(String str) {
        this.k = str;
    }

    public final String toString() {
        return "VungleExt(isGooglePlayServicesAvailable=" + this.a + ", appSetId=" + this.b + ", appSetIdScope=" + this.c + ", batteryLevel=" + this.d + ", batteryState=" + this.e + ", batterySaverEnabled=" + this.f + ", connectionType=" + this.g + ", connectionTypeDetail=" + this.h + ", locale=" + this.i + ", language=" + this.j + ", timeZone=" + this.k + ", volumeLevel=" + this.l + ", soundEnabled=" + this.m + ", isTv=" + this.n + ", sdCardAvailable=" + this.o + ", isSideloadEnabled=" + this.p + ", gaid=" + this.q + ", amazonAdvertisingId=" + this.r + ", sit=" + this.s + ", oit=" + this.t + ", ort=" + this.u + ", obt=" + this.v + ", gpVersion=" + this.w + ')';
    }

    public a3(boolean z, String str, Integer num, float f, String str2, int i, String str3, String str4, String str5, String str6, String str7, float f2, int i2, boolean z2, int i3, boolean z3, String str8, String str9, Long l, Long l2, Long l3, Long l4, String str10) {
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = f;
        this.e = str2;
        this.f = i;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = str7;
        this.l = f2;
        this.m = i2;
        this.n = z2;
        this.o = i3;
        this.p = z3;
        this.q = str8;
        this.r = str9;
        this.s = l;
        this.t = l2;
        this.u = l3;
        this.v = l4;
        this.w = str10;
    }

    public final void b(float f) {
        this.l = f;
    }

    public final void c(int i) {
        this.m = i;
    }

    public final void d(Long l) {
        this.s = l;
    }

    public final void b(boolean z) {
        this.n = z;
    }

    public final void c(Long l) {
        this.u = l;
    }

    public final void b(int i) {
        this.o = i;
    }

    public final void b(Long l) {
        this.t = l;
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(Integer num) {
        this.c = num;
    }

    public final void a(float f) {
        this.d = f;
    }

    public final void a(int i) {
        this.f = i;
    }

    public final void a() {
        this.p = false;
    }

    public final void a(String str) {
        this.r = str;
    }

    public final void a(Long l) {
        this.v = l;
    }

    public /* synthetic */ a3() {
        this(false, null, null, 0.0f, null, 0, null, null, null, null, null, 0.0f, 1, false, 1, false, null, null, null, null, null, null, null);
    }
}
