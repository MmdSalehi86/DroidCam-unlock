package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3051r3 extends AbstractC1771ixm {
    public Z2 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3077s3 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3051r3(C3077s3 c3077s3, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c3077s3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a(null, this);
    }
}
