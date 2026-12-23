package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Eg extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ Fg b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eg(Fg fg, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = fg;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a(null, null, 0L, this);
    }
}
