package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2790h0 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Map a;
    public final /* synthetic */ C2919m0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2790h0(C2919m0 c2919m0, Map map, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = map;
        this.b = c2919m0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2790h0(this.b, this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Map map = this.a;
        return new C2790h0(this.b, map, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j;
        long jElapsedRealtime;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Object obj2 = this.a.get("errorCode");
        Short sh = obj2 instanceof Short ? (Short) obj2 : null;
        Map mapA = Hk.a(this.b.b);
        C2919m0 c2919m0 = this.b;
        if (sh != null && sh.shortValue() == 2138) {
            j = c2919m0.c.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if ((sh == null || sh.shortValue() != 2139) && (sh == null || sh.shortValue() != 2203)) {
            j = c2919m0.c.a;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = c2919m0.c.e;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM3 = Hl.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        mapA.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(jElapsedRealtime - j));
        mapA.putAll(this.a);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdLoadFailed", mapA, EnumC3276zk.SDK);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
