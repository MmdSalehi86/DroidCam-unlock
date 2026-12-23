package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3097sn extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ C3123tn c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3097sn(C3123tn c3123tn, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.c = c3123tn;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.c.emit(null, this);
    }
}
