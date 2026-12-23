package com.inmobi.media;

import android.app.ApplicationExitInfo;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0340Va;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.AbstractC2575x94f3b467;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class B1 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public final /* synthetic */ C1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(C1 c1, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.a = c1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new B1(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new B1(this.a, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        D1 d1;
        com.dev47apps.obsdroidcam.Rj rjM19202YbLdHgwGPDjtfZsN;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C1 c1 = this.a;
        List historicalProcessExitReasons = c1.f.getHistoricalProcessExitReasons(c1.b.getPackageName(), 0, 10);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        Qa qa = this.a.g;
        qa.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("exitReasonTimestamp", "key");
        long j = qa.a.getLong("exitReasonTimestamp", 0L);
        C1 c2 = this.a;
        Iterator it = historicalProcessExitReasons.iterator();
        long timestamp = j;
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM26053zyhKqkFVOX = AbstractC2575x94f3b467.m26053zyhKqkFVOX(it.next());
            if (applicationExitInfoM26053zyhKqkFVOX.getTimestamp() > j) {
                try {
                    int reason = applicationExitInfoM26053zyhKqkFVOX.getReason();
                    String description = applicationExitInfoM26053zyhKqkFVOX.getDescription();
                    InputStream traceInputStream = applicationExitInfoM26053zyhKqkFVOX.getTraceInputStream();
                    d1 = new D1(description, reason, N3.a((traceInputStream == null || (rjM19202YbLdHgwGPDjtfZsN = AbstractC0340Va.m19202YbLdHgwGPDjtfZsN(traceInputStream)) == null) ? null : AbstractC0340Va.m19196RSAaYb(rjM19202YbLdHgwGPDjtfZsN), c2.d));
                } catch (Exception e) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c2.e, "access$getTAG$p(...)");
                    e.getMessage();
                    d1 = new D1(applicationExitInfoM26053zyhKqkFVOX.getDescription(), applicationExitInfoM26053zyhKqkFVOX.getReason(), AbstractC2015x88314b18.m24458EcrQTnpuWeUzy(e));
                }
                long j2 = c2.c;
                A1 a1 = new A1(c2, d1, null);
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a1, "runnable");
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(Hl.a, null, null, new El(j2, null, a1), 3, null);
                if (applicationExitInfoM26053zyhKqkFVOX.getTimestamp() > timestamp) {
                    timestamp = applicationExitInfoM26053zyhKqkFVOX.getTimestamp();
                }
            }
        }
        this.a.g.a("exitReasonTimestamp", timestamp, false);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
