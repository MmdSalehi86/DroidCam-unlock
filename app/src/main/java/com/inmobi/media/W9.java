package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.unifiedId.InMobiUnifiedIdService;

/* JADX INFO: loaded from: classes3.dex */
public final class W9 extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;

    public W9(vIEcrQTn viecrqtn) {
        super(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return InMobiUnifiedIdService.access$resetInternal(this);
    }
}
