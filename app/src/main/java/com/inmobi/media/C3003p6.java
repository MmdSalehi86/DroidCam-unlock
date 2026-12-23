package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.p6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3003p6 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2925m6 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C3106t6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3003p6(C2925m6 c2925m6, boolean z, C3106t6 c3106t6, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2925m6;
        this.b = z;
        this.c = c3106t6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3003p6(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3003p6) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
