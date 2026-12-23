package com.inmobi.media;

import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class V5 extends AbstractC2869k2 {
    public final Zc b;
    public final C2941mm c;
    public final Aj d;
    public final AtomicInteger e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V5(final Zc zc, C2941mm c2941mm, Aj aj, Aj aj2) {
        super(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Lp
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(com.inmobi.media.V5.a(zc));
            }
        });
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "nativeBeaconMacroData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2941mm, "nativeBeaconTrackerData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aj, "progressReceivedBeacons");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(aj2, "progressTriggeredBeacons");
        this.b = zc;
        this.c = c2941mm;
        this.d = aj2;
        this.e = new AtomicInteger(-1);
        if (c2941mm.c.isEmpty()) {
            return;
        }
        aj.a(C2805hf.a);
    }

    public static final boolean a(Zc zc) {
        return AbstractC2648bd.a(zc.a);
    }

    @Override // com.inmobi.media.AbstractC2869k2
    public final void b(H2 h2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h2, "beaconExtras");
        int i = this.b.e;
        int i2 = this.e.get();
        if (i <= this.e.getAndSet(i)) {
            return;
        }
        ArrayList arrayList = this.c.c;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            int i5 = ((U5) obj).a;
            if (i4 <= i5 && i5 <= i) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.d.a(C2805hf.a);
        int size2 = arrayList2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            String strA = AbstractC2648bd.a(((U5) obj2).b, this.b, com.dev47apps.obsdroidcam.V4.m19188oBRSAaY());
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
            E3.a(strA, false, null);
        }
    }
}
