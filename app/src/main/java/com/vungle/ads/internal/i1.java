package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ Bitmap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ImageView imageView, Bitmap bitmap) {
        super(0);
        this.a = imageView;
        this.b = bitmap;
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final Object invoke() {
        this.a.setImageBitmap(this.b);
        return Ho.f16996zyhKqkFVOX;
    }
}
