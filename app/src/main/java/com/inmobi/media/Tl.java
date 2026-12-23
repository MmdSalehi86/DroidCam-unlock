package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class Tl extends AbstractC1771ixm {
    public XmlPullParser a;
    public String b;
    public InterfaceC1907DjtfZs c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C2734em e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tl(C2734em c2734em, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = c2734em;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a((XmlPullParser) null, (String) null, (InterfaceC1907DjtfZs) null, this);
    }
}
