package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Qm extends AbstractC1771ixm {
    public AdConfig.VastVideoConfig a;
    public /* synthetic */ Object b;
    public int c;

    public Qm(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return Vm.a(null, 0.0d, null, this);
    }
}
