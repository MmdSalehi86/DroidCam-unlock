package com.inmobi.media;

import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class Pd extends AbstractC3189wb {
    public final C3203x f;
    public final AbstractC3101t1 g;
    public final Uc h;
    public final Nc i;
    public final Sc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pd(C3203x c3203x, InMobiJsonResponse inMobiJsonResponse, AbstractC3101t1 abstractC3101t1, Uc uc, Nc nc) {
        super(c3203x, abstractC3101t1, uc, nc);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "inMobiJsonResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3101t1, "adUnitTimeout");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallback");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, "stateMachine");
        this.f = c3203x;
        this.g = abstractC3101t1;
        this.h = uc;
        this.i = nc;
        this.j = new Sc(new Rc(c3203x, inMobiJsonResponse, nc));
    }

    public final void a(C3011pe c3011pe) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3011pe, "pubData");
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-NativeLoadingState", MQgzfL.jzmXY + c3011pe);
        }
        this.i.a(new Cd(c3011pe, this.f, this.j, this.g, this.h, this.i), this);
    }
}
