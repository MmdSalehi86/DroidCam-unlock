package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2331LdHgwGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class Rk extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ gwGPDjtfZ c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rk(long j, gwGPDjtfZ gwgpdjtfz, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = j;
        this.c = gwgpdjtfz;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Rk(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Rk(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                long j = this.b;
                this.a = 1;
                if (AbstractC2331LdHgwGPDjtfZsNJ.m25542zyhKqkFVOX(j, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            this.c.invoke();
        } catch (CancellationException unused) {
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
