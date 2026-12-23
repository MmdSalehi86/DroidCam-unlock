package com.vungle.ads.internal.presenter;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.VungleError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements b {
    public final b a;

    public c(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "adPlayCallback");
        this.a = bVar;
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdClick(String str) {
        this.a.onAdClick(str);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdLeftApplication(String str) {
        this.a.onAdLeftApplication(str);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public final void onAdRewarded(String str) {
        this.a.onAdRewarded(str);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onFailure(VungleError vungleError) {
        N.m18278jtfZsNJMlC(vungleError, "error");
        this.a.onFailure(vungleError);
    }
}
