package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class Sb extends AbstractC1771ixm {
    public Context a;
    public Iterator b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Wb d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sb(Wb wb, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = wb;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a((Context) null, this);
    }
}
