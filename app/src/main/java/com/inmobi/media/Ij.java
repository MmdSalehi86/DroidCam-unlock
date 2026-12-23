package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ij extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public C2655bk a;
    public int b;
    public final /* synthetic */ Mj c;
    public final /* synthetic */ Qi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ij(Mj mj, Qi qi, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = mj;
        this.d = qi;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ij(this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ij(this.c, this.d, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2655bk c2655bk = this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return c2655bk;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2655bk c2655bk2 = new C2655bk(this.c.a);
        Mj mj = this.c;
        String str = this.d.a;
        this.a = c2655bk2;
        this.b = 1;
        return Mj.a(mj, str, c2655bk2, this) == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : c2655bk2;
    }
}
