package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0344Ve;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class Vl extends AbstractC1771ixm {
    public C0344Ve a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C2734em c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vl(C2734em c2734em, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c2734em;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C2734em.a(this.c, (XmlPullParser) null, this);
    }
}
