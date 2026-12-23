package com.vungle.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.platform.f;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class VungleBannerView$willPresentAdView$$inlined$inject$3 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleBannerView$willPresentAdView$$inlined$inject$3(Context context) {
        super(0);
        this.a = context;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.platform.f, java.lang.Object] */
    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final f invoke() {
        return ServiceLocator.d.a(this.a).getService(f.class);
    }
}
