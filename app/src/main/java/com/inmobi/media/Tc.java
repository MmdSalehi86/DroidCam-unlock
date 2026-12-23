package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;

/* JADX INFO: loaded from: classes3.dex */
public final class Tc implements Ih, InterfaceC2656bl, Qo {
    public final C3239y9 a;
    public final Nc b;

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        return this.b.a(i, d);
    }

    @Override // com.inmobi.media.InterfaceC2656bl
    public final void d() {
        this.b.d();
    }

    public Tc(Context context, C2626ah c2626ah, Uc uc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2626ah, "pubSettings");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        String str = NIUmUeJA.boFZpDmKFh;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "logType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2626ah, "pubSettings");
        Nb nb = AbstractC2627ai.a;
        this.a = AbstractC2627ai.a(str, c2626ah.h);
        this.b = new Nc(new C2998p1(context, this, new C3024q1(this, c2626ah)), uc);
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        return this.b.a(d);
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        this.b.a(inMobiNativeViewData);
    }
}
