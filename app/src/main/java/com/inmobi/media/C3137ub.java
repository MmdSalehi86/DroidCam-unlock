package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.C3137ub;
import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: renamed from: com.inmobi.media.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3137ub extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C2608a b;
    public final /* synthetic */ AbstractC3163vb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3137ub(C2608a c2608a, AbstractC3163vb abstractC3163vb, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c2608a;
        this.c = abstractC3163vb;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(AbstractC3163vb abstractC3163vb, W w) {
        abstractC3163vb.m.a(w);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3137ub(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C3137ub(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C2608a c2608a = this.b;
                final AbstractC3163vb abstractC3163vb = this.c;
                InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.SB
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj2) {
                        return C3137ub.a(abstractC3163vb, (com.inmobi.media.W) obj2);
                    }
                };
                this.a = 1;
                obj = c2608a.a(interfaceC1907DjtfZs, this);
                if (obj == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            AdResponse adResponse = (AdResponse) obj;
            this.c.a.getClass();
            AbstractC3163vb abstractC3163vb2 = this.c;
            AbstractC2687d0.a("native", abstractC3163vb2.d.h, adResponse, abstractC3163vb2.e);
            C3239y9 c3239y9 = this.c.e;
            if (c3239y9 != null) {
                c3239y9.a("AUM-LoadResponseState", "AdResponse Parse Success");
            }
            this.c.a(adResponse);
        } catch (Y e) {
            C3239y9 c3239y10 = this.c.e;
            if (c3239y10 != null) {
                c3239y10.b("AUM-LoadResponseState", "AdResponse Parse Failure " + e);
            }
            AbstractC3163vb abstractC3163vb3 = this.c;
            abstractC3163vb3.getClass();
            V v = e.b;
            if (v instanceof C2912lj) {
                C2919m0 c2919m0 = abstractC3163vb3.g;
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2893l0(c2919m0, null), 3, null);
                abstractC3163vb3.a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 0)), e.a);
            } else if (v instanceof R6) {
                abstractC3163vb3.a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf(((R6) v).a))), e.a);
            } else if (v instanceof S6) {
                abstractC3163vb3.a(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf((short) ((S6) v).a))), e.a);
            } else {
                if (!(v instanceof C2860jj)) {
                    throw new C0572ea();
                }
                abstractC3163vb3.a(((C2860jj) v).a, e.a);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
