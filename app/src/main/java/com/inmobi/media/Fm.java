package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Fm extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ Gm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fm(Gm gm, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.c = gm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.emit(null, this);
    }
}
