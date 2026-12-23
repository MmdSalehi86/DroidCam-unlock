package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Zd extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ C2623ae c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zd(C2623ae c2623ae, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.c = c2623ae;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.emit(null, this);
    }
}
