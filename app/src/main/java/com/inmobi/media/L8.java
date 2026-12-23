package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class L8 extends AbstractC1771ixm {
    public C2806hg a;
    public InterfaceC3168vg b;
    public /* synthetic */ Object c;
    public final /* synthetic */ N8 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L8(N8 n8, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = n8;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.b(null, this);
    }
}
