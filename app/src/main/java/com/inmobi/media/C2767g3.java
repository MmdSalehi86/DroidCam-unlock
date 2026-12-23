package com.inmobi.media;

import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C2767g3;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2767g3 extends AbstractC2869k2 {
    public final Zc b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2767g3(final Zc zc) {
        super(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.vw
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(C2767g3.a(zc));
            }
        });
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "vastBeaconDataModel");
        this.b = zc;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
    }

    public static final boolean a(Zc zc) {
        return AbstractC2648bd.a(zc.a);
    }

    @Override // com.inmobi.media.AbstractC2869k2
    public final void b(H2 h2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h2, "beaconExtras");
        ep epVar = h2 instanceof ep ? (ep) h2 : null;
        if (epVar == null) {
            return;
        }
        Map map = epVar.a;
        List list = epVar.b;
        String str = (String) map.get("[EVENTTYPE]");
        if (str == null) {
            return;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "1") || com.dev47apps.obsdroidcam.Pk.m18540VOXoBRSAaYb(str, "companion", true)) {
            if (!this.d.compareAndSet(false, true)) {
                return;
            }
        } else if (!this.c.compareAndSet(false, true)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA = AbstractC2648bd.a((String) it.next(), this.b, map);
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
            E3.a(strA, false, null);
        }
    }
}
