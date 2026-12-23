package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3194wg extends AbstractC1771ixm {
    public C2961ng a;
    public InterfaceC3168vg b;
    public C2806hg c;
    public /* synthetic */ Object d;
    public final /* synthetic */ AbstractC3246yg e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3194wg(AbstractC3246yg abstractC3246yg, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.e = abstractC3246yg;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a(null, null, this);
    }
}
