package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Sa extends AbstractC1771ixm {
    public C2645ba a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Xa c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sa(Xa xa, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = xa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Xa.a(this.c, null, this);
    }
}
