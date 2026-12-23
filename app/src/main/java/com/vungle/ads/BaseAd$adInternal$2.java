package com.vungle.ads;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.s;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/vungle/ads/internal/s;", "invoke", "()Lcom/vungle/ads/internal/s;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class BaseAd$adInternal$2 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ BaseAd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAd$adInternal$2(BaseAd baseAd) {
        super(0);
        this.a = baseAd;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final s invoke() {
        BaseAd baseAd = this.a;
        s sVarConstructAdInternal$vungle_ads_release = baseAd.constructAdInternal$vungle_ads_release(baseAd.getContext());
        sVarConstructAdInternal$vungle_ads_release.m = this.a.getLogEntry();
        return sVarConstructAdInternal$vungle_ads_release;
    }
}
