package com.inmobi.media;

import android.graphics.Bitmap;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.squareup.picasso.Transformation;

/* JADX INFO: renamed from: com.inmobi.media.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2651bg implements Transformation {
    public final Bitmap.Config a;

    public C2651bg(Bitmap.Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        this.a = config;
    }

    @Override // com.squareup.picasso.Transformation
    public final Bitmap transform(Bitmap bitmap) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bitmap, "source");
        Bitmap bitmapCopy = bitmap.copy(this.a, false);
        bitmap.recycle();
        com.dev47apps.obsdroidcam.N.m18273ixm(bitmapCopy);
        return bitmapCopy;
    }

    @Override // com.squareup.picasso.Transformation
    public final String key() {
        return "config(" + this.a + dlDaqGe.MMeW;
    }
}
