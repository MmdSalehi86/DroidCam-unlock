package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3095sl extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;

    public C3095sl(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C3225xl.a(this);
    }
}
