package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3233y3 extends AbstractC1771ixm {
    public Z2 a;
    public C2609a0 b;
    public InterfaceC3213x9 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ E3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3233y3(E3 e3, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = e3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a(null, null, null, this);
    }
}
