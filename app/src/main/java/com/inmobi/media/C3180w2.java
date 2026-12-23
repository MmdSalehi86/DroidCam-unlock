package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3180w2 extends AbstractC0628fl implements InterfaceC2260KqkFVOXoBRSA {
    public int a;
    public final /* synthetic */ AbstractC3206x2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3180w2(AbstractC3206x2 abstractC3206x2, vIEcrQTn viecrqtn) {
        super(3, viecrqtn);
        this.b = abstractC3206x2;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new C3180w2(this.b, (vIEcrQTn) obj3).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AbstractC3206x2 abstractC3206x2 = this.b;
            this.a = 1;
            if (AbstractC3206x2.a(abstractC3206x2, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
