package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3210x6 extends AbstractC1771ixm {
    public int a;
    public int b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C6 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3210x6(C6 c6, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = c6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a(0, this);
    }
}
