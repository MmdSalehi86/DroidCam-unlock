package com.vungle.ads.internal.ui;

import android.content.Intent;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.vungle.ads.internal.presenter.y {
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    public final C0239Ib a(Intent intent) {
        Object objM17575EcrQTnpuWeUzy;
        N.m18278jtfZsNJMlC(intent, "intent");
        l lVar = this.a;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            lVar.g.set(true);
            lVar.startActivityForResult(intent, Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        l lVar2 = this.a;
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY == null) {
            return new C0239Ib(Boolean.TRUE, null);
        }
        lVar2.g.set(false);
        return new C0239Ib(Boolean.FALSE, thM17583oBRSAaY.getLocalizedMessage());
    }
}
