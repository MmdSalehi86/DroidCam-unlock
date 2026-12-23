package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.Iterator;

/* JADX INFO: renamed from: com.inmobi.media.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3116tg extends AbstractC1771ixm {
    public Iterator a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3142ug c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3116tg(C3142ug c3142ug, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.c = c3142ug;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a((String) null, this);
    }
}
