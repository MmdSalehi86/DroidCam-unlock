package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2933me extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2985oe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2933me(C2985oe c2985oe, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2985oe;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2933me(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2933me(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.g.setActivated(true);
        this.a.g.setFocusable(true);
        C2985oe c2985oe = this.a;
        if (c2985oe.i) {
            c2985oe.a();
        } else {
            X4.a(c2985oe.b, new C2959ne(c2985oe, null));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
