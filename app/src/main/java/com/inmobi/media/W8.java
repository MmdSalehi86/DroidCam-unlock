package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0262La;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class W8 extends AbstractC0262La {
    public final /* synthetic */ X8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W8(Tf tf, X8 x8) {
        super(tf);
        this.a = x8;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0262La
    public final void afterChange(com.dev47apps.obsdroidcam.R1 r1, Object obj, Object obj2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(r1, "property");
        Tf tf = (Tf) obj2;
        if (Uf.a((Tf) obj) == Uf.a(tf)) {
            return;
        }
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((Wf) it.next()).a(tf);
        }
    }
}
