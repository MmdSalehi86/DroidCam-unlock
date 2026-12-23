package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.C3037qe;

/* JADX INFO: renamed from: com.inmobi.media.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3037qe extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ He a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3037qe(He he, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = he;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(He he, short s) {
        InterfaceC3213x9 interfaceC3213x9L = he.l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "onAssetClickEvent " + ((int) s));
        }
        ((C2751fd) he.b.m.getValue()).a(s);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3037qe(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3037qe(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2910lh c2910lh = (C2910lh) this.a.b.o.getValue();
        final He he = this.a;
        C2858jh c2858jh = he.b.c;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.nB
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj2) {
                return C3037qe.a(he, ((Short) obj2).shortValue());
            }
        };
        c2910lh.getClass();
        C2910lh.a(c2858jh, interfaceC1907DjtfZs);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
