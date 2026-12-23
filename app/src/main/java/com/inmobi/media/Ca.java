package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Ca extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Ha a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ca(Ha ha, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = ha;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ca(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ca(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC3213x9 interfaceC3213x9 = this.a.c;
        if (interfaceC3213x9 != null) {
            String str = Ia.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
            ((C3239y9) interfaceC3213x9).a(str, "destroyVideoPlayer is called");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a.a;
        gestureDetectorOnGestureListenerC3222xi.b1 = null;
        D8 d8 = gestureDetectorOnGestureListenerC3222xi.Z0;
        if (d8 != null) {
            d8.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
