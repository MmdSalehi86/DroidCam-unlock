package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2622ad {
    public final Zc a;
    public final Yc b;

    public C2622ad(Jl jl, C2661c0 c2661c0, Ri ri) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2661c0, "adLifecycleData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ri, "responseBeaconData");
        ArrayList arrayList = null;
        this.a = new Zc(c2661c0, jl != null ? jl.a : null, jl != null ? jl.b : null, 24);
        if (jl != null) {
            ArrayList arrayList2 = jl.d;
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                String str = ((Je) obj).b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "Impression")) {
                    arrayList.add(obj);
                }
            }
        }
        this.b = new Yc(this.a, new C2674cd(ri, arrayList));
    }

    public final void a(short s, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "trackers");
        this.b.c.a(new ep(com.dev47apps.obsdroidcam.U4.m18934ixm(AbstractC1393wn.m21734zyhKqkFVOX("[EVENTTYPE]", String.valueOf((int) s))), list));
    }
}
