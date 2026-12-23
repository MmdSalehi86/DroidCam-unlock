package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.Window;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1518zd;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public volatile InterfaceC1999vIEcrQ a;

    public static final /* synthetic */ void a(j jVar, Window window, Rect rect, Bitmap bitmap, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        jVar.getClass();
        a(window, rect, bitmap, interfaceC1907DjtfZs);
    }

    public final void a(WebView webView, int i, com.vungle.ads.internal.ui.q qVar) {
        Activity activity;
        N.m18278jtfZsNJMlC(qVar, "callback");
        this.a = qVar;
        if (webView == null) {
            boolean z = u.a;
            t.c("BlackScreenDetector", "Black screen detection failed: View not available");
            InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = this.a;
            if (interfaceC1999vIEcrQ != null) {
                interfaceC1999vIEcrQ.invoke(-1, "View not available");
            }
            this.a = null;
            return;
        }
        i iVar = new i(webView, this, i);
        N.m18278jtfZsNJMlC(webView, "view");
        N.m18278jtfZsNJMlC(iVar, "onComplete");
        if (this.a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Context context = webView.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            Window window = activity != null ? activity.getWindow() : null;
            if (window == null) {
                boolean z2 = u.a;
                t.c("BlackScreenDetector", "Activity/Window not found for PixelCopy");
                iVar.invoke(null);
                return;
            } else {
                Context context2 = webView.getContext();
                N.m18281oBRSAaY(context2, "view.context");
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new f(context2));
                Handler handler = y.a;
                y.a(new g(webView, interfaceC1049p2M21560EcrQTnpuWeUzy, this, window, iVar));
                return;
            }
        }
        Handler handler2 = y.a;
        y.a(new e(webView, iVar));
    }

    public static final com.vungle.ads.internal.executor.a a(InterfaceC1049p2 interfaceC1049p2) {
        return (com.vungle.ads.internal.executor.a) interfaceC1049p2.getValue();
    }

    public static void a(Window window, Rect rect, final Bitmap bitmap, final InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        try {
            PixelCopy.request(window, rect, bitmap, new PixelCopy$OnPixelCopyFinishedListener() { // from class: com.dev47apps.obsdroidcam.yx
                public final void onPixelCopyFinished(int i) {
                    com.vungle.ads.internal.util.j.a(interfaceC1907DjtfZs, bitmap, i);
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (Throwable th) {
            boolean z = u.a;
            t.a("BlackScreenDetector", "PixelCopy request failed", th);
            bitmap.recycle();
            interfaceC1907DjtfZs.invoke(null);
        }
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Bitmap bitmap, int i) {
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "$onComplete");
        N.m18278jtfZsNJMlC(bitmap, "$bitmap");
        if (i == 0) {
            interfaceC1907DjtfZs.invoke(bitmap);
            return;
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "PixelCopy failed: " + i);
        bitmap.recycle();
        interfaceC1907DjtfZs.invoke(null);
    }

    public static C0239Ib a(Bitmap bitmap, int i) {
        if (bitmap != null) {
            int iA = a(bitmap, 0.1d, i, 0.5d);
            return new C0239Ib(Integer.valueOf(iA), iA == -1 ? "Internal calculation error" : "");
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "Black screen detection failed: Snapshot capture failure");
        return new C0239Ib(-1, "Snapshot capture failure");
    }

    public static int a(Bitmap bitmap, double d, int i, double d2) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = (int) (((double) width) * d);
        int i5 = (int) (((double) height) * d);
        int i6 = width - (i4 * 2);
        int i7 = height - (i5 * 2);
        if (i6 <= 0 || i7 <= 0) {
            return -1;
        }
        long j = ((long) i6) * ((long) i7);
        if (j > 2147483647L) {
            if (d >= d2) {
                return -1;
            }
            return a(bitmap, d * ((double) 2), i, d2);
        }
        int i8 = (int) j;
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, i6, i4, i5, i6, i7);
        int i9 = i8 - 1;
        if (i > 0) {
            int iM22018EcrQTnpuWeUzy = AbstractC1518zd.m22018EcrQTnpuWeUzy(0, i9, i);
            if (iM22018EcrQTnpuWeUzy >= 0) {
                int i10 = 0;
                i2 = 0;
                i3 = 0;
                while (true) {
                    i2++;
                    int i11 = iArr[i10];
                    int i12 = (i11 >> 24) & 255;
                    int i13 = (i11 >> 16) & 255;
                    int i14 = (i11 >> 8) & 255;
                    int i15 = i11 & 255;
                    if (i12 > 0 && i13 < 10 && i14 < 10 && i15 < 10) {
                        i3++;
                    }
                    if (i10 == iM22018EcrQTnpuWeUzy) {
                        break;
                    }
                    i10 += i;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i2 > 0) {
                return (int) ((((long) i3) * ((long) 100)) / ((long) i2));
            }
            return 0;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + i + '.');
    }
}
