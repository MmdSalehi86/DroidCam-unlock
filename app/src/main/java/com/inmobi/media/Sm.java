package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Sm extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public Ol a;
    public int b;
    public final /* synthetic */ Ol c;
    public final /* synthetic */ double d;
    public final /* synthetic */ EnumC2702df e;
    public final /* synthetic */ int f;
    public final /* synthetic */ AdConfig.VastVideoConfig g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sm(Ol ol, double d, EnumC2702df enumC2702df, int i, AdConfig.VastVideoConfig vastVideoConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = ol;
        this.d = d;
        this.e = enumC2702df;
        this.f = i;
        this.g = vastVideoConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Sm(this.c, this.d, this.e, this.f, this.g, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Sm) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ol ol;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Ol ol2 = this.c;
            double d = this.d;
            EnumC2702df enumC2702df = this.e;
            int i2 = this.f;
            AdConfig.VastVideoConfig vastVideoConfig = this.g;
            this.a = ol2;
            this.b = 1;
            obj = Vm.a(ol2, d, enumC2702df, i2, vastVideoConfig, this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            ol = ol2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ol = this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return AbstractC1393wn.m21734zyhKqkFVOX(ol, obj);
    }
}
