package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC2686d;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.inmobi.media.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2686d {
    public static void a(final gwGPDjtfZ gwgpdjtfz) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "execute");
        InterfaceC1049p2 interfaceC1049p2 = F0.a;
        gwGPDjtfZ gwgpdjtfz2 = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Uu
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2686d.b(gwgpdjtfz);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz2, "execute");
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = F0.f;
        if (interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX == null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("AdQualityComponent-aqBeacon", "name");
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new M9("AdQualityComponent-aqBeacon", false));
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
            interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(executorServiceNewSingleThreadExecutor).plus(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null)));
            F0.f = interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, null, null, new D0(gwgpdjtfz2, null), 3, null);
    }

    public static final com.dev47apps.obsdroidcam.Ho b(gwGPDjtfZ gwgpdjtfz) {
        gwgpdjtfz.invoke();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
