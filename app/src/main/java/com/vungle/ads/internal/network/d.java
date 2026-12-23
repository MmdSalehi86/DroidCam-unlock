package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.X2;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final c Companion = new c();
    public final g a;
    public final Map b;
    public final String c;
    public int d;
    public int e;
    public String f;

    public /* synthetic */ d(int i, g gVar, Map map, String str, int i2, int i3, String str2) {
        if (16 != (i & 16)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 16, b.a.getDescriptor());
        }
        this.a = (i & 1) == 0 ? g.GET : gVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i2;
        }
        this.e = i3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
    }

    public static d a(d dVar, int i) {
        g gVar = dVar.a;
        Map map = dVar.b;
        String str = dVar.c;
        int i2 = dVar.e;
        String str2 = dVar.f;
        N.m18278jtfZsNJMlC(gVar, "method");
        return new d(gVar, map, str, i, i2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && N.m18265EcrQTnpuWeUzy(this.b, dVar.b) && N.m18265EcrQTnpuWeUzy(this.c, dVar.c) && this.d == dVar.d && this.e == dVar.e && N.m18265EcrQTnpuWeUzy(this.f, dVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (this.e + ((this.d + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("FailedTpat(method=");
        sbA.append(this.a);
        sbA.append(", headers=");
        sbA.append(this.b);
        sbA.append(", body=");
        sbA.append(this.c);
        sbA.append(", retryAttempt=");
        sbA.append(this.d);
        sbA.append(", retryCount=");
        sbA.append(this.e);
        sbA.append(", tpatKey=");
        sbA.append(this.f);
        sbA.append(')');
        return sbA.toString();
    }

    public static final void a(d dVar, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(dVar, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || dVar.a != g.GET) {
            interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 0, e.a, dVar.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || dVar.b != null) {
            Ak ak = Ak.f16505zyhKqkFVOX;
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, new X2(ak, ak), dVar.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || dVar.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, Ak.f16505zyhKqkFVOX, dVar.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || dVar.d != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 3, dVar.d);
        }
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 4, dVar.e);
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 5) && dVar.f == null) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 5, Ak.f16505zyhKqkFVOX, dVar.f);
    }

    public d(g gVar, Map map, String str, int i, int i2, String str2) {
        N.m18278jtfZsNJMlC(gVar, "method");
        this.a = gVar;
        this.b = map;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
    }

    public final int a() {
        return this.d;
    }
}
