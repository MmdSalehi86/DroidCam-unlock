package com.inmobi.media;

import android.app.Activity;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2703dg extends AbstractC1771ixm {
    public Activity a;
    public com.dev47apps.obsdroidcam.U8 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C2754fg d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2703dg(C2754fg c2754fg, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = c2754fg;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(null, this);
    }
}
