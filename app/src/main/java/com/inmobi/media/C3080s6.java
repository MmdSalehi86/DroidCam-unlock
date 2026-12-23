package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3080s6 extends AbstractC1771ixm {
    public long a;
    public long b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C3106t6 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3080s6(C3106t6 c3106t6, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = c3106t6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(0L, 0L, this);
    }
}
