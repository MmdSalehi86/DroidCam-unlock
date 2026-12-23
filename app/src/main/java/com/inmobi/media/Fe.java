package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Fe extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ He b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fe(He he, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = he;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Fe(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Fe(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC3213x9 interfaceC3213x9L = this.b.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "Track Views Attached to Telemetry Started - waiting for window state change");
            }
            com.dev47apps.obsdroidcam.T8 t8 = ((Xo) this.b.b.l.getValue()).b;
            Ee ee = new Ee(null);
            this.a = 1;
            if (jtfZsNJMl.m22679DjtfZs(t8, ee, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        Ie ie = this.b.b;
        ie.b.b = true;
        ie.f.b.e.a(C2805hf.a);
        He he = this.b;
        AbstractC2854jd.a(he.b.c, he.l());
        C2661c0 c2661c0 = this.b.a.a.d;
        c2661c0.getClass();
        c2661c0.e = SystemClock.elapsedRealtime();
        Qc qc = (Qc) this.b.b.g.f.getValue();
        C2858jh c2858jh = this.b.b.c;
        qc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "publisherNativeViewData");
        Map mapA = Hk.a(qc.a);
        ViewGroup parentView = c2858jh.a.getParentView();
        int i2 = 0;
        for (C0239Ib c0239Ib : AbstractC2854jd.a(c2858jh)) {
            View view = (View) c0239Ib.m17687zyhKqkFVOX();
            short sShortValue = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).shortValue();
            if (view != null && view.getVisibility() == 0 && Un.a(view, parentView)) {
                i2 |= 1 << sShortValue;
            }
        }
        mapA.put("viewState", Integer.valueOf(i2));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("ViewStateOnParentAttached", mapA, EnumC3276zk.SDK);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
