package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class De extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ He b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public De(He he, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = he;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new De(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new De(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC3213x9 interfaceC3213x9L = this.b.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "MRC50 Tracking Started");
            }
            crQTnpuWeUzyh crqtnpuweuzyhB = ((Sd) this.b.b.k.getValue()).a.b();
            Ce ce = new Ce(null);
            this.a = 1;
            if (jtfZsNJMl.m22679DjtfZs(crqtnpuweuzyhB, ce, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        InterfaceC3213x9 interfaceC3213x9L2 = this.b.l();
        if (interfaceC3213x9L2 != null) {
            ((C3239y9) interfaceC3213x9L2).a("NativeRenderedState", "MRC50 Event Occurred");
        }
        Ie ie = this.b.b;
        ie.b.d = true;
        Map mapA = Hk.a(((Qc) ie.g.f.getValue()).a);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("MRCViewable50Rendered", mapA, EnumC3276zk.SDK);
        this.b.b.f.b.g.a(C2805hf.a);
        ((Sd) this.b.b.k.getValue()).a.a();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
