package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2902l9 extends AbstractC1771ixm {
    public InterfaceC1907DjtfZs a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3057r9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2902l9(C3057r9 c3057r9, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.c = c3057r9;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.a((InterfaceC1907DjtfZs) null, this);
    }
}
