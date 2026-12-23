package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.z6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3262z6 extends AbstractC1771ixm {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C6 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3262z6(C6 c6, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C6.a(this.c, this);
    }
}
