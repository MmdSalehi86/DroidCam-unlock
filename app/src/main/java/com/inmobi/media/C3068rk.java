package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;

/* JADX INFO: renamed from: com.inmobi.media.rk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3068rk extends AbstractC1771ixm {
    public Dk a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C3172vk d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3068rk(C3172vk c3172vk, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = c3172vk;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a(null, this);
    }
}
