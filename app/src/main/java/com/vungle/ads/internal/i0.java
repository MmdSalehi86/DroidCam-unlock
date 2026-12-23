package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleAdSize;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends BaseAd {
    public final VungleAdSize s;
    public final j0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context, String str, VungleAdSize vungleAdSize, AdConfig adConfig) {
        super(context, str, adConfig);
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "placementId");
        N.m18278jtfZsNJMlC(vungleAdSize, "adSize");
        N.m18278jtfZsNJMlC(adConfig, "adConfig");
        this.s = vungleAdSize;
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.t = ((k0) adInternal$vungle_ads_release).a(new h0(this));
    }

    public final j0 a() {
        return this.t;
    }

    @Override // com.vungle.ads.BaseAd
    public final s constructAdInternal$vungle_ads_release(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        return new k0(context, this.s);
    }

    public final VungleAdSize getAdViewSize() {
        s adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        N.m18267RSAaYb(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        VungleAdSize vungleAdSizeM = ((k0) adInternal$vungle_ads_release).m();
        return vungleAdSizeM == null ? this.s : vungleAdSizeM;
    }
}
