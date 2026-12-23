package com.vungle.ads.internal.signals;

import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1292uc;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.model.p3;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final b Companion = new b();
    public final int a;
    public final String b;
    public long c;
    public List d;
    public long e;
    public int f;
    public List g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public c(int i) {
        this.a = i;
        String string = UUID.randomUUID().toString();
        N.m18281oBRSAaY(string, "randomUUID().toString()");
        this.b = string;
        this.c = System.currentTimeMillis() / 1000;
        this.d = new ArrayList();
        this.g = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    public static final void a(c cVar, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        N.m18278jtfZsNJMlC(cVar, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 0, cVar.a);
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1)) {
            interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, cVar.b);
        } else {
            String str = cVar.b;
            String string = UUID.randomUUID().toString();
            N.m18281oBRSAaY(string, "randomUUID().toString()");
            if (!N.m18265EcrQTnpuWeUzy(str, string)) {
                interfaceC1859YbLdHgwGPDj.mo17510jtfZsNJMlC(c1337vc, 1, cVar.b);
            }
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || cVar.c != System.currentTimeMillis() / 1000) {
            interfaceC1859YbLdHgwGPDj.mo17514zyhKqkFVOX(c1337vc, 2, cVar.c);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3) || !N.m18265EcrQTnpuWeUzy(cVar.d, new ArrayList())) {
            interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 3, new C1805ixm(k.a), cVar.d);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 4) || cVar.e != 0) {
            interfaceC1859YbLdHgwGPDj.mo17514zyhKqkFVOX(c1337vc, 4, cVar.e);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 5) || cVar.f != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 5, cVar.f);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 6) || !N.m18265EcrQTnpuWeUzy(cVar.g, new ArrayList())) {
            interfaceC1859YbLdHgwGPDj.mo17500ixm(c1337vc, 6, new C1805ixm(p3.a), cVar.g);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 7) || cVar.h != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 7, cVar.h);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 8) || cVar.i != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 8, cVar.i);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 9) || cVar.j != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 9, cVar.j);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 10) || cVar.k != 0) {
            interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 10, cVar.k);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 11) && cVar.l == 0) {
            return;
        }
        interfaceC1859YbLdHgwGPDj.mo17479fZsNJMl(c1337vc, 11, cVar.l);
    }

    public final List b() {
        return this.d;
    }

    public final List c() {
        return this.g;
    }

    public final void d(int i) {
        this.k = i;
    }

    public final void e(int i) {
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("SessionData(sessionCount=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }

    public final void b(int i) {
        this.l = i;
    }

    public final void c(int i) {
        this.j = i;
    }

    public /* synthetic */ c(int i, int i2, String str, long j, List list, long j2, int i3, List list2, int i4, int i5, int i6, int i7, int i8) {
        if (1 != (i & 1)) {
            AbstractC1292uc.m21588zyhKqkFVOX(i, 1, a.a.getDescriptor());
        }
        this.a = i2;
        if ((i & 2) == 0) {
            String string = UUID.randomUUID().toString();
            N.m18281oBRSAaY(string, "randomUUID().toString()");
            this.b = string;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = System.currentTimeMillis() / 1000;
        } else {
            this.c = j;
        }
        if ((i & 8) == 0) {
            this.d = new ArrayList();
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j2;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i3;
        }
        if ((i & 64) == 0) {
            this.g = new ArrayList();
        } else {
            this.g = list2;
        }
        if ((i & 128) == 0) {
            this.h = 0;
        } else {
            this.h = i4;
        }
        if ((i & 256) == 0) {
            this.i = 0;
        } else {
            this.i = i5;
        }
        if ((i & 512) == 0) {
            this.j = 0;
        } else {
            this.j = i6;
        }
        if ((i & Segment.SHARE_MINIMUM) == 0) {
            this.k = 0;
        } else {
            this.k = i7;
        }
        if ((i & 2048) == 0) {
            this.l = 0;
        } else {
            this.l = i8;
        }
    }

    public final String a() {
        return this.b;
    }

    public final void a(ArrayList arrayList) {
        N.m18278jtfZsNJMlC(arrayList, "<set-?>");
        this.g = arrayList;
    }

    public final void a(int i) {
        this.h = i;
    }
}
