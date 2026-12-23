package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.EnumC2450qkFVOXoB;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Go extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC3213x9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Go(String str, InterfaceC3213x9 interfaceC3213x9, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = str;
        this.c = interfaceC3213x9;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new Go(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new Go(this.b, this.c, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return obj;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Io io = Io.a;
        String str = this.b;
        InterfaceC3213x9 interfaceC3213x9 = this.c;
        this.a = 1;
        InterfaceC2437x288c8471 interfaceC2437x288c8471M24307EcrQTnpuWeUzy = AbstractC1972bLdHgwGPDjt.m24307EcrQTnpuWeUzy(L9.d, null, EnumC2450qkFVOXoB.UNDISPATCHED, new Eo(str, interfaceC3213x9, null), 1, null);
        return interfaceC2437x288c8471M24307EcrQTnpuWeUzy == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : interfaceC2437x288c8471M24307EcrQTnpuWeUzy;
    }
}
