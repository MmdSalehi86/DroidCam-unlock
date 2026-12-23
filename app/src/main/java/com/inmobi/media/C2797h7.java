package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.unifiedId.InMobiUserDataModel;

/* JADX INFO: renamed from: com.inmobi.media.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2797h7 extends AbstractC1771ixm {
    public InMobiUserDataModel a;
    public com.dev47apps.obsdroidcam.U8 b;
    public /* synthetic */ Object c;
    public int d;

    public C2797h7(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return C2823i7.a(null, this);
    }
}
