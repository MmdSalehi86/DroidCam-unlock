package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C2817i1;
import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: renamed from: com.inmobi.media.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2817i1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ AbstractC2920m1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2817i1(AbstractC2920m1 abstractC2920m1, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = abstractC2920m1;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(AbstractC2920m1 abstractC2920m1, W w) {
        AbstractC2920m1.a(abstractC2920m1, w);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2817i1(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2817i1(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i != 0) {
                try {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } catch (Throwable th) {
                    this.b.b((byte) 0);
                    throw th;
                }
            } else {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C3254yo c3254yo = new C3254yo(this.b.H(), this.b.i);
                final AbstractC2920m1 abstractC2920m1 = this.b;
                InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.kx
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj2) {
                        return C2817i1.a(abstractC2920m1, (com.inmobi.media.W) obj2);
                    }
                };
                this.a = 1;
                obj = c3254yo.a(interfaceC1907DjtfZs, this);
                if (obj == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            AdResponse adResponse = (AdResponse) obj;
            AbstractC2920m1 abstractC2920m2 = this.b;
            C3239y9 c3239y9 = abstractC2920m2.i;
            if (c3239y9 != null) {
                C3178w0 c3178w0 = abstractC2920m2.l;
                AbstractC2687d0.a(c3178w0.e, c3178w0.f, adResponse, c3239y9);
            }
            this.b.a(adResponse);
        } catch (Y e) {
            AbstractC2920m1.a(this.b, e);
        } catch (Throwable th2) {
            C3239y9 c3239y10 = this.b.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.a("m1", "doAdLoadWork: " + th2);
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(th2));
            AbstractC2920m1 abstractC2920m3 = this.b;
            abstractC2920m3.getClass();
            abstractC2920m3.b(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 2363)));
            abstractC2920m3.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        this.b.b((byte) 0);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
