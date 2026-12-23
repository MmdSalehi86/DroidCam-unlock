package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Qh extends AbstractC1771ixm {
    public String a;
    public String b;
    public InterfaceC1203sd c;
    public List d;
    public InterfaceC2650bf e;
    public List f;
    public Iterator g;
    public List h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public long n;
    public /* synthetic */ Object o;
    public final /* synthetic */ Sh p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qh(Sh sh, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.p = sh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.p.a(null, null, null, null, null, this);
    }
}
