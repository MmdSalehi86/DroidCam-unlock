package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.unifiedId.InMobiUnifiedIdService;

/* JADX INFO: loaded from: classes3.dex */
public final class S9 extends AbstractC1771ixm {
    public Object a;
    public com.dev47apps.obsdroidcam.U8 b;
    public /* synthetic */ Object c;
    public int d;

    public S9(vIEcrQTn viecrqtn) {
        super(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return InMobiUnifiedIdService.fetchUnifiedIdsInternal$media_release(null, this);
    }
}
