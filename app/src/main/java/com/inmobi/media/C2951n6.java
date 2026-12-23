package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2951n6 extends AbstractC1771ixm {
    public Zk a;
    public C2873k6 b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public long g;
    public /* synthetic */ Object h;
    public final /* synthetic */ C3106t6 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2951n6(C3106t6 c3106t6, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.i = c3106t6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C3106t6.a(this.i, false, (AbstractC1771ixm) this);
    }
}
