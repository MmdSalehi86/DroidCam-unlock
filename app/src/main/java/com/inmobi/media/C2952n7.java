package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2952n7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ C3133u7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2952n7(C3133u7 c3133u7, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = c3133u7;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2952n7 c2952n7 = new C2952n7(this.c, viecrqtn);
        c2952n7.b = obj;
        return c2952n7;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C2952n7 c2952n7 = new C2952n7(this.c, (vIEcrQTn) obj2);
        c2952n7.b = (C2961ng) obj;
        return c2952n7.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2961ng c2961ng = (C2961ng) this.b;
            C3133u7 c3133u7 = this.c;
            this.a = 1;
            Object objA = c3133u7.b.a(c2961ng, this);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA == objM18390jtfZsNJMlC) {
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
