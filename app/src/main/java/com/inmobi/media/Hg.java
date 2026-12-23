package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.Window;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Hg extends AbstractC3232y2 {
    public final Window b;
    public final AtomicBoolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hg(Window window, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "window");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityConfig, "config");
        this.b = window;
        this.c = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.N0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Bitmap a() throws InterruptedException {
        System.currentTimeMillis();
        int width = this.b.getDecorView().getWidth();
        int height = this.b.getDecorView().getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, width, height);
        final C0344Ve c0344Ve = new C0344Ve();
        int layerType = this.b.getDecorView().getLayerType();
        this.b.getDecorView().setLayerType(0, null);
        PixelCopy.request(this.b, rect, bitmapCreateBitmap, new PixelCopy$OnPixelCopyFinishedListener() { // from class: com.dev47apps.obsdroidcam.㳙v㔮I㔧ó㶡ÊᚅÜᲩÆ㞺ªᇩºⶩE㨌c㾚r㝎î㵋QᾛøⰊT㕎n㣌ÌᏬp
            public final void onPixelCopyFinished(int i) {
                com.inmobi.media.Hg.a(c0344Ve, this, i);
            }
        }, new Handler(Looper.getMainLooper()));
        while (!this.c.get()) {
            Thread.sleep(500L);
        }
        System.currentTimeMillis();
        this.b.getDecorView().setLayerType(layerType, null);
        if (c0344Ve.f18051hKqkFVOX) {
            return a(bitmapCreateBitmap);
        }
        return null;
    }

    public static final void a(C0344Ve c0344Ve, Hg hg, int i) {
        if (i == 0) {
            c0344Ve.f18051hKqkFVOX = true;
        }
        boolean z = c0344Ve.f18051hKqkFVOX;
        hg.c.set(true);
    }
}
