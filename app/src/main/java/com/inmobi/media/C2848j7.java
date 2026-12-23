package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2848j7 extends AbstractC1771ixm {
    public int a;
    public List b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C3133u7 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2848j7(C3133u7 c3133u7, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = c3133u7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.b(this);
    }
}
