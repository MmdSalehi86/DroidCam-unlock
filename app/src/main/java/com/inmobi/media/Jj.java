package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Jj extends AbstractC1771ixm {
    public String a;
    public C2655bk b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Mj d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jj(Mj mj, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = mj;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Mj.a(this.d, null, null, this);
    }
}
