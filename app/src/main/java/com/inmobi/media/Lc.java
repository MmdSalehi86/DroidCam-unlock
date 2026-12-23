package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Lc extends AbstractC2869k2 {
    public final Zc b;
    public final gwGPDjtfZ c;

    public static final boolean a(Zc zc) {
        return AbstractC2648bd.a(zc.a);
    }

    @Override // com.inmobi.media.AbstractC2869k2
    public final void b(H2 h2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h2, "beaconExtras");
        boolean z = h2 instanceof ep;
        List listM25176tfZsNJMlCixm = AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm((Collection) this.c.invoke(), z ? ((ep) h2).b : AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl());
        if (listM25176tfZsNJMlCixm.isEmpty()) {
            return;
        }
        Map mapM19188oBRSAaY = z ? ((ep) h2).a : com.dev47apps.obsdroidcam.V4.m19188oBRSAaY();
        Iterator it = listM25176tfZsNJMlCixm.iterator();
        while (it.hasNext()) {
            String strA = AbstractC2648bd.a((String) it.next(), this.b, mapM19188oBRSAaY);
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
            E3.a(strA, false, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lc(final Zc zc, gwGPDjtfZ gwgpdjtfz) {
        super(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.C2
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Boolean.valueOf(com.inmobi.media.Lc.a(zc));
            }
        });
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "nativeBeaconMacroData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, UnvuQm.iizGRgENUAItd);
        this.b = zc;
        this.c = gwgpdjtfz;
    }
}
