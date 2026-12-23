package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC2711e;

/* JADX INFO: renamed from: com.inmobi.media.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2711e {
    public static final boolean a() {
        return true;
    }

    public static void a(final N0 n0, final Vg vg, Long l, final gwGPDjtfZ gwgpdjtfz) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n0, "process");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "shouldProcess");
        InterfaceC1049p2 interfaceC1049p2 = F0.a;
        long jLongValue = l != null ? l.longValue() : 0L;
        gwGPDjtfZ gwgpdjtfz2 = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.jv
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2711e.a(gwgpdjtfz, n0, vg);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz2, "execute");
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = F0.e;
        if (interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX == null) {
            interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(C2350wGPDjtfZsNJMl.m25591zyhKqkFVOX().plus(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null)));
            F0.e = interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, null, null, new E0(jLongValue, gwgpdjtfz2, null), 3, null);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(gwGPDjtfZ gwgpdjtfz, N0 n0, Vg vg) {
        try {
            if (((Boolean) gwgpdjtfz.invoke()).booleanValue()) {
                Object objA = n0.a();
                if (vg != null) {
                    vg.a(objA);
                }
            } else if (vg != null) {
                vg.onError(new Exception("Capture Aborted: Should Capture not satisfied"));
            }
        } catch (Exception e) {
            if (vg != null) {
                vg.onError(e);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
