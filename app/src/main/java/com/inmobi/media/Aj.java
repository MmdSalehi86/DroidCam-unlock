package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Aj extends AbstractC2869k2 {
    public final Zc b;
    public final gwGPDjtfZ c;
    public final AtomicBoolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Aj(final Zc zc, gwGPDjtfZ gwgpdjtfz) {
        super(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(com.inmobi.media.Aj.a(zc));
            }
        });
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "vastBeaconDataModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "getBeacons");
        this.b = zc;
        this.c = gwgpdjtfz;
        this.d = new AtomicBoolean(false);
    }

    public static final boolean a(Zc zc) {
        return AbstractC2648bd.a(zc.a);
    }

    @Override // com.inmobi.media.AbstractC2869k2
    public final void b(H2 h2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h2, "beaconExtras");
        if (this.d.getAndSet(true)) {
            return;
        }
        boolean z = h2 instanceof ep;
        Map mapM19188oBRSAaY = z ? ((ep) h2).a : com.dev47apps.obsdroidcam.V4.m19188oBRSAaY();
        List listM25176tfZsNJMlCixm = AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm((Collection) this.c.invoke(), z ? ((ep) h2).b : AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl());
        if (listM25176tfZsNJMlCixm.isEmpty()) {
            return;
        }
        Iterator it = listM25176tfZsNJMlCixm.iterator();
        while (it.hasNext()) {
            String strA = AbstractC2648bd.a((String) it.next(), this.b, mapM19188oBRSAaY);
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
            E3.a(strA, false, null);
        }
    }
}
