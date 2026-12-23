package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.um, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3148um extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C3174vm b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3148um(C3174vm c3174vm, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c3174vm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a((String) null, (ArrayList) null, this);
    }
}
