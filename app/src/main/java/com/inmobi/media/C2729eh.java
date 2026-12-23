package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2729eh extends AbstractC1771ixm {
    public JSONObject a;
    public com.dev47apps.obsdroidcam.U8 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C2755fh d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2729eh(C2755fh c2755fh, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.d = c2755fh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.d.a((JSONObject) null, this);
    }
}
