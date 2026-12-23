package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Fo extends AbstractC1771ixm {
    public String a;
    public InterfaceC3213x9 b;
    public Map c;
    public String d;
    public InterfaceC2650bf e;
    public long f;
    public /* synthetic */ Object g;
    public final /* synthetic */ Io h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fo(Io io, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.h = io;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.h.a(null, null, this);
    }
}
