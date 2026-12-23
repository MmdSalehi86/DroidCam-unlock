package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Kf extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ Mf b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf(Mf mf, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = mf;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Mf.a(this.b, this);
    }
}
