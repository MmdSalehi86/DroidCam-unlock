package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.inmobi.media.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2646bb extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ LinkedHashMap a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2646bb(LinkedHashMap linkedHashMap, String str, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = linkedHashMap;
        this.b = str;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2646bb(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2646bb(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.a.put("networkType", F5.o());
        String str = this.b;
        LinkedHashMap linkedHashMap = this.a;
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b(str, linkedHashMap, EnumC3276zk.SDK);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
