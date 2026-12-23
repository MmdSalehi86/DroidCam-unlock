package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Ff extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Gf a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ff(Gf gf, String str, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = gf;
        this.b = str;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ff(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ff(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Qg qg = this.a.a;
        String str = this.b;
        qg.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("omid_js_string", "key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "value");
        Qa qa = qg.a;
        ConcurrentHashMap concurrentHashMap = Qa.b;
        qa.a("omid_js_string", str, false);
        qg.a.a("last_ts", System.currentTimeMillis() / ((long) 1000), false);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
