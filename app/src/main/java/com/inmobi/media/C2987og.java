package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;

/* JADX INFO: renamed from: com.inmobi.media.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2987og extends AbstractC1771ixm {
    public C2806hg a;
    public InterfaceC1999vIEcrQ b;
    public /* synthetic */ Object c;
    public final /* synthetic */ AbstractC3013pg d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2987og(AbstractC3013pg abstractC3013pg, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = abstractC3013pg;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(null, null, this);
    }
}
