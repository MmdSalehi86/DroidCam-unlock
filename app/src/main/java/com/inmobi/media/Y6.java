package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C1527zm;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class Y6 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Z6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y6(Z6 z6, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = z6;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Y6(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Y6(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C2661c0 c2661c0 = this.b.f;
                c2661c0.getClass();
                c2661c0.c = SystemClock.elapsedRealtime();
                Integer num = this.b.m.d;
                long jIntValue = num != null ? num.intValue() : TimeoutConfigurations.DEFAULT_TIMEOUT;
                X6 x6 = new X6(this.b, null);
                this.a = 1;
                obj = com.dev47apps.obsdroidcam.Dm.m17260ixm(jIntValue, x6, this);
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
            this.b.a.getClass();
            Z6 z6 = this.b;
            AbstractC2687d0.a("native", z6.d.h, adResponse, z6.e);
            C3239y9 c3239y9 = this.b.e;
            if (c3239y9 != null) {
                c3239y9.a("AUM-FetchingState", "AdResponse Parse Success");
            }
            this.b.a(adResponse);
        } catch (C1527zm unused) {
            C3239y9 c3239y10 = this.b.e;
            if (c3239y10 != null) {
                c3239y10.b("AUM-FetchingState", "Ad fetch timed out");
            }
            this.b.a(new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), new R6((short) 2138)));
        } catch (Y e) {
            C3239y9 c3239y11 = this.b.e;
            if (c3239y11 != null) {
                c3239y11.b("AUM-FetchingState", "AdResponse Parse Failure " + e);
            }
            this.b.a(e);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
