package com.vungle.ads;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/dev47apps/obsdroidcam/Ho;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class BaseFullscreenAd$play$2$onAdRewarded$1 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ BaseFullscreenAd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFullscreenAd$play$2$onAdRewarded$1(BaseFullscreenAd baseFullscreenAd) {
        super(0);
        this.a = baseFullscreenAd;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public /* bridge */ /* synthetic */ Object invoke() {
        m46651invoke();
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m46651invoke() {
        BaseAdListener adListener = this.a.getAdListener();
        RewardedAdListener rewardedAdListener = adListener instanceof RewardedAdListener ? (RewardedAdListener) adListener : null;
        if (rewardedAdListener != null) {
            rewardedAdListener.onAdRewarded(this.a);
        }
    }
}
