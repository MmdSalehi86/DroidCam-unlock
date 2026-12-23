package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class Vb extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ Wb b;
    public final /* synthetic */ Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vb(Wb wb, Context context, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = wb;
        this.c = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new Vb(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new Vb(this.b, this.c, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            if (this.b.g.get()) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            Wb wb = this.b;
            Context context = this.c;
            this.a = 1;
            if (wb.a(context, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
        Kb kb = (Kb) Lb.a.getValue();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        Wb wb2 = this.b;
        long j = timeInMillis - wb2.c;
        int i2 = wb2.e;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(kb, "dao");
        if (!AbstractC2750fc.c.getAndSet(true)) {
            C2699dc c2699dc = new C2699dc(kb, j, i2, null);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2699dc, "runnable");
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(Hl.a, null, null, new El(10000L, null, c2699dc), 3, null);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
