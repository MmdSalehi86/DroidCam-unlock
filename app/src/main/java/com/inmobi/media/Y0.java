package com.inmobi.media;

import android.util.Log;
import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes3.dex */
public final class Y0 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Oe a;
    public final /* synthetic */ View b;
    public final /* synthetic */ FriendlyObstructionPurpose c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(Oe oe, View view, FriendlyObstructionPurpose friendlyObstructionPurpose, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = oe;
        this.b = view;
        this.c = friendlyObstructionPurpose;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Y0(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Y0) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            AdSession adSession = this.a.c;
            if (adSession != null) {
                adSession.addFriendlyObstruction(this.b, this.c, null);
            }
        } catch (IllegalArgumentException e) {
            InterfaceC3213x9 interfaceC3213x9 = this.a.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to addObstruction. Reason: " + Log.getStackTraceString(e));
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
