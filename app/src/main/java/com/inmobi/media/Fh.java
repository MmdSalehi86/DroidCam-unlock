package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;

/* JADX INFO: loaded from: classes3.dex */
public final class Fh extends AbstractC1771ixm {
    public InterfaceC2263LdHgwGPDjt a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Hh c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fh(Hh hh, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = hh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a(this);
    }
}
