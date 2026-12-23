package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.media3.database.KFkI.NSeizlmZ;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.inmobi.media.dj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2706dj extends AbstractC3232y2 {
    public final WeakReference b;

    @Override // com.inmobi.media.N0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Bitmap a() {
        System.currentTimeMillis();
        View view = (View) this.b.get();
        if (view == null) {
            System.currentTimeMillis();
            return null;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        view.draw(canvas);
        if (bitmapCreateBitmap == null) {
            return null;
        }
        System.currentTimeMillis();
        return a(bitmapCreateBitmap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2706dj(View view, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityConfig, NSeizlmZ.IZO);
        this.b = new WeakReference(view);
    }
}
