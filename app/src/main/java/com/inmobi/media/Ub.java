package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Ub extends AbstractC1771ixm {
    public String a;
    public Db b;
    public Db c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Wb e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ub(Wb wb, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = wb;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.b(null, null, this);
    }
}
