package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2893l0 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2919m0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2893l0(C2919m0 c2919m0, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2919m0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2893l0(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2893l0(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Map mapA = Hk.a(this.a.b);
        long j = this.a.c.b;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        mapA.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(SystemClock.elapsedRealtime() - j));
        mapA.put("networkType", F5.o());
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("ServerNoFill", mapA, EnumC3276zk.SDK);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
