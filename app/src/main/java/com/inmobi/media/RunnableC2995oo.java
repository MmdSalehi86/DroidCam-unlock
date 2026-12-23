package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC2995oo implements Runnable {
    public final AtomicBoolean a;
    public final ArrayList b;
    public final ArrayList c;
    public final WeakReference d;

    public RunnableC2995oo(AbstractC3098so abstractC3098so, AtomicBoolean atomicBoolean) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3098so, "visibilityTracker");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(atomicBoolean, "isPaused");
        this.a = atomicBoolean;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new WeakReference(abstractC3098so);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.get()) {
            return;
        }
        AbstractC3098so abstractC3098so = (AbstractC3098so) this.d.get();
        if (abstractC3098so != null) {
            abstractC3098so.k = false;
            for (Map.Entry entry : abstractC3098so.a.entrySet()) {
                View view = (View) entry.getKey();
                C3047qo c3047qo = (C3047qo) entry.getValue();
                int i = c3047qo.a;
                View view2 = c3047qo.c;
                byte b = abstractC3098so.c;
                boolean z = true;
                if (b == 1) {
                    C3159v7 c3159v7 = C3237y7.k;
                    if (c3159v7.b(view2, view, i) && c3159v7.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                } else if (b == 2) {
                    C3159v7 c3159v8 = C3237y7.k;
                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(c3159v8, "null cannot be cast to non-null type com.inmobi.ads.viewability.inmobi.HtmlPollingVisibilityTracker.HtmlVisibilityChecker");
                    boolean zB = c3159v8.b(view2, view, i);
                    boolean zA = c3159v8.a(view, view, i);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
                    if (!(view instanceof GestureDetectorOnGestureListenerC3222xi)) {
                        z = false;
                        break;
                    }
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        z = false;
                        break;
                    }
                    GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) view;
                    int[] iArr = new int[2];
                    gestureDetectorOnGestureListenerC3222xi.getLocationInWindow(iArr);
                    int[] viewableFrameArray = gestureDetectorOnGestureListenerC3222xi.getViewableFrameArray();
                    int i2 = iArr[0] + (viewableFrameArray != null ? viewableFrameArray[0] : 0);
                    int i3 = iArr[1] + (viewableFrameArray != null ? viewableFrameArray[1] : 0);
                    if (!rect.intersect(new Rect(i2, i3, i2 + (viewableFrameArray != null ? viewableFrameArray[2] : 0), (viewableFrameArray != null ? viewableFrameArray[3] : 0) + i3))) {
                        z = false;
                        break;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(gestureDetectorOnGestureListenerC3222xi.getWidth(), gestureDetectorOnGestureListenerC3222xi.getHeight(), Bitmap.Config.ARGB_8888);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, new Paint());
                    gestureDetectorOnGestureListenerC3222xi.draw(canvas);
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, N3.b(gestureDetectorOnGestureListenerC3222xi.getWidth() / R5.b()), N3.b(gestureDetectorOnGestureListenerC3222xi.getHeight() / R5.b()), true);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                    int[] viewableFrameArray2 = gestureDetectorOnGestureListenerC3222xi.getViewableFrameArray();
                    int iMin = Math.min(bitmapCreateScaledBitmap.getWidth(), viewableFrameArray2 != null ? viewableFrameArray2[0] : 0);
                    int iMin2 = Math.min(bitmapCreateScaledBitmap.getHeight(), viewableFrameArray2 != null ? viewableFrameArray2[1] : 0);
                    int iMin3 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[2] : 0, bitmapCreateScaledBitmap.getWidth() - iMin);
                    int iMin4 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[3] : 0, bitmapCreateScaledBitmap.getHeight() - iMin2);
                    Bitmap bitmapCreateBitmap2 = (iMin3 <= 0 || iMin4 <= 0) ? null : Bitmap.createBitmap(bitmapCreateScaledBitmap, iMin, iMin2, iMin3, iMin4);
                    if (bitmapCreateBitmap2 == null) {
                        z = false;
                        break;
                    }
                    int height = bitmapCreateBitmap2.getHeight() * bitmapCreateBitmap2.getWidth();
                    int[] iArr2 = new int[height];
                    bitmapCreateBitmap2.getPixels(iArr2, 0, bitmapCreateBitmap2.getWidth(), 0, 0, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight());
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 >= height) {
                            z = false;
                            break;
                        }
                        int i6 = iArr2[i4];
                        if (i6 > -16777216 && i6 < 0 && (i5 = i5 + 1) >= gestureDetectorOnGestureListenerC3222xi.getMinimumPixelsPainted()) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (zB && zA && z) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                } else {
                    C3159v7 c3159v9 = C3237y7.k;
                    if (c3159v9.b(view2, view, i) && c3159v9.a(view, view, i)) {
                        this.b.add(view);
                    } else {
                        this.c.add(view);
                    }
                }
            }
        }
        InterfaceC3021po interfaceC3021po = abstractC3098so != null ? abstractC3098so.h : null;
        if (interfaceC3021po != null) {
            interfaceC3021po.a(this.b, this.c);
        }
        this.b.clear();
        this.c.clear();
        if (abstractC3098so != null) {
            abstractC3098so.d();
        }
    }
}
