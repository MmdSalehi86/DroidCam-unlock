package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class D4 extends AbstractC1771ixm {
    public String a;
    public /* synthetic */ Object b;
    public final /* synthetic */ F4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4(F4 f4, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = f4;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a(null, null, null, this);
    }
}
