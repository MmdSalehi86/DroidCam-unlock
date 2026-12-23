package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3073s extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C3177w b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3073s(C3177w c3177w, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c3177w;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C3177w.a(this.b, null, null, 0, this);
    }
}
