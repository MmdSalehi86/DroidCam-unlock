package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Ql extends AbstractC1771ixm {
    public int a;
    public Xe b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Rl d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ql(Rl rl, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = rl;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(null, this);
    }
}
