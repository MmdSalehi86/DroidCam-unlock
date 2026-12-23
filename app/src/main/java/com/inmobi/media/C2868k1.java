package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C2868k1;
import com.inmobi.media.ads.network.common.model.AdResponse;

/* JADX INFO: renamed from: com.inmobi.media.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2868k1 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ AbstractC2920m1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2868k1(byte[] bArr, AbstractC2920m1 abstractC2920m1, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = bArr;
        this.c = abstractC2920m1;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(AbstractC2920m1 abstractC2920m1, W w) {
        AbstractC2920m1.a(abstractC2920m1, w);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2868k1(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2868k1(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                byte[] bArr = this.b;
                AbstractC2920m1 abstractC2920m1 = this.c;
                C2608a c2608a = new C2608a(bArr, abstractC2920m1.l.a, abstractC2920m1.i);
                final AbstractC2920m1 abstractC2920m2 = this.c;
                InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Ix
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj2) {
                        return C2868k1.a(abstractC2920m2, (com.inmobi.media.W) obj2);
                    }
                };
                this.a = 1;
                obj = c2608a.a(interfaceC1907DjtfZs, this);
                if (obj == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            AdResponse adResponse = (AdResponse) obj;
            AbstractC2920m1 abstractC2920m3 = this.c;
            C3239y9 c3239y9 = abstractC2920m3.i;
            if (c3239y9 != null) {
                C3178w0 c3178w0 = abstractC2920m3.l;
                AbstractC2687d0.a(c3178w0.e, c3178w0.f, adResponse, c3239y9);
            }
            this.c.a(adResponse);
        } catch (Y e) {
            AbstractC2920m1 abstractC2920m4 = this.c;
            V v = e.b;
            if (v instanceof C2860jj) {
                abstractC2920m4.b(((C2860jj) v).a);
            }
            abstractC2920m4.b(e.a, true, (short) 0);
        } catch (Throwable th) {
            C3239y9 c3239y10 = this.c.i;
            if (c3239y10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("m1", "<get-TAG>(...)");
                c3239y10.a("m1", "doAdLoadWork: " + th);
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(th));
            AbstractC2920m1 abstractC2920m5 = this.c;
            abstractC2920m5.getClass();
            abstractC2920m5.b(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX(MQgzfL.JRMksXgNhqvzZU, (short) 2363)));
            abstractC2920m5.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
