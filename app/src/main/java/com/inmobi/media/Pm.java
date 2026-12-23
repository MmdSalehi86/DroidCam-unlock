package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Pm extends AbstractC1771ixm {
    public Ol a;
    public EnumC2702df b;
    public int c;
    public /* synthetic */ Object d;
    public int e;

    public Pm(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Vm.a(null, 0.0d, null, 0, null, this);
    }
}
