package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends AbstractC1004o2 implements gwGPDjtfZ {
    public final /* synthetic */ View a;
    public final /* synthetic */ InterfaceC1049p2 b;
    public final /* synthetic */ j c;
    public final /* synthetic */ Window d;
    public final /* synthetic */ InterfaceC1907DjtfZs e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WebView webView, InterfaceC1049p2 interfaceC1049p2, j jVar, Window window, i iVar) {
        super(0);
        this.a = webView;
        this.b = interfaceC1049p2;
        this.c = jVar;
        this.d = window;
        this.e = iVar;
    }

    public final void a() {
        final int width = this.a.getWidth();
        final int height = this.a.getHeight();
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        final Rect rect = new Rect(i, i2, i + width, i2 + height);
        com.vungle.ads.internal.executor.j jVar = ((com.vungle.ads.internal.executor.d) j.a(this.b)).c;
        final j jVar2 = this.c;
        final Window window = this.d;
        final InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.e;
        jVar.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.mw
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.util.g.a(width, height, jVar2, window, rect, interfaceC1907DjtfZs);
            }
        });
    }

    @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Ho.f16996zyhKqkFVOX;
    }

    public static final void a(int i, int i2, j jVar, Window window, Rect rect, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        Bitmap bitmapCreateBitmap;
        N.m18278jtfZsNJMlC(jVar, "this$0");
        N.m18278jtfZsNJMlC(rect, "$rect");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "$onComplete");
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            try {
                j.a(jVar, window, rect, bitmapCreateBitmap, interfaceC1907DjtfZs);
            } catch (Throwable th) {
                th = th;
                boolean z = u.a;
                t.a("BlackScreenDetector", "Bitmap creation failed", th);
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
                interfaceC1907DjtfZs.invoke(null);
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
    }
}
