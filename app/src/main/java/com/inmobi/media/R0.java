package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class R0 extends AbstractC1771ixm {
    public Object a;
    public AdResponse b;
    public Iterator c;
    public int d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ S0 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(S0 s0, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.g = s0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.h |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.g.a(null, null, this);
    }
}
