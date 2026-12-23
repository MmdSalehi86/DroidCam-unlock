package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Rh extends AbstractC1771ixm {
    public List a;
    public ArrayList b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Sh d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rh(Sh sh, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = sh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a((InterfaceC2650bf) null, (List) null, this);
    }
}
