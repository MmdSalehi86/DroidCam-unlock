package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Dj extends AbstractC1771ixm {
    public Bj a;
    public Bj b;
    public com.dev47apps.obsdroidcam.U8 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Ej e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dj(Ej ej, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = ej;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a(null, null, this);
    }
}
