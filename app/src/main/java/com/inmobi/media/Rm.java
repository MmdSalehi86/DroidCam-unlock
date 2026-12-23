package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Rm extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;

    public Rm(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Vm.a(null, null, this);
    }
}
