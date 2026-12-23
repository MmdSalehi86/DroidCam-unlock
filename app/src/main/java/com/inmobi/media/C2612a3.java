package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2612a3 extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C2690d3 b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2612a3(C2690d3 c2690d3, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c2690d3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a(0, 0, this);
    }
}
