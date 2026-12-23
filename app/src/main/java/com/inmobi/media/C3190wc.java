package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3190wc extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C3242yc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3190wc(C3242yc c3242yc, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c3242yc;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3190wc(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3190wc(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3239y9 c3239y9 = this.a.a;
        if (c3239y9 != null) {
            c3239y9.a("MediaViewManager", "destroy called");
        }
        AbstractC2973o2 abstractC2973o2 = this.a.b;
        if (abstractC2973o2 != null) {
            abstractC2973o2.a();
        }
        this.a.b = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
