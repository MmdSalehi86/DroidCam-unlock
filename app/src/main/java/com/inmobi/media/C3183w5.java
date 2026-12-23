package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.w5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3183w5 extends AbstractC1771ixm {
    public C2806hg a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3209x5 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3183w5(C3209x5 c3209x5, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c3209x5;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a((C2806hg) null, this);
    }
}
