package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: loaded from: classes3.dex */
public final class Bb extends AbstractC1771ixm {
    public String a;
    public com.dev47apps.obsdroidcam.U8 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Cb d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bb(Cb cb, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = cb;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(null, this);
    }
}
