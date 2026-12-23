package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2657bm extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C2734em b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2657bm(C2734em c2734em, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c2734em;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a((String) null, this);
    }
}
