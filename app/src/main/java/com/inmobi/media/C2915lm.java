package com.inmobi.media;

import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.inmobi.media.lm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2915lm {
    public final AtomicInteger a;
    public final Zc b;
    public final C2889km c;

    public C2915lm(Jl jl, C2661c0 c2661c0, Fn fn) {
        int i;
        int iA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jl, "vastBeaconData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2661c0, "adLifecycleData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fn, "responseBeaconData");
        this.a = new AtomicInteger(0);
        this.b = new Zc(c2661c0, jl.a, jl.b, 24);
        ArrayList arrayList = jl.d;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Je je = (Je) obj;
            if (!(je instanceof W5)) {
                String str = je.b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
                if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "Impression") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "click")) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = jl.d;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            if (obj2 instanceof W5) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList4, 10));
        int size3 = arrayList4.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList4.get(i4);
            i4++;
            W5 w5 = (W5) obj3;
            int i5 = jl.c;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(w5, "<this>");
            if (com.dev47apps.obsdroidcam.Mk.m18210hKqkFVOX(w5.c, "%", false, 2, null)) {
                try {
                    i = Integer.parseInt(com.dev47apps.obsdroidcam.Rk.m18720(w5.c, 1));
                } catch (Exception unused) {
                    i = 0;
                }
                iA = (i5 * i) / 100;
            } else {
                iA = AbstractC2837im.a(w5.c);
            }
            arrayList5.add(new U5(w5.a, iA));
        }
        this.c = new C2889km(this.b, new C2941mm(fn, arrayList2, arrayList5));
    }
}
