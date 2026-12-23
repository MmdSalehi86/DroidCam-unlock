package com.inmobi.media;

import android.util.Log;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.iab.omid.library.inmobi.adsession.AdSession;

/* JADX INFO: loaded from: classes3.dex */
public final class Z0 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ AbstractC2739f1 a;
    public final /* synthetic */ ViewGroup b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(AbstractC2739f1 abstractC2739f1, ViewGroup viewGroup, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = abstractC2739f1;
        this.b = viewGroup;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Z0(this.a, this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Z0(this.a, this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            AdSession adSession = this.a.c;
            if (adSession != null) {
                adSession.registerAdView(this.b);
            }
        } catch (IllegalArgumentException e) {
            InterfaceC3213x9 interfaceC3213x9 = this.a.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to registerAdView. " + Log.getStackTraceString(e));
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
