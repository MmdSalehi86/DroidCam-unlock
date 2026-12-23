package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.qk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3043qk extends AbstractC1771ixm {
    public /* synthetic */ Object a;
    public final /* synthetic */ C3172vk b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3043qk(C3172vk c3172vk, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.b = c3172vk;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.b.a((vIEcrQTn) this);
    }
}
