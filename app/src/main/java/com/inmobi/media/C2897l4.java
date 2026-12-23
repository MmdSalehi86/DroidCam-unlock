package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2897l4 extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C3027q4 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2897l4(C3027q4 c3027q4, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c3027q4;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a(this);
    }
}
