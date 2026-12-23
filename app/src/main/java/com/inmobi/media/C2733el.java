package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.el, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2733el extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C2836il b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2733el(C2836il c2836il, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c2836il;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a((AbstractC1771ixm) this);
    }
}
