package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.t7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3107t7 extends AbstractC1771ixm {
    public com.dev47apps.obsdroidcam.U8 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3133u7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3107t7(C3133u7 c3133u7, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c3133u7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.e(this);
    }
}
