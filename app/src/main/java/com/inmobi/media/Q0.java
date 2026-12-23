package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;

/* JADX INFO: loaded from: classes3.dex */
public final class Q0 extends AbstractC1771ixm {
    public InterfaceC1907DjtfZs a;
    public /* synthetic */ Object b;
    public final /* synthetic */ S0 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(S0 s0, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = s0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a((InterfaceC1907DjtfZs) null, this);
    }
}
